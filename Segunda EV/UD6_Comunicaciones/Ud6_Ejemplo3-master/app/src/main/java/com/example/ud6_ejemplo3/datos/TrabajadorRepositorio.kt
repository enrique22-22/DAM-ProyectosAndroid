package com.example.ud6_ejemplo3.datos

import com.example.ud6_ejemplo3.conexion.DepartamentoServicioApi
import com.example.ud6_ejemplo3.conexion.TrabajadoresServicioApi
import com.example.ud6_ejemplo3.modelo.Coche
import com.example.ud6_ejemplo3.modelo.Departamento
import com.example.ud6_ejemplo3.modelo.Trabajador

interface TrabajadorRepositorio {
    suspend fun obtenerTrabajadores(): List<Trabajador>
    suspend fun insertarTrabajador(trabajador: Trabajador): Trabajador
    suspend fun actualizarTrabajador(id: String, trabajador: Trabajador): Trabajador
    suspend fun eliminarTrabajador(id: String): Trabajador

    suspend fun obtenerCoches(): List<Coche>
    suspend fun insertarCoche(coche: Coche): Coche
    suspend fun actualizarCoche(id: String, coche: Coche): Coche
    suspend fun eliminarCoche(id: String): Coche

    suspend fun obtenerDepartamento(): Departamento
    suspend fun actualizarDepartamento(id: String, departamento: Departamento) : Departamento

}

class ConexionTrabajadorRepositorio(
    private val trabajadoresServicioApi: TrabajadoresServicioApi,
    private val departamentoServicioApi: DepartamentoServicioApi
) : TrabajadorRepositorio {
    override suspend fun obtenerTrabajadores(): List<Trabajador> = trabajadoresServicioApi.obtenerTrabajadores()
    override suspend fun insertarTrabajador(trabajador: Trabajador):Trabajador = trabajadoresServicioApi.insertarTrabajador(trabajador)
    override suspend fun actualizarTrabajador(id: String, trabajador: Trabajador): Trabajador  = trabajadoresServicioApi.actualizarTrabajador(id, trabajador)
    override suspend fun eliminarTrabajador(id: String): Trabajador = trabajadoresServicioApi.eliminarTrabajador(id)

    override suspend fun obtenerCoches(): List<Coche> = trabajadoresServicioApi.obtenerCoches()
    override suspend fun insertarCoche(coche: Coche): Coche = trabajadoresServicioApi.insertarCoche(coche)
    override suspend fun actualizarCoche(id: String, coche: Coche): Coche = trabajadoresServicioApi.actualizarCoche(id, coche)
    override suspend fun eliminarCoche(id: String): Coche = trabajadoresServicioApi.eliminarCoche(id)

    override suspend fun obtenerDepartamento(): Departamento = departamentoServicioApi.obtenerDepartamento()
    override suspend fun actualizarDepartamento(id: String, departamento: Departamento): Departamento = departamentoServicioApi.actualizarDepartamento(id, departamento)
}