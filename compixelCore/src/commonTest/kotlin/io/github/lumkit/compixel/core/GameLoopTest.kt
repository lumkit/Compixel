package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.input.InputState
import io.github.lumkit.compixel.core.input.Key
import io.github.lumkit.compixel.core.loop.GameLoop
import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity
import io.github.lumkit.compixel.core.scene.Scene
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GameLoopTest {

    @Test
    fun firstTickProducesNoUpdate() {
        var updateCount = 0
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) { updateCount++ }
            override fun render(entity: Entity, frame: RenderFrame) {
                frame.submit(RenderCommand.Clear(0xFF000000))
            }
        }
        val scene = Scene().apply { addEntity(Entity().apply { addComponent(component) }) }
        val loop = GameLoop(scene)

        loop.tick(1_000_000_000L)
        assertEquals(0, updateCount)
    }

    @Test
    fun fixedStepAccumulation() {
        var updateCount = 0
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) { updateCount++ }
        }
        val scene = Scene().apply { addEntity(Entity().apply { addComponent(component) }) }
        val loop = GameLoop(scene, fixedDt = 1f / 60f)

        loop.tick(0L)
        loop.tick(34_000_000L) // 34ms > 2 * 16.67ms = 2 fixed steps at 60fps
        assertEquals(2, updateCount)
    }

    @Test
    fun deathSpiralProtection() {
        var updateCount = 0
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) { updateCount++ }
        }
        val scene = Scene().apply { addEntity(Entity().apply { addComponent(component) }) }
        val loop = GameLoop(scene, fixedDt = 1f / 60f, maxFrameTime = 0.25f)

        loop.tick(0L)
        loop.tick(2_000_000_000L) // 2 seconds gap - should be capped to 0.25s
        assertTrue(updateCount <= 15) // 0.25s / (1/60) = 15
    }

    @Test
    fun tickReturnsRenderCommands() {
        val component = object : Component {
            override fun render(entity: Entity, frame: RenderFrame) {
                frame.submit(RenderCommand.DrawRect(0f, 0f, 10f, 10f, 0xFFFF0000))
            }
        }
        val scene = Scene().apply { addEntity(Entity().apply { addComponent(component) }) }
        val loop = GameLoop(scene)

        val commands = loop.tick(0L)
        assertEquals(1, commands.size)
        assertTrue(commands[0] is RenderCommand.DrawRect)
    }

    @Test
    fun resetClearsState() {
        val scene = Scene()
        val loop = GameLoop(scene)
        loop.tick(0L)
        loop.tick(16_666_666L)
        loop.reset()
        // After reset, next tick should behave like first tick (dt=0)
        var updateCount = 0
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) { updateCount++ }
        }
        scene.addEntity(Entity().apply { addComponent(component) })
        loop.tick(100_000_000L)
        assertEquals(0, updateCount)
    }

    @Test
    fun pressAndReleaseBetweenRenderFramesIsVisibleOnNextFixedUpdate() {
        var justPressedSeen = 0
        var justReleasedSeen = 0
        val input = InputState()
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) {
                if (input.isKeyJustPressed(Key.SPACE)) {
                    justPressedSeen++
                }
                if (input.isKeyJustReleased(Key.SPACE)) {
                    justReleasedSeen++
                }
            }
        }
        val scene = Scene().apply { addEntity(Entity().apply { addComponent(component) }) }
        val loop = GameLoop(scene = scene, input = input, fixedDt = 1f / 60f)

        loop.tick(0L)

        input.onKeyDown(Key.SPACE)
        input.onKeyUp(Key.SPACE)

        loop.tick(5_000_000L)
        loop.tick(10_000_000L)
        loop.tick(20_000_000L)

        assertEquals(1, justPressedSeen)
        assertEquals(1, justReleasedSeen)
    }
}
