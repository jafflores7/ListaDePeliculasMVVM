package jorge.flores.peliculasapp.modelos

class PeliculaRepositorio {

    fun getPeliculas(): List<Pelicula> {
        return listOf(
            Pelicula(1, "Inception", "Ciencia ficción", "2h 28min", "Un ladrón roba secretos a través de sueños."),
            Pelicula(2, "Interstellar", "Ciencia ficción", "2h 49min", "Viaje espacial para salvar a la humanidad."),
            Pelicula(3, "Titanic", "Romance", "3h 14min", "Historia de amor en un barco que se hunde."),
            Pelicula(4, "The Dark Knight", "Acción", "2h 32min", "Batman enfrenta al Joker."),
            Pelicula(5, "Coco", "Animación", "1h 45min", "Un niño viaja al mundo de los muertos."),
            Pelicula(6, "Avengers: Endgame", "Acción", "3h 1min", "Los héroes intentan revertir el daño causado por Thanos."),
            Pelicula(7, "Forrest Gump", "Drama", "2h 22min", "La vida de un hombre con un corazón enorme que presencia eventos históricos."),
            Pelicula(8, "The Matrix", "Ciencia ficción", "2h 16min", "Un hacker descubre la verdadera naturaleza de su realidad."),
            Pelicula(9, "Gladiator", "Acción", "2h 35min", "Un general romano busca venganza tras la traición de un emperador."),
            Pelicula(10, "Shrek", "Animación", "1h 30min", "Un ogro vive una aventura para rescatar a una princesa.")
        )
    }
}