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
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.unimypet.data.Pet
import com.example.unimypet.data.PetType
import com.example.unimypet.ui.theme.BirdColor
import com.example.unimypet.ui.theme.CatColor
import com.example.unimypet.ui.theme.DogColor
import com.example.unimypet.ui.theme.FishColor
import com.example.unimypet.ui.theme.HamsterColor
import com.example.unimypet.ui.theme.RabbitColor

/**
 * Tarjeta visual para mostrar una mascota en la galería.
 * Incluye imagen placeholder con gradiente, nombre, raza y edad.
 *
 * @param pet Datos de la mascota a mostrar
 * @param onClick Acción al tocar la tarjeta
 * @param modifier Modificador de Compose
 */
@Composable
fun PetCard(
    pet: Pet,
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
            // Imagen placeholder con gradiente y icono de mascota
            PetImagePlaceholder(pet = pet)

            // Información de la mascota
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Nombre y emoji
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = pet.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = pet.type.emoji,
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                // Raza
                Text(
                    text = pet.breed,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Edad
                Text(
                    text = pet.age,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}


/**
 * Imagen placeholder con gradiente y icono de pata de mascota.
 * Muestra un indicador de video si la mascota tiene video disponible.
 */
@Composable
private fun PetImagePlaceholder(pet: Pet) {
    val color = getPetTypeColor(pet.type)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        color.copy(alpha = 0.6f),
                        color.copy(alpha = 0.85f),
                        color
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        if (pet.imageResId != 0) {
            // Mostrar imagen real si está disponible
            Image(
                painter = painterResource(id = pet.imageResId),
                contentDescription = pet.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            // Icono de mascota si no hay imagen
            Icon(
                imageVector = Icons.Filled.Pets,
                contentDescription = pet.type.displayName,
                modifier = Modifier.size(64.dp),
                tint = Color.White.copy(alpha = 0.85f)
            )
        }

        // Indicador de video disponible
        if (pet.hasVideo) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(
                        color = Color.Black.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Videocam,
                        contentDescription = "Video disponible",
                        modifier = Modifier.size(14.dp),
                        tint = Color.White
                    )
                    Text(
                        text = "Video",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
        }
    }
}

/**
 * Devuelve el color asociado a un tipo de mascota.
 */
fun getPetTypeColor(petType: PetType): Color {
    return when (petType) {
        PetType.DOG -> DogColor
        PetType.CAT -> CatColor
        PetType.RABBIT -> RabbitColor
        PetType.HAMSTER -> HamsterColor
        PetType.BIRD -> BirdColor
        PetType.FISH -> FishColor
    }
}
