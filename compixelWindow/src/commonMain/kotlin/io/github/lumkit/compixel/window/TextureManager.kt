package io.github.lumkit.compixel.window

import androidx.compose.ui.graphics.ImageBitmap
import io.github.lumkit.compixel.core.resource.TextureHandle

class TextureManager {
    private val textures = mutableMapOf<String, ImageBitmap>()

    fun load(handle: TextureHandle, bitmap: ImageBitmap) {
        textures[handle.id] = bitmap
    }

    fun get(handle: TextureHandle): ImageBitmap? = textures[handle.id]

    fun unload(handle: TextureHandle) {
        textures.remove(handle.id)
    }

    fun clear() {
        textures.clear()
    }
}
