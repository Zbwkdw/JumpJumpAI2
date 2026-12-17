package com.jumpjump.ai

class JumpController {

    private val calculator = DistanceCalculator()
    private val learningEngine = LearningEngine()

    fun jump(
        player: Point2D,
        target: Point2D,
        screenX: Float,
        screenY: Float
    ): Boolean {

        val distance = calculator.calculate(
            player.x,
            player.y,
            target.x,
            target.y
        )

        if (distance <= 0f) return false

        val pressTime = calculator.calculatePressTime(
            distance,
            learningEngine.getFactor()
        )

        val service = AutoClickService.instance ?: return false

        service.pressScreen(
            screenX,
            screenY,
            pressTime
        )

        return true
    }

    fun updateLearning(
        distance: Float,
        pressTime: Long,
        landedTooFar: Boolean
    ) {
        learningEngine.update(
            distance,
            pressTime,
            landedTooFar
        )
    }
}
