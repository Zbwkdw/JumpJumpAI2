package com.jumpjump.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 40, 40, 40)
        }

        val title = TextView(this).apply {
            text = "JumpJump AI"
            textSize = 30f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "请先开启无障碍服务"
            textSize = 18f
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "识别并尝试跳跃"

            setOnClickListener {
                val service = AutoClickService.instance

                if (service == null) {
                    status.text = "请先开启 JumpJump AI 无障碍服务"
                    return@setOnClickListener
                }

                status.text = "正在识别屏幕..."

                service.captureScreen { bitmap ->
                    if (bitmap == null) {
                        status.text = "截图失败，请检查系统权限"
                        return@captureScreen
                    }

                    val result = ScreenAnalyzer().analyze(bitmap)

                    if (result == null) {
                        status.text = "未识别到棋子或目标平台"
                        bitmap.recycle()
                        return@captureScreen
                    }

                    val controller = JumpController()

                    val success = controller.jump(
                        result.player,
                        result.platform,
                        bitmap.width / 2f,
                        bitmap.height * 0.8f
                    )

                    status.text = if (success) {
                        "已发送跳跃指令，距离：${result.distance.toInt()}"
                    } else {
                        "跳跃指令发送失败"
                    }

                    bitmap.recycle()
                }
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
