package io.github.lumkit.compixel.core.camera

import io.github.lumkit.compixel.core.math.Rect
import io.github.lumkit.compixel.core.math.Vec2

class Camera2D(
    var position: Vec2 = Vec2.ZERO,
    var zoom: Float = 1f
) {
    fun worldToScreen(worldPos: Vec2, viewportSize: Vec2): Vec2 {
        val centered = worldPos - position
        val scaled = centered * zoom
        return scaled + viewportSize / 2f
    }

    fun screenToWorld(screenPos: Vec2, viewportSize: Vec2): Vec2 {
        val centered = screenPos - viewportSize / 2f
        val unscaled = centered / zoom
        return unscaled + position
    }

    fun getViewBounds(viewportSize: Vec2): Rect {
        val halfWidth = viewportSize.x / (2f * zoom)
        val halfHeight = viewportSize.y / (2f * zoom)
        return Rect(
            x = position.x - halfWidth,
            y = position.y - halfHeight,
            width = halfWidth * 2f,
            height = halfHeight * 2f
        )
    }
}
