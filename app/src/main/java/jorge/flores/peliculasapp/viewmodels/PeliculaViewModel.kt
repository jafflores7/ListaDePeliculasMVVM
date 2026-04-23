package jorge.flores.peliculasapp.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import jorge.flores.peliculasapp.R


import jorge.flores.peliculasapp.modelos.Pelicula
import jorge.flores.peliculasapp.modelos.PeliculaRepositorio


class PeliculaViewModel(
    private val repositorio: PeliculaRepositorio
) : ViewModel() {

    private val _peliculas = mutableStateOf<List<Pelicula>>(emptyList())
    val peliculas: State<List<Pelicula>> = _peliculas

    init {
        cargarPeliculas()
    }

    private fun cargarPeliculas() {
        _peliculas.value = repositorio.getPeliculas()
    }

    fun agregaPelicula(
        titulo: String,
        categoria: String,
        duracion: String,
        sinopsis: String,
        fotoUri: String
    ) {
        val nuevoId = (repositorio.getPeliculas().maxOfOrNull { it.id } ?: 0) + 1

        val nueva = Pelicula(
            id = nuevoId,
            titulo = titulo,
            categoria = categoria,
            duracion = duracion,
            sinopsis = sinopsis,
            imagen = R.drawable.p1,
            fotoUri = fotoUri
        )

        repositorio.agregarPelicula(nueva)
        cargarPeliculas() // refrescar estado
    }

    fun eliminarPelicula(pelicula: Pelicula) {
        repositorio.eliminarPelicula(pelicula)
        cargarPeliculas()
    }

    fun editarPelicula(
        id: Int,
        titulo: String,
        categoria: String,
        duracion: String,
        sinopsis: String,
        fotoUri: String
    ) {
        val peliculaActualizada = Pelicula(
            id = id,
            titulo = titulo,
            categoria = categoria,
            duracion = duracion,
            sinopsis = sinopsis,
            imagen = R.drawable.p1,
            fotoUri = fotoUri
        )

        repositorio.editarPelicula(peliculaActualizada)
        cargarPeliculas()
    }
}