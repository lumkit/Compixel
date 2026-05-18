package io.github.lumkit.compixel.core.render

import io.github.lumkit.compixel.core.resource.TextureHandle

sealed interface RenderCommand {
    data class Clear(val color: Long) : RenderCommand

    data class DrawRect(
        val x: Float,
        val y: Float,
        val width: Float,
        val height: Float,
        val color: Long
    ) : RenderCommand

    data class DrawCircle(
        val cx: Float,
        val cy: Float,
        val radius: Float,
        val color: Long
    ) : RenderCommand

    data class DrawLine(
        val x1: Float,
        val y1: Float,
        val x2: Float,
        val y2: Float,
        val strokeWidth: Float = 1f,
        val color: Long
    ) : RenderCommand

    data class DrawImage(
        val textureHandle: TextureHandle,
        val x: Float,
        val y: Float,
        val width: Float,
        val height: Float,
        val srcX: Int = 0,
        val srcY: Int = 0,
        val srcWidth: Int = -1,
        val srcHeight: Int = -1
    ) : RenderCommand
}
