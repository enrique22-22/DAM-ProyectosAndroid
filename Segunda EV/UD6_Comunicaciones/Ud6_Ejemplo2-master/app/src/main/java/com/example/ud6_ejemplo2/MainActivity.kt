package com.example.ud6_ejemplo2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ud6_ejemplo2.modelo.RespuestaPlanetas
import com.example.ud6_ejemplo2.ui.PersonajesUIState
import com.example.ud6_ejemplo2.ui.PlanetasUIState
import com.example.ud6_ejemplo2.ui.StarWarsViewModel
import com.example.ud6_ejemplo2.ui.theme.Ud6_Ejemplo2Theme
import okhttp3.EventListener

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ud6_Ejemplo2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaDatos(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaDatos(
    modifier: Modifier = Modifier,
    viewModel: StarWarsViewModel = viewModel(factory = StarWarsViewModel.Factory)
) {
    val personajesUIState = viewModel.personajesUIState
    val planetasUIState = viewModel.planetasUIState

    when (personajesUIState) {
        is PersonajesUIState.Cargando -> PantallaCargando(modifier = modifier.fillMaxSize())
        is PersonajesUIState.Exito -> PantallaExito(
            respuesta = personajesUIState.personajes,
            modifier = modifier.fillMaxWidth()
        )
        is PersonajesUIState.Error -> PantallaError (modifier = modifier.fillMaxWidth())
    }

    when (planetasUIState) {
        is PlanetasUIState.Cargando -> PantallaCargando(modifier = modifier.fillMaxSize())
        is PlanetasUIState.Exito -> PantallaExito(
            respuesta = planetasUIState.planetas,
            modifier = modifier.fillMaxWidth()
        )
        is PlanetasUIState.Error -> PantallaError (modifier = modifier.fillMaxWidth())
    }
}

@Composable
fun PantallaCargando(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.cargando),
        contentDescription = stringResource(R.string.cargando)
    )
}

@Composable
fun PantallaError(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.error),
        contentDescription = stringResource(R.string.error_de_conexion)
    )
}

@Composable
fun PantallaExito(
    respuesta: RespuestaPlanetas,
    modifier: Modifier = Modifier
){
    LazyColumn(modifier = modifier) {
        items(respuesta.resultadosPlanetas) { planetas ->
            Box(
                modifier = Modifier.padding(8.dp)
            ){
                Column(
                    modifier= Modifier.fillMaxWidth()
                ){
                    Text(
                        text = planetas.nombre
                    )
                    Text(
                        text = planetas.terreno
                    )
                    HorizontalDivider()
                }

            }
        }
    }
}