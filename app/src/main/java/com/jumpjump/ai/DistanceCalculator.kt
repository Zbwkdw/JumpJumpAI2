package com.jumpjump.ai

import kotlin.math.sqrt

class DistanceCalculator {

    fun calculate(
        playerX: Float,
        playerY: Float,
        targetX: Float,
        targetY: Float
    ): Float {
        val dx = targetX - playerX
        val dy = targetY - playerY

        return sqrt(dx * dx + dy * dy)
    }

    fun calculatePressTime(
        distance: Float,
        factor: Float
    ): Long {
        return (distance * factor)
            .toLong()
            .coerceIn(100L, 2500L)
    }
}
