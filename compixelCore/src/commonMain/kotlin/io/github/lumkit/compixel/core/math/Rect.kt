package io.github.lumkit.compixel.core.math

data class Rect(
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float
) {
    val left get() = x
    val top get() = y
    val right get() = x + width
    val bottom get() = y + height

    fun contains(point: Vec2): Boolean =
        point.x in left..right && point.y in top..bottom

    fun overlaps(other: Rect): Boolean =
        left < other.right && right > other.left &&
            top < other.bottom && bottom > other.top
}
