package com.vf5regencontroller

import android.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import com.syu.ipc.IRemoteToolkit
import com.syu.module.ConnectionObserver
import com.syu.module.IUiNotify
import com.syu.module.MsToolkitConnection
import com.syu.module.canbus.ConnectionCanbus
import com.syu.module.canbus.DataCanbus
import com.syu.module.main.ConnectionMain
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class Vf5RegenService : Service() {
    
    private val TAG = "VF5_RegenService"

    companion object {
        var isRunning: Boolean = false
        var liveBrakeState: Int = -1
        var liveRegenLevel: Int = -1
        val uiLogs = mutableListOf<String>()

        fun logToUI(msg: String) {
            val time = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            val fullMsg = "[$time] $msg"
            Log.d("VF5_REGEN_LOG", fullMsg)

            synchronized(uiLogs) {
                if (uiLogs.size > 60) { 
                    uiLogs.removeAt(0)
                }
                uiLogs.add(fullMsg)
            }
        }
    }

    // --- BỘ LẮNG NGHE TOÀN DIỆN CANBUS (ĐỌC TRỰC TIẾP TỪ KHO DATA TĨNH) ---
    private val mNotifyCanbus = object : IUiNotify {
        override fun onNotify(updateCode: Int, ints: IntArray?, flts: FloatArray?, strs: Array<String>?) {
            
            // ĐỌC GIÁ TRỊ THỰC TẾ: Vì cú pháp hệ thống Syu không truyền mảng ints qua tham số
            val actualValue = DataCanbus.DATA[updateCode]
            
            // In trực tiếp lên màn hình UI mọi biến động đang diễn ra trên xe để dò tìm mã phanh
            logToUI("🔄 [Xe Biến Động] Ô nhớ: $updateCode ➡️ Giá trị thực: $actualValue")

            // Tạm thời giữ bộ lọc cũ để test nếu trùng khớp
            if (updateCode == 101) {
                liveBrakeState = actualValue
                if (liveBrakeState == 1) {
                    DataCanbus.PROXY.cmd(1, intArrayOf(34, 2), null, null)
                    logToUI("🚀 LỆNH TỰ ĐỘNG: Ép mức Phục hồi Năng lượng CAO (2)")
                } else {
                    DataCanbus.PROXY.cmd(1, intArrayOf(34, 1), null, null)
                    logToUI("🔄 LỆNH TỰ ĐỘNG: Trả mức Phục hồi Năng lượng THẤP (1)")
                }
            }
            
            if (updateCode == 110) {
                liveRegenLevel = actualValue
            }
        }
    }

    private val mToolkitObserver = object : ConnectionObserver {
        override fun onConnected(toolkit: IRemoteToolkit?) {
            logToUI("📶 KHỚP LỆNH: Kết nối THÀNH CÔNG tới com.syu.ms!")
            registerGlobalCanbusData()
        }

        override fun onDisconnected() {
            logToUI("📴 CẢNH BÁO: Mất kết nối khỏi com.syu.ms!")
        }
    }

    private fun registerGlobalCanbusData() {
        logToUI("⏹️ Đang cấu hình phủ bộ lắng nghe xe...")
        try {
            // Xe đã tự register từ 0 -> 119 qua file Callback gốc.
            // Chúng ta chỉ việc móc bộ lắng nghe mNotifyCanbus vào sự kiện phát ra của 120 ô nhớ này.
            for (i in 0..119) {
                DataCanbus.NOTIFY_EVENTS[i].addNotify(mNotifyCanbus, 1)
            }
            logToUI("✅ THÀNH CÔNG: Đã phủ bộ lắng nghe từ ô nhớ 0 đến 119.")
        } catch (e: Exception) {
            logToUI("❌ Lỗi treo cổng nghe: ${e.message}")
        }
    }

    override fun onCreate() {
        try {
            super.onCreate()
            isRunning = true 
            startMyForegroundService()
            Log.d(TAG, "Service đang khởi tạo...")

            try {
                val spoofedContext = object : android.content.ContextWrapper(this) {
                    override fun getPackageName(): String {
                        return "com.syu.canbus"
                    }
                }
                
                MsToolkitConnection.getInstance().addObserver(ConnectionCanbus.getInstance())
                MsToolkitConnection.getInstance().addObserver(ConnectionMain.getInstance()) 
                MsToolkitConnection.getInstance().addObserver(mToolkitObserver)
                MsToolkitConnection.getInstance().connect(spoofedContext)
                
                logToUI("--> Khởi động lệnh kết nối MsToolkit thành công!")
            } catch (e: Exception) {
                logToUI("Lỗi khi kích hoạt kết nối IPC MsToolkit: ${e.message}")
            }

        } catch (t: Throwable) {
            isRunning = false
            val errorString = Log.getStackTraceString(t)
            val prefs = getSharedPreferences("VF5_CRASH_PREFS", MODE_PRIVATE)
            prefs.edit().putString("HỒ SƠ BỆNH ÁN CRASH", errorString).apply()
            stopSelf() 
        }
    }

    private fun startMyForegroundService() {
        val channelId = "vf5_regen_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "VF5 Service", NotificationManager.IMPORTANCE_LOW)
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(channel)
        }
        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("VF5 Regen Controller")
            .setContentText("Hệ thống đang giám sát toàn diện Canbus...")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setOngoing(true)
            .build()

        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1102, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        } else {
            startForeground(1102, notification)
        }
    }

    override fun onDestroy() {
        isRunning = false
        logToUI("⏹️ Service điều khiển đã dừng hẳn.")
        super.onDestroy()
        try {
            for (i in 0..119) {
                DataCanbus.NOTIFY_EVENTS[i].removeNotify(mNotifyCanbus)
            }
            logToUI("🛑 Đã hủy lắng nghe an toàn toàn bộ ô nhớ.")
        } catch (e: Exception) {
            Log.e(TAG, "Lỗi giải phóng kết nối: ${e.message}")
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}