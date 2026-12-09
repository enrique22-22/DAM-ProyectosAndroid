package com.example.ud6_ejemplo2.conexion

import com.example.ud6_ejemplo2.modelo.RespuestaPersonajes
import com.example.ud6_ejemplo2.modelo.RespuestaPlanetas
import retrofit2.http.GET

interface StarWarsServicioApi {
    @GET("people")
    suspend fun obtenerPersonajes(): RespuestaPersonajes

    @GET("planets")
    suspend fun obtenerPlanetas(): RespuestaPlanetas
}