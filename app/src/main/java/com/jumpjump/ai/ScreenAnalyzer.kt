package com.jumpjump.ai

import android.graphics.Bitmap
import android.graphics.Color

class ScreenAnalyzer {

    fun analyze(bitmap: Bitmap): JumpTarget? {
        if (bitmap.width < 100 || bitmap.height < 100) {
            return null
        }

        val player = findPlayer(bitmap) ?: return null
        val platform = findPlatform(bitmap, player) ?: return null

        val detector = ImageDetector()
        val distance = detector.calculateDistance(player, platform)

        return JumpTarget(player, platform, distance)
    }

    private fun findPlayer(bitmap: Bitmap): Point2D? {
        val xStart = bitmap.width / 4
        val xEnd = bitmap.width * 3 / 4
        val yStart = bitmap.height / 4
        val yEnd = bitmap.height * 3 / 4

        for (y in yStart until yEnd step 3) {
            for (x in xStart until xEnd step 3) {
                val color = bitmap.getPixel(x, y)
                val red = Color.red(color)
                val green = Color.green(color)
                val blue = Color.blue(color)

                if (red > 100 && red < 220 &&
                    green < 100 && blue < 120) {
                    return Point2D(x.toFloat(), y.toFloat())
                }
            }
        }

        return null
    }

    private fun findPlatform(
        bitmap: Bitmap,
        player: Point2D
    ): Point2D? {
        val xStart = (player.x + 40).toInt().coerceAtMost(bitmap.width - 1)

        for (y in (bitmap.height / 4) until (bitmap.height * 3 / 4) step 4) {
            for (x in xStart until bitmap.width step 4) {
                val color = bitmap.getPixel(x, y)

                if (Color.red(color) > 170 &&
                    Color.green(color) > 170 &&
                    Color.blue(color) > 170) {
                    return Point2D(x.toFloat(), y.toFloat())
                }
            }
        }

        return null
    }
}
