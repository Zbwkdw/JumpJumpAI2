package com.jumpjump.ai

import android.app.Activity
import android.content.Intent
import android.provider.Settings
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

        val settingButton = Button(this).apply {
            text = "开启无障碍服务"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }

        val testButton = Button(this).apply {
            text = "测试自动按压"
            setOnClickListener {
                val service = AutoClickService.instance

                if (service == null) {
                    status.text = "无障碍服务尚未开启"
                } else {
                    service.pressScreen(540f, 1200f, 300L)
                    status.text = "已发送测试按压指令"
                }
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(settingButton)
        layout.addView(testButton)

        setContentView(layout)
    }
}
