package com.example.ud6_ejemplo1.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RespuestaPersonajes(
    @SerialName(value = "results")
    val resultados: List<Personaje>
)

@Serializable
data class RespuestaNaves(
    @SerialName(value = "results")
    val resultadosNaves: List<Naves>
)