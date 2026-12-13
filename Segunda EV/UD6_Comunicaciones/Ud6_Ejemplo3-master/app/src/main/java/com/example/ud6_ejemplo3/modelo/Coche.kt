package com.example.ud6_ejemplo3.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Coche(
    @SerialName(value = "id")
    val id: String = "",
    @SerialName(value = "marca")
    val marca: String,
    @SerialName(value = "modelo")
    val modelo: String,
    @SerialName(value = "matricula")
    val matricula: String
)