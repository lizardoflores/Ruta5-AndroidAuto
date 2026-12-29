package com.lizardo.ruta5auto.data

data class PoiItem(
    val lugar: String,
    val tipoParada: String,
    val km: String,
    val lat: Double,
    val lng: Double,
    val sentido: String
)
