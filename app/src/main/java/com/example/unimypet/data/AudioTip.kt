package com.example.unimypet.data

/**
 * Modelo de datos para un consejo de audio sobre cuidado de mascotas.
 *
 * @property id Identificador único del consejo
 * @property title Título del consejo de cuidado
 * @property description Breve descripción del contenido del audio
 * @property petType Tipo de mascota al que se refiere el consejo
 * @property durationText Duración estimada del audio (como texto, ej: "2:30")
 * @property audioResId ID del recurso de audio en res/raw (R.raw.xxx)
 */
data class AudioTip(
    val id: Int,
    val title: String,
    val description: String,
    val petType: PetType,
    val durationText: String,
    val audioResId: Int
)
