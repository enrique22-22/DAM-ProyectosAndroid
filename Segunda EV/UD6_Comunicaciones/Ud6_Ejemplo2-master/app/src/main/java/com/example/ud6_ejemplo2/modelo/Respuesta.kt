package com.example.ud6_ejemplo2.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RespuestaPersonajes(
    @SerialName(value = "results")
    val resultadosPersonajes: List<Personaje>
)

@Serializable
data class RespuestaPlanetas(
    @SerialName(value = "results")
    val resultadosPlanetas: List<Planetas>
)
