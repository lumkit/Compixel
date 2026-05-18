package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.render.RenderCommand
import io.github.lumkit.compixel.core.render.RenderFrame
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity
import io.github.lumkit.compixel.core.scene.Scene
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class SceneTest {

    @Test
    fun entityUpdateCallsComponents() {
        var updateCount = 0
        val component = object : Component {
            override fun update(entity: Entity, dt: Float) { updateCount++ }
        }
        val entity = Entity().apply { addComponent(component) }
        val scene = Scene().apply { addEntity(entity) }

        scene.update(1f / 60f)
        assertEquals(1, updateCount)
    }

    @Test
    fun entityRenderCallsComponents() {
        val frame = RenderFrame()
        val component = object : Component {
            override fun render(entity: Entity, frame: RenderFrame) {
                frame.submit(RenderCommand.DrawRect(entity.x, entity.y, 10f, 10f, 0xFFFFFFFF))
            }
        }
        val entity = Entity().apply {
            x = 5f; y = 10f
            addComponent(component)
        }
        val scene = Scene().apply { addEntity(entity) }

        scene.render(frame)
        val commands = frame.drain()
        assertEquals(1, commands.size)
        val cmd = commands[0] as RenderCommand.DrawRect
        assertEquals(5f, cmd.x)
        assertEquals(10f, cmd.y)
    }

    @Test
    fun getComponentByType() {
        class MarkerComponent : Component
        val entity = Entity().apply { addComponent(MarkerComponent()) }
        assertNotNull(entity.getComponent<MarkerComponent>())
    }

    @Test
    fun addAndRemoveEntity() {
        val scene = Scene()
        val entity = scene.addEntity(Entity())
        assertEquals(1, scene.entities.size)
        scene.removeEntity(entity)
        assertEquals(0, scene.entities.size)
    }
}
