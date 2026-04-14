package com.example.unimypet.data

/**
 * Enumeración de los tipos de mascotas disponibles.
 * Cada tipo tiene un emoji representativo y nombre en español.
 */
enum class PetType(val displayName: String, val emoji: String) {
    DOG("Perro", "🐕"),
    CAT("Gato", "🐈"),
    RABBIT("Conejo", "🐇"),
    HAMSTER("Hámster", "🐹"),
    BIRD("Ave", "🐦"),
    FISH("Pez", "🐟")
}

/**
 * Modelo de datos para una mascota disponible en la tienda.
 *
 * @property id Identificador único de la mascota
 * @property name Nombre de la mascota
 * @property breed Raza o especie
 * @property age Edad de la mascota (texto descriptivo)
 * @property description Descripción detallada de la mascota
 * @property type Tipo de mascota (perro, gato, etc.)
 * @property hasVideo Indica si hay un video disponible para esta mascota
 */
data class Pet(
    val id: Int,
    val name: String,
    val breed: String,
    val age: String,
    val description: String,
    val type: PetType,
    val hasVideo: Boolean = false,
    val videoResId: Int = 0,
    val imageResId: Int = 0
)
