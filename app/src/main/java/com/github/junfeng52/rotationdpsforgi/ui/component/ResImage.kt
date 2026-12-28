package com.github.junfeng52.rotationdpsforgi.ui.component

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Caché de imágenes ya decodificadas y reducidas al tamaño con el que se dibujan. Los retratos y los splash arts son
 * PNG grandes: decodificarlos a tamaño completo cada vez que se entra en una pestaña es lo que más tarda.
 * Se decodifican fuera del hilo principal, una sola vez, y se reutilizan entre pestañas.
 */
object BitmapCache {
    private val cache = object : LruCache<String, ImageBitmap>(maxOf(16 * 1024 * 1024, (Runtime.getRuntime().maxMemory() / 6).toInt())) {
        override fun sizeOf(key: String, value: ImageBitmap): Int = value.width * value.height * 4
    }

    fun get(key: String): ImageBitmap? = cache.get(key)

    /** Decodifica [id] reduciéndolo (potencias de 2) mientras siga midiendo al menos [targetWidthPx] de ancho. */
    fun decode(ctx: Context, id: Int, targetWidthPx: Int, key: String): ImageBitmap? {
        cache.get(key)?.let { return it }
        val res = ctx.resources
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true; inScaled = false }
        BitmapFactory.decodeResource(res, id, bounds)
        var sample = 1
        while (bounds.outWidth > 0 && bounds.outWidth / (sample * 2) >= targetWidthPx) sample *= 2
        val opts = BitmapFactory.Options().apply { inSampleSize = sample; inScaled = false; inPreferredConfig = Bitmap.Config.ARGB_8888 }
        val bmp = BitmapFactory.decodeResource(res, id, opts)?.asImageBitmap() ?: return null
        cache.put(key, bmp)
        return bmp
    }
}

@Composable
fun rememberResBitmap(@DrawableRes id: Int, targetWidthPx: Int): ImageBitmap? {
    val ctx = LocalContext.current.applicationContext
    val key = "$id@$targetWidthPx"
    var bmp by remember(key) { mutableStateOf(BitmapCache.get(key)) }
    if (bmp == null) {
        LaunchedEffect(key) { bmp = withContext(Dispatchers.IO) { BitmapCache.decode(ctx, id, targetWidthPx, key) } }
    }
    return bmp
}

/** Como `Image(painterResource(id))`, pero con la imagen reducida y en caché (y sin bloquear la interfaz al cargarla). */
@Composable
fun ResImage(
    @DrawableRes id: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    alignment: Alignment = Alignment.Center,
    targetWidthPx: Int = 256
) {
    val bmp = rememberResBitmap(id, targetWidthPx)
    if (bmp != null) {
        Image(bitmap = bmp, contentDescription = contentDescription, modifier = modifier, alignment = alignment, contentScale = contentScale)
    } else {
        Box(modifier)
    }
}
