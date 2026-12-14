package com.example.ud6_ejemplo3.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ud6_ejemplo3.TrabajadorAplicacion
import com.example.ud6_ejemplo3.datos.TrabajadorRepositorio
import com.example.ud6_ejemplo3.modelo.Coche
import com.example.ud6_ejemplo3.modelo.Departamento
import com.example.ud6_ejemplo3.modelo.Trabajador
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface TrabajadorUIState {
    data class ObtenerExito(val trabajadores: List<Trabajador>) : TrabajadorUIState
    data class CrearExito(val trabajador: Trabajador) : TrabajadorUIState
    data class ActualizarExito(val trabajador: Trabajador) : TrabajadorUIState
    data class EliminarExito(val id: String) : TrabajadorUIState

    object Error : TrabajadorUIState
    object Cargando : TrabajadorUIState
}

sealed interface CocheUIState {
    data class ObtenerExito(val coches: List<Coche>) : CocheUIState
    data class CrearExito(val coche: Coche) : CocheUIState
    data class ActualizarExito(val coche: Coche) : CocheUIState
    data class EliminarExito(val id: String) : CocheUIState

    object Error : CocheUIState
    object Cargando : CocheUIState
}

sealed interface DepartamentoUIState {
    data class ObtenerExito(val departamento: Departamento) : DepartamentoUIState
    data class ActualizarExito(val departamento: Departamento) : DepartamentoUIState

    object Error : DepartamentoUIState
    object Cargando : DepartamentoUIState
}

class TrabajadorViewModel(private val trabajadorRepositorio: TrabajadorRepositorio) : ViewModel() {
    var trabajadorUIState: TrabajadorUIState by mutableStateOf(TrabajadorUIState.Cargando)
        private set
    var trabajadorPulsado: Trabajador by mutableStateOf(Trabajador("", "", "", ""))
        private set


    var cocheUIState: CocheUIState by mutableStateOf(CocheUIState.Cargando)
        private set
    var cochePulsado: Coche by mutableStateOf(Coche("", "", "", ""))
        private set


    var departamentoUIState: DepartamentoUIState by mutableStateOf(DepartamentoUIState.Cargando)
        private set
    var departamentoPulsado : Departamento by mutableStateOf(Departamento("", ""))
        private set



    fun actualizarDepartamentoPulsado(departamento: Departamento) {
        departamentoPulsado = departamento
    }

    fun actualizarCochePulsado(coche: Coche) {
        cochePulsado = coche
    }

    fun actualizarTrabajadorPulsado(trabajador: Trabajador){
        trabajadorPulsado = trabajador
    }

    init{
        obtenerTrabajadores()
        //obtenerDepartamento()
        obtenerCoches()
    }


    fun obtenerDepartamento() {
        viewModelScope.launch {
            departamentoUIState = DepartamentoUIState.Cargando
            departamentoUIState = try {
                val departamento = trabajadorRepositorio.obtenerDepartamento()
                DepartamentoUIState.ObtenerExito(departamento)
            } catch (e: IOException) {
                DepartamentoUIState.Error
            } catch (e: HttpException) {
                DepartamentoUIState.Error
            }
        }
    }

    fun actualizarDepartamento(id: String, departamento: Departamento) {
        viewModelScope.launch {
            departamentoUIState = DepartamentoUIState.Cargando
            departamentoUIState = try {
                val departamentoActualizado = trabajadorRepositorio.actualizarDepartamento(
                    id = id,
                    departamento = departamento
                )
                DepartamentoUIState.ActualizarExito(departamentoActualizado)
            } catch (e: IOException) {
                DepartamentoUIState.Error
            } catch (e: HttpException) {
                DepartamentoUIState.Error
            }
        }
    }


    fun obtenerCoches() {
        viewModelScope.launch {
            cocheUIState = CocheUIState.Cargando
            cocheUIState = try {
                val listaCoches = trabajadorRepositorio.obtenerCoches()
                CocheUIState.ObtenerExito(listaCoches)
            } catch (e: IOException) {
                CocheUIState.Error
            } catch (e: HttpException) {
                CocheUIState.Error
            }
        }
    }

    fun insertarCoche(coche: Coche) {
        viewModelScope.launch {
            cocheUIState = CocheUIState.Cargando
            cocheUIState = try {
                val cocheInsertado = trabajadorRepositorio.insertarCoche(coche)
                CocheUIState.CrearExito(cocheInsertado)
            } catch (e: IOException) {
                CocheUIState.Error
            } catch (e: HttpException) {
                CocheUIState.Error
            }
        }
    }

    fun actualizarCoche(id: String, coche: Coche) {
        viewModelScope.launch {
            cocheUIState = CocheUIState.Cargando
            cocheUIState = try {
                val cocheActualizado = trabajadorRepositorio.actualizarCoche(
                    id = id,
                    coche = coche
                )
                CocheUIState.ActualizarExito(cocheActualizado)
            } catch (e: IOException) {
                CocheUIState.Error
            } catch (e: HttpException) {
                CocheUIState.Error
            }
        }
    }

    fun eliminarCoche(id: String) {
        viewModelScope.launch {
            cocheUIState = CocheUIState.Cargando
            cocheUIState = try {
                trabajadorRepositorio.eliminarCoche(id)
                CocheUIState.EliminarExito(id)
            } catch (e: IOException) {
                CocheUIState.Error
            } catch (e: HttpException) {
                CocheUIState.Error
            }
        }
    }

    fun obtenerTrabajadores() {
        viewModelScope.launch {
            trabajadorUIState = TrabajadorUIState.Cargando
            trabajadorUIState = try {
                val listaTrabajadores = trabajadorRepositorio.obtenerTrabajadores()
                TrabajadorUIState.ObtenerExito(listaTrabajadores)
            } catch (e: IOException){
                TrabajadorUIState.Error
            } catch (e: HttpException){
                TrabajadorUIState.Error
            }
        }
    }

    fun insertarTrabajador(trabajador: Trabajador) {
        viewModelScope.launch {
            trabajadorUIState = TrabajadorUIState.Cargando
            trabajadorUIState = try {
                val trabajadorInsertado = trabajadorRepositorio.insertarTrabajador(trabajador)
                TrabajadorUIState.CrearExito(trabajadorInsertado)
            } catch (e: IOException){
                TrabajadorUIState.Error
            } catch (e: HttpException){
                TrabajadorUIState.Error
            }
        }
    }

    fun actualizarTrabajador(id: String, trabajador: Trabajador) {
        viewModelScope.launch {
            trabajadorUIState = TrabajadorUIState.Cargando
            trabajadorUIState = try {
                val trabajadorActualizado = trabajadorRepositorio.actualizarTrabajador(
                    id = id,
                    trabajador = trabajador
                )
                TrabajadorUIState.ActualizarExito(trabajadorActualizado)
            } catch (e: IOException){
                TrabajadorUIState.Error
            } catch (e: HttpException){
                TrabajadorUIState.Error
            }
        }
    }

    fun eliminarTrabajador(id: String) {
        viewModelScope.launch {
            trabajadorUIState = TrabajadorUIState.Cargando
            trabajadorUIState = try {
                trabajadorRepositorio.eliminarTrabajador(id)
                TrabajadorUIState.EliminarExito(id)
            } catch (e: IOException){
                TrabajadorUIState.Error
            } catch (e: HttpException){
                TrabajadorUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this[APPLICATION_KEY] as TrabajadorAplicacion)
                val trabajadorRepositorio = aplicacion.contenedor.trabajadorRepositorio
                TrabajadorViewModel(trabajadorRepositorio = trabajadorRepositorio)
            }
        }
    }
}