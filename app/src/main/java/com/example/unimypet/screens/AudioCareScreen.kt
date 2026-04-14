package com.example.unimypet.screens

import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.unimypet.components.AudioPlayerBar
import com.example.unimypet.components.getPetTypeColor
import com.example.unimypet.data.AudioTip
import com.example.unimypet.data.SampleData
import kotlinx.coroutines.delay

/**
 * Pantalla de cuidados de mascotas con reproductor de audio.
 * Muestra una lista de consejos de cuidado. Al seleccionar uno,
 * aparece un reproductor de audio integrado con controles completos.
 */
@Composable
fun AudioCareScreen() {
    val context = LocalContext.current

    // Estado del reproductor de audio
    var selectedTipId by remember { mutableIntStateOf(-1) }
    var isPlaying by remember { mutableStateOf(false) }
    var currentPosition by remember { mutableIntStateOf(0) }
    var duration by remember { mutableIntStateOf(0) }
    var mediaPlayerError by remember { mutableStateOf(false) }

    // MediaPlayer persistente durante el ciclo de vida de la pantalla
    val mediaPlayer = remember { MediaPlayer() }

    // Limpieza del MediaPlayer al salir de la pantalla
    DisposableEffect(Unit) {
        onDispose {
            try {
                if (mediaPlayer.isPlaying) {
                    mediaPlayer.stop()
                }
                mediaPlayer.release()
            } catch (e: Exception) {
                // Ignorar errores durante la limpieza
            }
        }
    }

    // Cuando cambia el tip seleccionado, preparar el nuevo audio
    LaunchedEffect(selectedTipId) {
        if (selectedTipId >= 0) {
            val tip = SampleData.audioTips.find { it.id == selectedTipId }
            tip?.let {
                try {
                    mediaPlayerError = false
                    mediaPlayer.reset()
                    val afd = context.resources.openRawResourceFd(it.audioResId)
                    mediaPlayer.setDataSource(
                        afd.fileDescriptor,
                        afd.startOffset,
                        afd.length
                    )
                    afd.close()
                    mediaPlayer.prepare()
                    duration = mediaPlayer.duration
                    currentPosition = 0
                    isPlaying = false
                } catch (e: Exception) {
                    mediaPlayerError = true
                    duration = 0
                    currentPosition = 0
                    isPlaying = false
                }
            }
        }
    }

    // Actualizar la posición del audio periódicamente mientras se reproduce
    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            try {
                if (mediaPlayer.isPlaying) {
                    currentPosition = mediaPlayer.currentPosition
                }
                // Verificar si llegó al final
                if (currentPosition >= duration && duration > 0) {
                    isPlaying = false
                    currentPosition = 0
                    mediaPlayer.seekTo(0)
                }
            } catch (e: Exception) {
                isPlaying = false
            }
            delay(100) // Actualizar cada 100ms para animación fluida
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header de la pantalla
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "🔊 Cuidados de Mascotas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Escucha consejos sobre el cuidado de tus mascotas",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        // Lista de consejos de audio
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                top = 8.dp,
                bottom = 16.dp
            )
        ) {
            items(
                items = SampleData.audioTips,
                key = { it.id }
            ) { tip ->
                AudioTipCard(
                    tip = tip,
                    isSelected = selectedTipId == tip.id,
                    isPlaying = isPlaying && selectedTipId == tip.id,
                    onClick = {
                        if (selectedTipId == tip.id) {
                            // Toggle play/pause si ya está seleccionado
                            selectedTipId = tip.id // ya seleccionado
                        } else {
                            // Si hay algo reproduciéndose, detenerlo
                            if (isPlaying) {
                                try {
                                    mediaPlayer.pause()
                                } catch (e: Exception) { }
                                isPlaying = false
                            }
                            selectedTipId = tip.id
                        }
                    }
                )

                // Mostrar reproductor debajo del tip seleccionado
                if (selectedTipId == tip.id && !mediaPlayerError) {
                    AudioPlayerBar(
                        isPlaying = isPlaying,
                        currentPosition = currentPosition,
                        duration = duration,
                        onPlayPause = {
                            try {
                                if (isPlaying) {
                                    mediaPlayer.pause()
                                    isPlaying = false
                                } else {
                                    mediaPlayer.start()
                                    isPlaying = true
                                }
                            } catch (e: Exception) {
                                mediaPlayerError = true
                                isPlaying = false
                            }
                        },
                        onStop = {
                            try {
                                mediaPlayer.pause()
                                mediaPlayer.seekTo(0)
                                currentPosition = 0
                                isPlaying = false
                            } catch (e: Exception) {
                                mediaPlayerError = true
                            }
                        },
                        onSeek = { progress ->
                            try {
                                val newPosition = (progress * duration).toInt()
                                mediaPlayer.seekTo(newPosition)
                                currentPosition = newPosition
                            } catch (e: Exception) {
                                // Ignorar errores de seek
                            }
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Mostrar error si el audio falló
                if (selectedTipId == tip.id && mediaPlayerError) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = "⚠️ Error al cargar el audio",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Tarjeta de un consejo de audio individual.
 * Muestra el icono del tipo de mascota, título, descripción y duración.
 *
 * @param tip Datos del consejo de audio
 * @param isSelected Si esta tarjeta está seleccionada actualmente
 * @param isPlaying Si el audio de esta tarjeta se está reproduciendo
 * @param onClick Acción al tocar la tarjeta
 */
@Composable
private fun AudioTipCard(
    tip: AudioTip,
    isSelected: Boolean,
    isPlaying: Boolean,
    onClick: () -> Unit
) {
    val petColor = getPetTypeColor(tip.petType)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 3.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Icono circular con el tipo de mascota
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                petColor.copy(alpha = 0.7f),
                                petColor
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isPlaying) {
                    Icon(
                        imageVector = Icons.Filled.MusicNote,
                        contentDescription = "Reproduciendo",
                        modifier = Modifier.size(28.dp),
                        tint = Color.White
                    )
                } else {
                    Icon(
                        imageVector = Icons.Filled.Pets,
                        contentDescription = tip.petType.displayName,
                        modifier = Modifier.size(28.dp),
                        tint = Color.White
                    )
                }
            }

            // Información del consejo
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = tip.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = tip.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isSelected)
                        MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "⏱ ${tip.durationText}  •  ${tip.petType.emoji} ${tip.petType.displayName}",
                    style = MaterialTheme.typography.labelSmall,
                    color = petColor
                )
            }
        }
    }
}
