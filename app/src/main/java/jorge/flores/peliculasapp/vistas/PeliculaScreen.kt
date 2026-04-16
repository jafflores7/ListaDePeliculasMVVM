package jorge.flores.peliculasapp.vistas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import jorge.flores.peliculasapp.modelos.Pelicula
import jorge.flores.peliculasapp.viewmodels.PeliculaViewModel
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeliculaScreen(viewModel: PeliculaViewModel) {

    val peliculas = viewModel.peliculas.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Películas") }
            )
        }
    ) { padding ->

        LazyColumn(
            contentPadding = padding,
            modifier = Modifier.fillMaxSize()
        ) {
            items(peliculas) { pelicula ->
                PeliculaCard(pelicula)
            }
        }
    }
}

@Composable
fun PeliculaCard(pelicula: Pelicula) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = pelicula.titulo, style = MaterialTheme.typography.titleLarge)
            Text(text = "Categoría: ${pelicula.categoria}")
            Text(text = "Duración: ${pelicula.duracion}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = pelicula.sinopsis)
        }
    }
}