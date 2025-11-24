package com.example.filmajanlo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.filmajanlo.data.MovieRepository
import android.content.Context

@Composable
fun MovieDetailScreen(navController: NavController, context: Context, index: Int) {
    val movie = MovieRepository.getMovie(context, index)

    if (movie != null) {
        Column(Modifier.padding(16.dp)) {
            Spacer(Modifier.height(60.dp))
            Text(
                text = "Film részletei",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = "${movie.title} (${movie.year})",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.height(8.dp))

            Row {
                repeat(movie.rating) {
                    Icon(Icons.Default.Star, contentDescription = null)
                }
            }

            Spacer(Modifier.height(16.dp))

            Row {
                Button(onClick = {
                    MovieRepository.removeMovie(context, index)
                    navController.popBackStack()
                }) {
                    Text("Törlés")
                }

                Spacer(Modifier.width(8.dp))

                Button(onClick = {
                    navController.navigate("addMovie")
                }) {
                    Text("Szerkesztés")
                }
            }
        }
    } else {
        Text("Film nem található", modifier = Modifier.padding(16.dp))
    }
}
