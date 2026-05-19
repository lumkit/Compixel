package io.github.lumkit.compixel.core.physics

import io.github.lumkit.compixel.core.scene.Scene

class PhysicsWorld {

    fun step(scene: Scene) {
        val colliders = scene.entities
            .mapNotNull { entity ->
                entity.getComponent<ColliderComponent>()?.let { entity to it }
            }

        for (i in colliders.indices) {
            for (j in i + 1 until colliders.size) {
                val (entityA, compA) = colliders[i]
                val (entityB, compB) = colliders[j]

                if (compA.layer and compB.mask == 0 && compB.layer and compA.mask == 0) continue

                if (CollisionUtil.check(entityA, compA.collider, entityB, compB.collider)) {
                    compA.onCollision?.invoke(entityA, entityB)
                    compB.onCollision?.invoke(entityB, entityA)
                }
            }
        }
    }
}
