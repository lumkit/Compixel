package io.github.lumkit.compixel.core.physics

sealed interface Collider {
    data class Box(
        val offsetX: Float = 0f,
        val offsetY: Float = 0f,
        val width: Float,
        val height: Float
    ) : Collider

    data class Circle(
        val offsetX: Float = 0f,
        val offsetY: Float = 0f,
        val radius: Float
    ) : Collider
}
