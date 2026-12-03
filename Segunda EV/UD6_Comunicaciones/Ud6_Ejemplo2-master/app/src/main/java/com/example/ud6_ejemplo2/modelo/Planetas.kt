package com.example.ud6_ejemplo2.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Planetas(
    @SerialName(value = "name")
    val nombre: String,
    @SerialName(value = "terrain")
    val terreno: String
)