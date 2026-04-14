package com.example.unimypet.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Clase sellada que define todas las rutas de navegación de la aplicación.
 * Cada pantalla tiene una ruta única, un título para la UI y un icono.
 */
sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    /** Pantalla del catálogo de productos */
    data object Catalog : Screen(
        route = "catalog",
        title = "Catálogo",
        icon = Icons.Filled.Store
    )

    /** Pantalla de la galería de mascotas */
    data object Gallery : Screen(
        route = "gallery",
        title = "Galería",
        icon = Icons.Filled.Pets
    )

    /** Pantalla de cuidados con reproductor de audio */
    data object AudioCare : Screen(
        route = "audio_care",
        title = "Cuidados",
        icon = Icons.Filled.VolumeUp
    )

    /** Pantalla de detalle de un producto específico */
    data object ProductDetail : Screen(
        route = "product/{productId}",
        title = "Detalle",
        icon = Icons.Filled.Info
    ) {
        /** Genera la ruta con el ID del producto */
        fun createRoute(productId: Int) = "product/$productId"
    }

    /** Pantalla de detalle de una mascota específica */
    data object PetDetail : Screen(
        route = "pet/{petId}",
        title = "Detalle",
        icon = Icons.Filled.Info
    ) {
        /** Genera la ruta con el ID de la mascota */
        fun createRoute(petId: Int) = "pet/$petId"
    }
}

/**
 * Lista de pantallas que aparecen en la barra de navegación inferior.
 * Solo incluye las 3 pantallas principales (sin las de detalle).
 */
val bottomNavItems = listOf(
    Screen.Catalog,
    Screen.Gallery,
    Screen.AudioCare
)
