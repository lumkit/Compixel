package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderFrame

open class Scene {
    val entities = mutableListOf<Entity>()

    fun addEntity(entity: Entity): Entity {
        entities.add(entity)
        return entity
    }

    fun removeEntity(entity: Entity) {
        entities.remove(entity)
    }

    open fun update(dt: Float) {
        entities.forEach { it.update(dt) }
    }

    open fun lateUpdate(dt: Float) {
        entities.forEach { it.lateUpdate(dt) }
    }

    open fun render(frame: RenderFrame) {
        entities.forEach { it.render(frame) }
    }

    open fun onEnter() {}
    open fun onExit() {}
    open fun onPause() {}
    open fun onResume() {}
}
