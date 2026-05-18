package io.github.lumkit.compixel.core.animation

class Animation(
    val frames: List<AnimationFrame>,
    val loop: Boolean = true
) {
    val totalDuration: Float = frames.fold(0f) { acc, f -> acc + f.duration }
}
