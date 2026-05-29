package io.github.lumkit.compixel.core.loop

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.physics.PhysicsWorld
import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Scene
import io.github.lumkit.compixel.core.scene.SceneManager

class GameLoop(
    val scene: Scene? = null,
    val input: InputState = InputState(),
    val physicsWorld: PhysicsWorld? = null,
    val sceneManager: SceneManager? = null,
    val fixedDt: Float = 1f / 60f,
    private val maxFrameTime: Float = 0.25f
) {
    private var accumulator = 0f
    private var lastTimeNanos = 0L
    private var initialized = false
    private val frame = RenderFrame()

    private val activeScene: Scene?
        get() = sceneManager?.currentScene ?: scene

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
            input.beginUpdate()
            val s = activeScene
            s?.update(fixedDt)
            if (s != null) {
                physicsWorld?.step(s)
            }
            input.endUpdate()
            accumulator -= fixedDt
        }

        activeScene?.lateUpdate(dt)

        frame.clear()
        activeScene?.render(frame)
        return frame.drain()
    }

    fun reset() {
        accumulator = 0f
        lastTimeNanos = 0L
        initialized = false
        frame.clear()
    }
}
