package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderFrame

class Entity {
    var x: Float = 0f
    var y: Float = 0f
    val components = mutableListOf<Component>()

    fun addComponent(component: Component): Entity {
        components.add(component)
        return this
    }

    inline fun <reified T : Component> getComponent(): T? =
        components.firstOrNull { it is T } as? T

    fun update(dt: Float) {
        components.forEach { it.update(this, dt) }
    }

    fun lateUpdate(dt: Float) {
        components.forEach { it.lateUpdate(this, dt) }
    }

    fun render(frame: RenderFrame) {
        components.forEach { it.render(this, frame) }
    }
}
