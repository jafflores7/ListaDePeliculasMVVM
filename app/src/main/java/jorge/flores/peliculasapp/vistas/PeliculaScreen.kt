package jorge.flores.peliculasapp.vistas


import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import java.util.concurrent.ThreadLocalRandom.current

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeliculaScreen(viewModel: PeliculaViewModel){

    val peliculas = viewModel.peliculas.value
    val context = LocalContext.current
    var mostrarDialogo by remember { mutableStateOf(false) }

    var peliculaEditar by remember { mutableStateOf<Pelicula?>(null)}
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lista de Películas") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                mostrarDialogo = true
            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar"
                )
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            items(peliculas){ pelicula ->
                PeliculaCard(
                    pelicula = pelicula,
                    onEliminar = { peliculaSeleccionada ->
                        viewModel.eliminarPelicula(peliculaSeleccionada)
                    },
                    onLongClick = {
                        peliculaEditar = pelicula
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        if(mostrarDialogo){
            AgregarPeliculaDialog(
                onDismiss = { mostrarDialogo = false },
                onConfirm = { titulo, categoria, duracion, sinopsis, fotoUri ->
                    viewModel.agregaPelicula(titulo, categoria, duracion, sinopsis, fotoUri)
                    mostrarDialogo = false
                }
            )
        }

        if (peliculaEditar != null) {
            EditarPeliculaDialog(
                pelicula = peliculaEditar!!,
                onDismiss = { peliculaEditar = null },
                onConfirm = { titulo, categoria, duracion, sinopsis, fotoUri ->
                    viewModel.editarPelicula(
                        id = peliculaEditar!!.id,
                        titulo = titulo,
                        categoria = categoria,
                        duracion = duracion,
                        sinopsis = sinopsis,
                        fotoUri = fotoUri
                    )
                    peliculaEditar = null
                }
            )
        }


    }
}

@Composable
fun PeliculaCard(
    pelicula: Pelicula,
    onEliminar: (Pelicula) -> Unit,
    onLongClick: () -> Unit
){

    Card(
        modifier = Modifier.fillMaxWidth()
            .combinedClickable(
                onClick = {},
                onLongClick = onLongClick
            ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {


            if (pelicula.fotoUri != "") {
                AsyncImage(
                    model = pelicula.fotoUri,
                    contentDescription = pelicula.titulo,
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color.LightGray),
                    contentScale = ContentScale.Fit
                )
            } else {
                Image(
                    painter = painterResource(id = pelicula.imagen),
                    contentDescription = pelicula.titulo,
                    modifier = Modifier.size(60.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.width(16.dp))


            Column(modifier = Modifier.weight(1f)) {
                Text(text = pelicula.titulo)
                Text(text = "Categoría: ${pelicula.categoria}")
                Text(text = "Duración: ${pelicula.duracion}")
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = pelicula.sinopsis)
            }


            TextButton(
                onClick = { onEliminar(pelicula) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
            ) {
                Text(
                    text = "Eliminar",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Red
                )
            }
        }
    }
}

@Composable
fun AgregarPeliculaDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String, String) -> Unit
) {
    var foto by remember { mutableStateOf<Uri?>(null) }
    var titulo by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var duracion by remember { mutableStateOf("") }
    var sinopsis by remember { mutableStateOf("") }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        foto = uri
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nueva Película") },
        text = {
            Column {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                        .clickable {
                            launcher.launch("image/*")
                        }
                ) {
                    if (foto != null) {
                        AsyncImage(
                            model = foto,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.AccountBox,
                            contentDescription = "Portada",
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = categoria,
                    onValueChange = { categoria = it },
                    label = { Text("Categoría") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = duracion,
                    onValueChange = { duracion = it },
                    label = { Text("Duración (ej: 2h 10min)") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = sinopsis,
                    onValueChange = { sinopsis = it },
                    label = { Text("Sinopsis") }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (
                        titulo.isNotBlank() &&
                        categoria.isNotBlank() &&
                        duracion.isNotBlank() &&
                        sinopsis.isNotBlank()
                    ) {
                        onConfirm(
                            titulo,
                            categoria,
                            duracion,
                            sinopsis,
                            foto.toString()
                        )
                    }
                }
            ) {
                Text("Agregar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun EditarPeliculaDialog(
    pelicula: Pelicula,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String, String) -> Unit
) {
    var foto by remember { mutableStateOf<Uri?>(pelicula.fotoUri?.let { Uri.parse(it) }) }
    var titulo by remember { mutableStateOf(pelicula.titulo) }
    var categoria by remember { mutableStateOf(pelicula.categoria) }
    var duracion by remember { mutableStateOf(pelicula.duracion) }
    var sinopsis by remember { mutableStateOf(pelicula.sinopsis) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        foto = uri
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar Película") },
        text = {
            Column {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                        .clickable {
                            launcher.launch("image/*")
                        }
                ) {
                    if (foto != null) {
                        AsyncImage(
                            model = foto,
                            contentDescription = "Portada",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.AccountBox,
                            contentDescription = "Portada",
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = categoria,
                    onValueChange = { categoria = it },
                    label = { Text("Categoría") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = duracion,
                    onValueChange = { duracion = it },
                    label = { Text("Duración") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = sinopsis,
                    onValueChange = { sinopsis = it },
                    label = { Text("Sinopsis") }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (
                        titulo.isNotBlank() &&
                        categoria.isNotBlank() &&
                        duracion.isNotBlank() &&
                        sinopsis.isNotBlank()
                    ) {
                        onConfirm(
                            titulo,
                            categoria,
                            duracion,
                            sinopsis,
                            foto?.toString() ?: ""
                        )
                    }
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}


