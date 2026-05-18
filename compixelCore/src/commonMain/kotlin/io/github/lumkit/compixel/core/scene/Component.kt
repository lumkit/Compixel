package io.github.lumkit.compixel.core.scene

import io.github.lumkit.compixel.core.render.RenderFrame

interface Component {
    fun update(entity: Entity, dt: Float) {}
    fun lateUpdate(entity: Entity, dt: Float) {}
    fun render(entity: Entity, frame: RenderFrame) {}
}
