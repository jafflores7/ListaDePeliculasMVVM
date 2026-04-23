package jorge.flores.peliculasapp.modelos

import jorge.flores.peliculasapp.R

class PeliculaRepositorio {

    private val peliculas = mutableListOf(
        Pelicula(1, "Inception", "Ciencia ficción", "2h 28min", "Sueños dentro de sueños.", R.drawable.p1, ""),
        Pelicula(2, "Interstellar", "Ciencia ficción", "2h 49min", "Viaje espacial.", R.drawable.p1, ""),
        Pelicula(3, "Titanic", "Romance", "3h 14min", "Amor en tragedia.", R.drawable.p1, ""),
        Pelicula(4, "Batman", "Acción", "2h 32min", "El caballero oscuro.", R.drawable.p1, ""),
        Pelicula(5, "Avengers", "Acción", "3h", "Batalla final.", R.drawable.p1, "")
    )

    fun getPeliculas(): List<Pelicula> {
        return peliculas.toList()
    }

    fun agregarPelicula(pelicula: Pelicula) {
        peliculas.add(pelicula)
    }

    fun editarPelicula(peliculaActualizada: Pelicula) {
        val index = peliculas.indexOfFirst { it.id == peliculaActualizada.id }

        if (index != -1) {
            peliculas[index] = peliculaActualizada
        }
    }

    fun eliminarPelicula(pelicula: Pelicula) {
        peliculas.remove(pelicula)
    }
}