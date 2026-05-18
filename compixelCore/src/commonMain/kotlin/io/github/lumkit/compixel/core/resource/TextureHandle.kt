package io.github.lumkit.compixel.core.resource

data class TextureHandle(val id: String)

data class TextureRegion(
    val texture: TextureHandle,
    val x: Int = 0,
    val y: Int = 0,
    val width: Int,
    val height: Int
)
