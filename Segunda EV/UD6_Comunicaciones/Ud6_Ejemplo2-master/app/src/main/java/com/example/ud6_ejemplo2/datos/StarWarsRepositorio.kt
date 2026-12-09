package com.example.ud6_ejemplo2.datos

import com.example.ud6_ejemplo2.conexion.StarWarsServicioApi
import com.example.ud6_ejemplo2.modelo.RespuestaPersonajes
import com.example.ud6_ejemplo2.modelo.RespuestaPlanetas


interface StarWarsRepositorio {
    suspend fun obtenerPersonajes(): RespuestaPersonajes
    suspend fun obtenerPlanetas(): RespuestaPlanetas
}

class ConexionStarWarsRepositorio(
    private val starWarsServicioApi: StarWarsServicioApi
) : StarWarsRepositorio {
    override suspend fun obtenerPersonajes(): RespuestaPersonajes = starWarsServicioApi.obtenerPersonajes()
    override suspend fun obtenerPlanetas(): RespuestaPlanetas = starWarsServicioApi.obtenerPlanetas()
}