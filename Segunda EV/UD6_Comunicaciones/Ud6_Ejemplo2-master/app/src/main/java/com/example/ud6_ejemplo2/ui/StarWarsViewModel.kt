
package com.example.ud6_ejemplo2.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ud6_ejemplo2.StarWarsAplicacion
import com.example.ud6_ejemplo2.datos.StarWarsRepositorio
import com.example.ud6_ejemplo2.modelo.Personaje
import com.example.ud6_ejemplo2.modelo.Planetas
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface PersonajesUIState {
    data class Exito(val personajes: List<Personaje>) : PersonajesUIState
    object Error : PersonajesUIState
    object Cargando : PersonajesUIState
}

sealed interface PlanetasUIState {
    data class Exito(val planetas: List<Planetas>) : PlanetasUIState
    object Error : PlanetasUIState
    object Cargando : PlanetasUIState
}

class StarWarsViewModel(private val starWarsRepositorio: StarWarsRepositorio) : ViewModel() {
    var personajesUIState: PersonajesUIState by mutableStateOf(PersonajesUIState.Cargando)
        private set

    var planetasUIState: PlanetasUIState by mutableStateOf(PlanetasUIState.Cargando)
        private set

    init {
        //obtenerPersonaje()
        obtenerPlanetas()
    }

    fun obtenerPersonaje() {
        viewModelScope.launch {
            personajesUIState = PersonajesUIState.Cargando
            personajesUIState = try {
                val listaPersonajes = starWarsRepositorio.obtenerPersonajes()
                PersonajesUIState.Exito(listaPersonajes.resultadosPersonajes)
            } catch (e: IOException){
                PersonajesUIState.Error
            } catch (e: HttpException){
                PersonajesUIState.Error
            }
        }
    }

    fun obtenerPlanetas() {
        viewModelScope.launch {
            planetasUIState = PlanetasUIState.Cargando
            planetasUIState = try {
                val listaPlanetas = starWarsRepositorio.obtenerPlanetas()
                PlanetasUIState.Exito(listaPlanetas.resultadosPlanetas)
            } catch (e: IOException){
                PlanetasUIState.Error
            } catch (e: HttpException){
                PlanetasUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this[APPLICATION_KEY] as StarWarsAplicacion)
                val starWarsRepositorio = aplicacion.contenedor.starWarsRepositorio
                StarWarsViewModel(starWarsRepositorio = starWarsRepositorio)
            }
        }
    }
}