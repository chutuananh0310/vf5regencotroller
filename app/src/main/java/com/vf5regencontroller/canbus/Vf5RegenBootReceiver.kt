package com.vf5regencontroller.canbus

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log

class Vf5RegenBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Kiểm tra nếu đúng là tín hiệu hệ thống đã khởi động xong
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d("VF5_REGEN", "Hệ thống xe đã khởi động! Đang kích hoạt Service ngầm...")
            
            val serviceIntent = Intent(context, Vf5RegenService::class.java)
            
            // Chạy Foreground Service chuẩn Android đời cao
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(serviceIntent)
            } else {
                context.startService(serviceIntent)
            }
        }
    }
}
