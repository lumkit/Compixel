package io.github.lumkit.compixel.core.physics

import io.github.lumkit.compixel.core.scene.Entity

object CollisionUtil {

    fun check(a: Entity, ca: Collider, b: Entity, cb: Collider): Boolean = when {
        ca is Collider.Box && cb is Collider.Box -> boxVsBox(a, ca, b, cb)
        ca is Collider.Circle && cb is Collider.Circle -> circleVsCircle(a, ca, b, cb)
        ca is Collider.Box && cb is Collider.Circle -> boxVsCircle(a, ca, b, cb)
        ca is Collider.Circle && cb is Collider.Box -> boxVsCircle(b, cb, a, ca)
        else -> false
    }

    private fun boxVsBox(a: Entity, ca: Collider.Box, b: Entity, cb: Collider.Box): Boolean {
        val aLeft = a.x + ca.offsetX
        val aTop = a.y + ca.offsetY
        val bLeft = b.x + cb.offsetX
        val bTop = b.y + cb.offsetY
        return aLeft < bLeft + cb.width &&
            aLeft + ca.width > bLeft &&
            aTop < bTop + cb.height &&
            aTop + ca.height > bTop
    }

    private fun circleVsCircle(a: Entity, ca: Collider.Circle, b: Entity, cb: Collider.Circle): Boolean {
        val dx = (a.x + ca.offsetX) - (b.x + cb.offsetX)
        val dy = (a.y + ca.offsetY) - (b.y + cb.offsetY)
        val distSq = dx * dx + dy * dy
        val rSum = ca.radius + cb.radius
        return distSq <= rSum * rSum
    }

    private fun boxVsCircle(boxEntity: Entity, box: Collider.Box, circleEntity: Entity, circle: Collider.Circle): Boolean {
        val cx = circleEntity.x + circle.offsetX
        val cy = circleEntity.y + circle.offsetY
        val bx = boxEntity.x + box.offsetX
        val by = boxEntity.y + box.offsetY

        val closestX = cx.coerceIn(bx, bx + box.width)
        val closestY = cy.coerceIn(by, by + box.height)

        val dx = cx - closestX
        val dy = cy - closestY
        return dx * dx + dy * dy <= circle.radius * circle.radius
    }
}
