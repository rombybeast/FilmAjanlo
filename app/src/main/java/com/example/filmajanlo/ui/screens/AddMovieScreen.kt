package com.example.filmajanlo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.filmajanlo.data.MovieData
import com.example.filmajanlo.data.MovieRepository
import android.content.Context
import androidx.compose.foundation.text.KeyboardOptions

@Composable
fun AddMovieScreen(navController: NavController, context: Context) {
    var title by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf(3f) }



    Column(Modifier.padding(16.dp)) {
        Spacer(modifier = Modifier.height(60.dp))
        Text(
            text = "Új film hozzáadása",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        TextField(value = title, onValueChange = { title = it }, label = { Text("Cím") })
        Spacer(Modifier.height(8.dp))
        TextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Év") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(Modifier.height(8.dp))
        Text("Értékelés: ${rating.toInt()} csillag")
        Slider(value = rating, onValueChange = { rating = it }, valueRange = 1f..5f)

        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            val movie = MovieData(title, year.toIntOrNull() ?: 0, rating.toInt(), false)
            MovieRepository.addMovie(context, movie)
            navController.popBackStack()
        }) {
            Text("Mentés")
        }
    }
}
