package com.vf5regencontroller
import android.R
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.os.RemoteException
import android.util.Log
import androidx.core.app.NotificationCompat
import com.syu.ipc.IModuleCallback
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

class Vf5RegenServiceOld : Service() {

    private val TAG = "VF5_RegenService"

    // 1. Tạo biến toàn cục có thể truy cập từ MainActivity
    companion object {
        var isRunning: Boolean = false
        // Đẩy 2 biến này lên toàn cục để MainActivity lấy hiển thị lên màn hình xe
        var liveBrakeState: Int = -1
        var liveRegenLevel: Int = -1

        // Bộ đệm lưu log để đồng bộ lên màn hình UI
        val uiLogs = mutableListOf<String>()

        // Hàm tiện ích ghi log kèm thời gian thực
        fun logToUI(msg: String) {
            val time = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            val fullMsg = "[$time] $msg"
            Log.d("VF5_REGEN_LOG", fullMsg)

            synchronized(uiLogs) {
                if (uiLogs.size > 60) { // Giới hạn dòng tránh tràn RAM màn hình xe
                    uiLogs.removeAt(0)
                }
                uiLogs.add(fullMsg)
            }
        }
    }



    // Bộ giám sát trạng thái bắt tay với dịch vụ lõi com.syu.ms
    private val mToolkitObserver = object : ConnectionObserver {
        override fun onConnected(toolkit: IRemoteToolkit?) {
            logToUI("📶 KHỚP LỆNH: Kết nối THÀNH CÔNG tới com.syu.ms!")
            registerCanbusData()
        }

        override fun onDisconnected() {
            logToUI("📴 CẢNH BÁO: Mất kết nối khỏi com.syu.ms!")
        }
    }

//    # 2. Khởi tạo bộ lắng nghe y hệt đoạn code bạn tìm được (viết bằng cú pháp Kotlin Object)
//    private val mNotifyCanbus = object : IUiNotify {
//        override fun onNotify(updateCode: Int, ints: IntArray?, flts: FloatArray?, strs: Array<String>?) {
//
//            // Cập nhật liên tục dữ liệu từ xe vào biến toàn cục
//            liveBrakeState = DataCanbus.DATA[101] // 1: Đạp, 0: Nhả
//            liveRegenLevel = DataCanbus.DATA[110] // 0: Off, 1: Low, 2: High
//
//            Log.d(TAG, "Canbus update [$updateCode] -> Phanh: $liveBrakeState | Regen: $liveRegenLevel")
//
//
//
////            # Chúng ta chỉ lọc đúng sự kiện của ô nhớ 101 (Phanh chân)
//            if (updateCode == 101) {
//
//                // CHỈ ra lệnh gửi xuống xe khi có sự thay đổi thực sự từ CHÂN PHANH (Mã 101)
//
//                Log.d(TAG, "Canbus báo chân phanh thay đổi: $liveBrakeState | Regen hiện tại: $liveRegenLevel")
//
//                if (liveBrakeState == 1) {
//                    // [KỊCH BẢN ĐẠP PHANH]
//                    // Nếu xe đang ở mức THẤP (1) -> Lập tức kích hoạt lệnh lên mức CAO (2)
//                    if (liveRegenLevel == 1) {
//                        DataCanbus.PROXY.cmd(1, intArrayOf(34, 2), null, null)
//                        Log.i(TAG, "--> Hành động: Đang THẤP (1) -> Đã lệnh chuyển sang CAO (2)")
//                    }
//                } else {
//                    // [KỊCH BẢN NHẢ PHANH]
//                    // Nếu xe đang ở mức CAO (2) -> Lập tức trả về mức THẤP (1) để xe trôi mượt mà
//                    if (liveRegenLevel == 2) {
//                        DataCanbus.PROXY.cmd(1, intArrayOf(34, 1), null, null)
//                        Log.i(TAG, "--> Hành động: Đang CAO (2) -> Đã lệnh trả về THẤP (1)")
//                    }
//                }
//            }
//        }
//    }

    // Bộ lắng nghe dữ liệu Canbus từ xe đổ về
    private val mNotifyCanbus = object : IUiNotify {
        override fun onNotify(updateCode: Int, ints: IntArray?, flts: FloatArray?, strs: Array<String>?) {
            liveBrakeState = DataCanbus.DATA[101]
            liveRegenLevel = DataCanbus.DATA[110]

            logToUI("Dữ liệu xe -> Mã ô nhớ: $updateCode | Phanh: $liveBrakeState | Regen: $liveRegenLevel")

            // Thuật toán kiểm soát Phanh tái sinh tự động cho VF5
            if (updateCode == 101) {
                if (liveBrakeState == 1) { // Đang đạp chân phanh
                    DataCanbus.PROXY.cmd(1, intArrayOf(34, 2), null, null)
                    logToUI("🚀 LỆNH: Ép mức Phục hồi Năng lượng CAO (2)")
                } else { // Nhả chân phanh
                    DataCanbus.PROXY.cmd(1, intArrayOf(34, 1), null, null)
                    logToUI("🔄 LỆNH: Trả mức Phục hồi Năng lượng THẤP (1)")
                }
            }
        }
    }

    override fun onCreate() {
        try {
            super.onCreate()
            isRunning = true // 2. Bật cờ khi Service được sinh ra
            // 🔥 BẮT BUỘC: Gọi hàm này ngay lập tức để tránh lỗi sập sau 5 giây
            startMyForegroundService()
            Log.d(TAG, "Service đang khởi tạo...")
            logToUI("▶️ Khởi động Service ngầm thành công.")

            try {
                // Thay vì truyền trực tiếp 'this', ta tạo một Context giả lập Package Name
                val spoofedContext = object : android.content.ContextWrapper(this) {
                    override fun getPackageName(): String {
                        return "com.syu.canbus" // Ép thư viện gửi định danh này lên dịch vụ lõi com.syu.ms
                    }
                }
                // 🔥 BƯỚC CHÍ MẠNG: Khởi động đường ống bắt tay IPC với hệ thống ô tô
                Log.d(TAG, "Đang kết nối tới bộ công cụ dịch vụ xe (MsToolkit)...")
                logToUI("Đang kết nối tới bộ công cụ dịch vụ xe (MsToolkit)...")
                MsToolkitConnection.getInstance().addObserver(ConnectionCanbus.getInstance())
                MsToolkitConnection.getInstance().addObserver(ConnectionMain.getInstance()) // Dự phòng nếu cần lắng nghe hệ thống chính

                // Lồng bộ quan sát kiểm tra của app mình vào hệ thống tổng
                MsToolkitConnection.getInstance().addObserver(mToolkitObserver)

                // Truyền context của Service vào để kích hoạt kết nối bindService ngầm
                MsToolkitConnection.getInstance().connect(spoofedContext)
                logToUI("--> Khởi động lệnh kết nối MsToolkit thành công!")
                Log.i(TAG, "--> Khởi động lệnh kết nối MsToolkit thành công!")
            } catch (e: Exception) {
                logToUI("Lỗi khi kích hoạt kết nối IPC MsToolkit: ${e.message}")
                Log.e(TAG, "Lỗi khi kích hoạt kết nối IPC MsToolkit: ${e.message}")
            }

        } catch (t: Throwable) {
            // 🌟 NẾU SẬP, LẬP TỨC GHI ĐÈ BỆNH ÁN XUỐNG BỘ NHỚ XE
            isRunning = false
            val errorString = Log.getStackTraceString(t)
            val prefs = getSharedPreferences("VF5_CRASH_PREFS", MODE_PRIVATE)
            prefs.edit().putString("HỒ SƠ BỆNH ÁN CRASH", errorString).apply()

            stopSelf() // Tự tử an toàn để tránh treo cứng hệ thống xe
        }

    }

    private fun registerCanbusData() {
        logToUI("⏹️ registerCanbusData.")
        try {
            DataCanbus.NOTIFY_EVENTS[101].addNotify(mNotifyCanbus, 1)
            DataCanbus.NOTIFY_EVENTS[110].addNotify(mNotifyCanbus, 1)
            logToUI("✅ Đã thông cổng mở addNotify ô nhớ 101 & 110.")
        } catch (e: Exception) {
            logToUI("❌ Lỗi mở cổng addNotify: ${e.message}")
        }
    }


//    private fun startMyForegroundService() {
//        val channelId = "vf5_regen_channel"
//        val notificationId = 1102 // ID bất kỳ cho thông báo
//
//        // Tạo Channel cho Android 8.0 (API 26) trở lên
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            val channel = NotificationChannel(
//                channelId,
//                "VF5 Regen Service Channel",
//                NotificationManager.IMPORTANCE_LOW // Độ ưu tiên thấp để không làm phiền âm thanh trên xe
//            )
//            val manager = getSystemService(NotificationManager::class.java)
//            manager?.createNotificationChannel(channel)
//        }
//
//        // Tạo giao diện thông báo hiển thị trên thanh trạng thái của xe
//        val notification = NotificationCompat.Builder(this, channelId)
//            .setContentTitle("VF5 Regen Controller")
//            .setContentText("Hệ thống đang kiểm soát phanh tái sinh ngầm...")
//            .setSmallIcon(android.R.drawable.ic_dialog_info) // Icon mặc định của hệ thống
//            .setOngoing(true) // Không cho phép người dùng gạt tay để xóa thông báo này
//            .build()
//
//        // 🌟 Lệnh tối cao để báo cáo với Android: "Tôi đã có giao diện chạy ngầm!"
//        startForeground(notificationId, notification)
//    }



    private fun startMyForegroundService() {
        logToUI("⏹️ startMyForegroundService.")
        val channelId = "vf5_regen_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "VF5 Service", NotificationManager.IMPORTANCE_LOW)
            getSystemService(NotificationManager::class.java)?.createNotificationChannel(channel)
        }
        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("VF5 Regen Controller")
            .setContentText("Hệ thống đang chạy ngầm giám sát chân phanh...")
            .setSmallIcon(R.drawable.ic_dialog_info)
            .setOngoing(true)
            .build()

        // 🌟 SỬA LẠI ĐOẠN CHÍ MẠNG NÀY:
        // Chỉ khi thiết bị thực sự là Android 14 (API 34) trở lên mới ép dùng TYPE_SPECIAL_USE
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1102, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        } else {
            // Màn hình xe ô tô (Android 10, 11, 12) chạy lệnh gốc siêu ổn định này
            startForeground(1102, notification)
        }
    }


    override fun onDestroy() {
        isRunning = false
        logToUI("⏹️ Service điều khiển đã dừng hẳn.")
        super.onDestroy()
        try {
            DataCanbus.NOTIFY_EVENTS[101].removeNotify(mNotifyCanbus)
            DataCanbus.NOTIFY_EVENTS[110].removeNotify(mNotifyCanbus)
        } catch (e: Exception) {
            Log.e(TAG, "Lỗi giải phóng kết nối: ${e.message}")
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
