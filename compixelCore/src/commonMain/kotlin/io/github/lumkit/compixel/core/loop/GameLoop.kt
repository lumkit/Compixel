package io.github.lumkit.compixel.core.loop

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Scene

class GameLoop(
    val scene: Scene,
    val input: InputState = InputState(),
    val fixedDt: Float = 1f / 60f,
    private val maxFrameTime: Float = 0.25f
) {
    private var accumulator = 0f
    private var lastTimeNanos = 0L
    private var initialized = false
    private val frame = RenderFrame()

    fun tick(frameTimeNanos: Long): List<RenderCommand> {
        val rawDt = if (!initialized) {
            initialized = true
            0f
        } else {
            (frameTimeNanos - lastTimeNanos) / 1_000_000_000f
        }
        lastTimeNanos = frameTimeNanos
        val dt = rawDt.coerceAtMost(maxFrameTime)
        accumulator += dt

        while (accumulator >= fixedDt) {
            scene.update(fixedDt)
            accumulator -= fixedDt
        }

        frame.clear()
        scene.render(frame)
        input.endFrame()
        return frame.drain()
    }

    fun reset() {
        accumulator = 0f
        lastTimeNanos = 0L
        initialized = false
        frame.clear()
    }
}
