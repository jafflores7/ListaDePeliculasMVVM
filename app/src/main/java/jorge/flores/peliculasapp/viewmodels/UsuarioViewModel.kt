package jorge.flores.peliculasapp.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import jorge.flores.peliculasapp.modelos.Repositorio
import jorge.flores.peliculasapp.modelos.Usuario
import androidx.compose.runtime.State


class UsuarioViewModel(val repo: Repositorio) : ViewModel() {

    private val _usuarios = mutableStateOf<List<Usuario>>(emptyList())
    val usuarios: State<List<Usuario>> = _usuarios

    init {
        getUsuarios()
    }

    private fun getUsuarios(){
        _usuarios.value = repo.getUsuarios()
    }

    fun agregaUsuario(nombre: String, correo: String, edad: Int){
        val nuevoId = _usuarios.value.size + 1
        val usu = Usuario(nuevoId, nombre, correo, edad)
        repo.agregarUsuario(usu)
        _usuarios.value = repo.getUsuarios()
    }
}