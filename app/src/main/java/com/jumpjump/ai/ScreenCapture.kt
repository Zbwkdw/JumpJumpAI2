package com.jumpjump.ai

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager

class ScreenCapture(private val activity: Activity) {

    companion object {
        const val REQUEST_CODE = 1001
    }

    private val manager =
        activity.getSystemService(
            Context.MEDIA_PROJECTION_SERVICE
        ) as MediaProjectionManager

    fun requestPermission() {
        activity.startActivityForResult(
            manager.createScreenCaptureIntent(),
            REQUEST_CODE
        )
    }

    fun getResultIntent(
        resultCode: Int,
        data: Intent?
    ): Intent? {
        return if (resultCode == Activity.RESULT_OK) data else null
    }
}
