package com.example.unimypet.data

/**
 * Enumeración de las categorías de productos disponibles en la tienda.
 * Cada categoría tiene un nombre en español para mostrarse en la UI.
 */
enum class ProductCategory(val displayName: String) {
    FOOD("Alimento"),
    TOYS("Juguetes"),
    ACCESSORIES("Accesorios"),
    HYGIENE("Higiene")
}

/**
 * Modelo de datos para un producto de la tienda de mascotas.
 *
 * @property id Identificador único del producto
 * @property name Nombre del producto
 * @property description Descripción detallada del producto
 * @property price Precio del producto en moneda local
 * @property category Categoría del producto
 */
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: ProductCategory,
    val imageResId: Int = 0
)
