package io.github.lumkit.compixel.core.physics

import io.github.lumkit.compixel.core.scene.Component
import io.github.lumkit.compixel.core.scene.Entity

class ColliderComponent(
    val collider: Collider,
    val layer: Int = 1,
    val mask: Int = 1,
    var onCollision: ((self: Entity, other: Entity) -> Unit)? = null
) : Component
