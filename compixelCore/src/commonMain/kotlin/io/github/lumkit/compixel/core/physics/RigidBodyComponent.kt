package io.github.lumkit.compixel.core.physics

import io.github.lumkit.compixel.core.math.Vec2
import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity

class RigidBodyComponent(
    var velocity: Vec2 = Vec2.ZERO,
    var acceleration: Vec2 = Vec2.ZERO,
    var gravityScale: Float = 1f
) : Component {

    override fun update(entity: Entity, dt: Float) {
        velocity += (GRAVITY * gravityScale + acceleration) * dt
        entity.x += velocity.x * dt
        entity.y += velocity.y * dt
    }

    companion object {
        var GRAVITY = Vec2(0f, 980f)
    }
}
