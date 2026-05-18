package io.github.lumkit.compixel.core

import io.github.lumkit.compixel.core.math.Vec2
import io.github.lumkit.compixel.core.physics.RigidBodyComponent
import io.github.lumkit.compixel.core.scene.Entity
import kotlin.test.Test
import kotlin.test.assertTrue

class RigidBodyTest {

    @Test
    fun gravityAcceleratesDownward() {
        RigidBodyComponent.GRAVITY = Vec2(0f, 980f)
        val rb = RigidBodyComponent(velocity = Vec2.ZERO, gravityScale = 1f)
        val entity = Entity().apply { x = 0f; y = 0f; addComponent(rb) }

        entity.update(1f / 60f)
        assertTrue(rb.velocity.y > 0f)
        assertTrue(entity.y > 0f)
    }

    @Test
    fun zeroGravityScale() {
        RigidBodyComponent.GRAVITY = Vec2(0f, 980f)
        val rb = RigidBodyComponent(velocity = Vec2(100f, 0f), gravityScale = 0f)
        val entity = Entity().apply { x = 0f; y = 0f; addComponent(rb) }

        entity.update(1f)
        assertTrue(entity.x > 0f)
        assertTrue(entity.y == 0f)
    }

    @Test
    fun accelerationApplied() {
        RigidBodyComponent.GRAVITY = Vec2.ZERO
        val rb = RigidBodyComponent(velocity = Vec2.ZERO, acceleration = Vec2(100f, 0f))
        val entity = Entity().apply { x = 0f; y = 0f; addComponent(rb) }

        entity.update(1f)
        assertTrue(rb.velocity.x > 0f)
        assertTrue(entity.x > 0f)
    }

    @Test
    fun velocityIntegration() {
        RigidBodyComponent.GRAVITY = Vec2.ZERO
        val rb = RigidBodyComponent(velocity = Vec2(60f, 0f))
        val entity = Entity().apply { x = 0f; y = 0f; addComponent(rb) }

        entity.update(1f)
        assertTrue(kotlin.math.abs(entity.x - 60f) < 0.01f)
    }
}
