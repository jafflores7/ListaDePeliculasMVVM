package jorge.flores.peliculasapp.modelos

class PeliculaRepositorio {

    fun getPeliculas(): List<Pelicula> {
        return listOf(
            Pelicula(1, "Inception", "Ciencia ficción", "2h 28min", "Un ladrón roba secretos a través de sueños."),
            Pelicula(2, "Interstellar", "Ciencia ficción", "2h 49min", "Viaje espacial para salvar a la humanidad."),
            Pelicula(3, "Titanic", "Romance", "3h 14min", "Historia de amor en un barco que se hunde."),
            Pelicula(4, "The Dark Knight", "Acción", "2h 32min", "Batman enfrenta al Joker."),
            Pelicula(5, "Coco", "Animación", "1h 45min", "Un niño viaja al mundo de los muertos.")
        )
    }
}