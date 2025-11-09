package com.example.calculadoraimc.model

// Este modelo es para guardar los datos que me esten resultando del
// calculo del Imc
data class ImcResultado(
    val imc: Double = 0.0,
    val clasificacion: String = "",
    val color: Long = 0xFFFFFFFF
)
