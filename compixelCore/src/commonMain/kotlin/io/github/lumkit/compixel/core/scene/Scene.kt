package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderFrame

class Scene {
    val entities = mutableListOf<Entity>()

    fun addEntity(entity: Entity): Entity {
        entities.add(entity)
        return entity
    }

    fun removeEntity(entity: Entity) {
        entities.remove(entity)
    }

    fun update(dt: Float) {
        entities.forEach { it.update(dt) }
    }

    fun render(frame: RenderFrame) {
        entities.forEach { it.render(frame) }
    }
}
