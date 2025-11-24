package com.example.filmajanlo.data

import android.content.Context

object MovieRepository {
    private const val PREF_NAME = "movie_storage"
    private const val COUNT_KEY = "movie_count"

    fun loadMovies(context: Context): MutableList<MovieData> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val count = prefs.getInt(COUNT_KEY, 0)
        val movies = mutableListOf<MovieData>()

        for (i in 1..count) {
            val title = prefs.getString("movie_${i}_title", null) ?: continue
            val year = prefs.getInt("movie_${i}_year", 0)
            val rating = prefs.getInt("movie_${i}_rating", 0)
            val watched = prefs.getBoolean("movie_${i}_watched", false)
            movies.add(MovieData(title, year, rating, watched))
        }
        return movies
    }

    fun saveMovies(context: Context, movies: List<MovieData>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val edit = prefs.edit()
        edit.clear()
        edit.putInt(COUNT_KEY, movies.size)

        movies.forEachIndexed { index, movie ->
            val i = index + 1
            edit.putString("movie_${i}_title", movie.title)
            edit.putInt("movie_${i}_year", movie.year)
            edit.putInt("movie_${i}_rating", movie.rating)
            edit.putBoolean("movie_${i}_watched", movie.watched)
        }
        edit.apply()
    }

    fun addMovie(context: Context, movie: MovieData) {
        val list = loadMovies(context)
        list.add(movie)
        saveMovies(context, list)
    }

    fun removeMovie(context: Context, index: Int) {
        val list = loadMovies(context)
        if (index in list.indices) {
            list.removeAt(index)
        }
        saveMovies(context, list)
    }

    fun updateMovie(context: Context, index: Int, updated: MovieData) {
        val list = loadMovies(context)
        if (index in list.indices) {
            list[index] = updated
        }
        saveMovies(context, list)
    }

    fun getMovie(context: Context, index: Int): MovieData? {
        val list = loadMovies(context)
        return if (index in list.indices) list[index] else null
    }
}
