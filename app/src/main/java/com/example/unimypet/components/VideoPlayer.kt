package com.example.unimypet.components

import android.net.Uri
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VideocamOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

/**
 * Componente de reproductor de video que envuelve el VideoView nativo de Android
 * dentro de Jetpack Compose usando AndroidView.
 *
 * Si se proporciona un videoResId válido (> 0), reproduce el video desde
 * los recursos raw. Si no hay video disponible, muestra un placeholder.
 *
 * @param videoResId ID del recurso de video en res/raw (0 si no hay video)
 * @param modifier Modificador de Compose
 */
@Composable
fun VideoPlayer(
    videoResId: Int,
    modifier: Modifier = Modifier
) {
    if (videoResId > 0) {
        // Reproductor de video funcional
        VideoPlayerContent(videoResId = videoResId, modifier = modifier)
    } else {
        // Placeholder cuando no hay video disponible
        VideoPlaceholder(modifier = modifier)
    }
}

/**
 * Contenido del reproductor de video usando VideoView nativo.
 * Incluye controles de reproducción (MediaController).
 */
@Composable
private fun VideoPlayerContent(
    videoResId: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    // Recordar la referencia al VideoView para limpieza
    val videoView = remember { VideoView(context) }

    // Limpieza del VideoView cuando el composable se destruye
    DisposableEffect(Unit) {
        onDispose {
            videoView.stopPlayback()
        }
    }

    AndroidView(
        factory = {
            videoView.apply {
                // Configurar URI del recurso de video
                val uri = Uri.parse(
                    "android.resource://${context.packageName}/$videoResId"
                )
                setVideoURI(uri)

                // Agregar controles de reproducción (play, pause, seek)
                val mediaController = MediaController(context)
                mediaController.setAnchorView(this)
                setMediaController(mediaController)

                // Preparar para reproducción manual
                setOnPreparedListener { mp ->
                    mp.isLooping = false
                }
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(12.dp))
    )
}

/**
 * Placeholder visual cuando no hay video disponible.
 * Muestra un icono y texto informativo.
 */
@Composable
private fun VideoPlaceholder(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.VideocamOff,
                contentDescription = "Video no disponible",
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
            Text(
                text = "Video no disponible",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
