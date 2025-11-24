package com.example.filmajanlo.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.filmajanlo.data.MovieData
import com.example.filmajanlo.data.MovieRepository
import android.content.Context

@Composable
fun HomeScreen(navController: NavController, context: Context) {
    val movies = remember { mutableStateListOf<MovieData>().apply { addAll(MovieRepository.loadMovies(context)) } }

    Spacer(modifier = Modifier.height(16.dp))


    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("addMovie") }) {
                Icon(Icons.Default.Add, contentDescription = "Új film")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Text(
                text = "Filmek listája",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(16.dp)
            )

            val watchedCount = movies.count { it.watched }
            Text(
                text = "Megnézett filmek: $watchedCount / ${movies.size}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )

            if (movies.isEmpty()) {
                Text("Nincs még film a listában", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    itemsIndexed(movies) { index, movie ->
                        MovieItem(
                            movie = movie,
                            onWatchedChange = { checked ->

                                movies[index] = movie.copy(watched = checked)
                                MovieRepository.saveMovies(context, movies)
                            },
                            onClick = { navController.navigate("detail/$index") }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MovieItem(movie: MovieData, onWatchedChange: (Boolean) -> Unit, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(movie.title, style = MaterialTheme.typography.titleMedium)
            Text("${movie.year}")
            Row {
                repeat(movie.rating) {
                    Icon(Icons.Default.Star, contentDescription = null)
                }
            }
        }
        Checkbox(
            checked = movie.watched,
            onCheckedChange = onWatchedChange
        )
    }
}
