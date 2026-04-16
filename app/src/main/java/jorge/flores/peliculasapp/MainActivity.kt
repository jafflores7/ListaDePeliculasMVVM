package jorge.flores.peliculasapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import jorge.flores.peliculasapp.modelos.PeliculaRepositorio
import jorge.flores.peliculasapp.ui.theme.PeliculasAppTheme
import jorge.flores.peliculasapp.viewmodels.PeliculaViewModel
import jorge.flores.peliculasapp.viewmodels.PeliculaViewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel
import jorge.flores.peliculasapp.vistas.PeliculaScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repositorio = PeliculaRepositorio()
        val factory = PeliculaViewModelFactory(repositorio)

        setContent {
            val viewModel: PeliculaViewModel = viewModel(factory = factory)
            val peliculaScreen = PeliculaScreen(viewModel)
        }
    }
}