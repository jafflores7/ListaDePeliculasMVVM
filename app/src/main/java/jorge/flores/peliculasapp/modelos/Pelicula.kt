package jorge.flores.peliculasapp.modelos


data class Pelicula(
    val id: Int,
    val titulo: String,
    val categoria: String,
    val duracion: String,
    val sinopsis: String,
    val imagen: Int,
    var fotoUri: String?
)