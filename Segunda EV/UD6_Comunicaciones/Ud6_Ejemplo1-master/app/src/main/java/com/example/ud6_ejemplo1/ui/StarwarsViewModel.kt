package com.example.ud6_ejemplo1.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ud6_ejemplo1.conexion.Api
import com.example.ud6_ejemplo1.modelo.Naves
import com.example.ud6_ejemplo1.modelo.Personaje
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface PersonajesUIState {
    data class Exito(val personajes: List<Personaje>) : PersonajesUIState
    object Error : PersonajesUIState
    object Cargando : PersonajesUIState
}

sealed interface NavesUIState {
    data class Exito(val naves: List<Naves>) : NavesUIState
    object Error : NavesUIState
    object Cargando : NavesUIState
}

class StarwarsViewModel : ViewModel() {
    var personajesUIState: PersonajesUIState by mutableStateOf(PersonajesUIState.Cargando)
        private set

    var navesUIState: NavesUIState by mutableStateOf(NavesUIState.Cargando)
        private set

    init {
        obtenerPersonajes()
    }

    fun obtenerPersonajes() {
        viewModelScope.launch {
            personajesUIState = PersonajesUIState.Cargando
            personajesUIState = try {
                val respuesta = Api.servicioRetrofit.obtenerPersonajes()
                PersonajesUIState.Exito(respuesta.resultados)
            } catch (e: IOException) {
                PersonajesUIState.Error
            } catch (e: HttpException) {
                PersonajesUIState.Error
            }
        }
    }

    fun obtenerNaves() {
        viewModelScope.launch {
            navesUIState = NavesUIState.Cargando
            navesUIState = try {
                val respuesta = Api.servicioRetrofit.obtenerNaves()
                NavesUIState.Exito(respuesta.resultadosNaves)
            } catch (e: IOException) {
                NavesUIState.Error
            } catch (e: HttpException) {
                NavesUIState.Error
            }
        }
    }
}