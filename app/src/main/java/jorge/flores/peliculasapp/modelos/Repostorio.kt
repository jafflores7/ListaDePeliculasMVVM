package jorge.flores.peliculasapp.modelos



class Repositorio {

    private val usuarios = mutableListOf(
        Usuario(1, "Juan Pérez", "juan@gmail.com", 25),
        Usuario(2, "María López", "maria@gmail.com", 30),
        Usuario(3, "Carlos Ruiz", "carlos@gmail.com", 22),
        Usuario(4, "Ana Torres", "ana@gmail.com", 28),
        Usuario(5, "Luis Gómez", "luis@gmail.com", 35)
    )

    fun getUsuarios(): List<Usuario> {
        return usuarios.toList()
    }

    fun agregarUsuario(usuario: Usuario) {
        usuarios.add(usuario)
    }
}