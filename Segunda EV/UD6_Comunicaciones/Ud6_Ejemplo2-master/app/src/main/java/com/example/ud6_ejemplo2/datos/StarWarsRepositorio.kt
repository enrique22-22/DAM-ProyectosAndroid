package com.example.ud6_ejemplo2.datos

import com.example.ud6_ejemplo2.conexion.StarWarsServicioApi
import com.example.ud6_ejemplo2.modelo.Respuesta

interface StarWarsRepositorio {
    suspend fun obtenerPersonajes(): Respuesta
    suspend fun obtenerPlanetas(): Respuesta
}

class ConexionStarWarsRepositorio(
    private val starWarsServicioApi: StarWarsServicioApi
) : StarWarsRepositorio {
    override suspend fun obtenerPersonajes(): Respuesta = starWarsServicioApi.obtenerPersonajes()
    override suspend fun obtenerPlanetas(): Respuesta = starWarsServicioApi.obtenerPlanetas()
}