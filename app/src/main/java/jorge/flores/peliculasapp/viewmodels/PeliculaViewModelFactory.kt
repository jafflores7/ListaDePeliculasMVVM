package jorge.flores.peliculasapp.viewmodels

import jorge.flores.peliculasapp.modelos.PeliculaRepositorio


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class PeliculaViewModelFactory(
    private val repositorio: PeliculaRepositorio
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PeliculaViewModel::class.java)) {
            return PeliculaViewModel(repositorio) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}