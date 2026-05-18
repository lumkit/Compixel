package io.github.lumkit.compixel.core.animation

class AnimationState(var animation: Animation) {
    var currentFrameIndex: Int = 0
        private set
    var elapsed: Float = 0f
        private set
    var isFinished: Boolean = false
        private set

    fun reset() {
        currentFrameIndex = 0
        elapsed = 0f
        isFinished = false
    }

    fun update(dt: Float) {
        if (isFinished || animation.frames.isEmpty()) return

        elapsed += dt
        val frame = animation.frames[currentFrameIndex]
        if (elapsed >= frame.duration) {
            elapsed -= frame.duration
            currentFrameIndex++
            if (currentFrameIndex >= animation.frames.size) {
                if (animation.loop) {
                    currentFrameIndex = 0
                } else {
                    currentFrameIndex = animation.frames.size - 1
                    isFinished = true
                }
            }
        }
    }

    fun currentFrame(): AnimationFrame = animation.frames[currentFrameIndex]
}
