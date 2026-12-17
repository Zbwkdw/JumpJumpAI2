package com.jumpjump.ai

class LearningEngine {

    private var factor = 1.35f
    private var learningRate = 0.05f

    fun getFactor(): Float {
        return factor
    }

    fun update(
        distance: Float,
        pressTime: Long,
        landedTooFar: Boolean
    ) {
        if (distance <= 0f || pressTime <= 0L) return

        val actualFactor = pressTime.toFloat() / distance

        factor = if (landedTooFar) {
            factor - learningRate * (actualFactor - factor)
        } else {
            factor + learningRate * (actualFactor - factor)
        }

        factor = factor.coerceIn(0.3f, 3.0f)
    }
}
