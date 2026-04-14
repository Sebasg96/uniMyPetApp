package com.example.unimypet.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Shower
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.unimypet.data.Product
import com.example.unimypet.data.ProductCategory
import com.example.unimypet.ui.theme.AccessoryColor
import com.example.unimypet.ui.theme.FoodColor
import com.example.unimypet.ui.theme.HygieneColor
import com.example.unimypet.ui.theme.ToyColor

/**
 * Tarjeta visual para mostrar un producto en el catálogo.
 * Incluye una imagen placeholder con gradiente, nombre, precio y categoría.
 *
 * @param product Datos del producto a mostrar
 * @param onClick Acción al tocar la tarjeta
 * @param modifier Modificador de Compose
 */
@Composable
fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column {
            // Imagen placeholder con gradiente y icono
            ProductImagePlaceholder(product = product)

            // Información del producto
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Nombre del producto
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Precio
                Text(
                    text = "$${String.format("%.2f", product.price)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                // Badge de categoría
                SuggestionChip(
                    onClick = { },
                    label = {
                        Text(
                            text = product.category.displayName,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    colors = SuggestionChipDefaults.suggestionChipColors(
                        containerColor = getCategoryColor(product.category).copy(alpha = 0.15f),
                        labelColor = getCategoryColor(product.category)
                    )
                )
            }
        }
    }
}


/**
 * Imagen placeholder con gradiente de colores y un icono central
 * representativo de la categoría del producto.
 */
@Composable
private fun ProductImagePlaceholder(product: Product) {
    val color = getCategoryColor(product.category)
    val icon = getCategoryIcon(product.category)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        color.copy(alpha = 0.7f),
                        color.copy(alpha = 0.9f),
                        color
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        if (product.imageResId != 0) {
            // Mostrar imagen real si está disponible
            Image(
                painter = painterResource(id = product.imageResId),
                contentDescription = product.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            // Icono de categoría si no hay imagen
            Icon(
                imageVector = icon,
                contentDescription = product.category.displayName,
                modifier = Modifier.size(56.dp),
                tint = Color.White.copy(alpha = 0.9f)
            )
        }
    }
}

/**
 * Devuelve el color asociado a una categoría de producto.
 */
fun getCategoryColor(category: ProductCategory): Color {
    return when (category) {
        ProductCategory.FOOD -> FoodColor
        ProductCategory.TOYS -> ToyColor
        ProductCategory.ACCESSORIES -> AccessoryColor
        ProductCategory.HYGIENE -> HygieneColor
    }
}

/**
 * Devuelve el icono Material asociado a una categoría de producto.
 */
fun getCategoryIcon(category: ProductCategory): ImageVector {
    return when (category) {
        ProductCategory.FOOD -> Icons.Filled.Restaurant
        ProductCategory.TOYS -> Icons.Filled.SportsEsports
        ProductCategory.ACCESSORIES -> Icons.Filled.Favorite
        ProductCategory.HYGIENE -> Icons.Filled.Spa
    }
}
