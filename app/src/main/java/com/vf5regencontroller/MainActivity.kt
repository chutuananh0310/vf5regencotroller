package com.vf5regencontroller

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vf5regencontroller.canbus.Vf5RegenService


class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var tvConsoleLogs: TextView
    private lateinit var svLogContainer: ScrollView
    private lateinit var btnStart: Button
    private lateinit var btnStop: Button

    // Khởi tạo bộ đếm thời gian thực để quét dữ liệu Canbus hiển thị lên màn hình
    private val mainHandler = Handler(Looper.getMainLooper())

    // Vòng lặp quét dữ liệu tĩnh từ Service đẩy lên UI
    private val updateUiRunnable = object : Runnable {
        override fun run() {
            if (Vf5RegenService.isRunning) {
                val brake = Vf5RegenService.liveBrakeState
                val regen = Vf5RegenService.liveRegenLevel

                tvStatus.text = "HỆ THỐNG ĐANG HOẠT ĐỘNG NGẦM\n" +
                        "🦶 Chân phanh: ${if(brake == 1) "ĐẠP (1)" else "NHẢ (0)"} | 🔋 Mức hồi: $regen"
                tvStatus.setTextColor(Color.GREEN)
            }

            // Đồng bộ bộ đệm chữ Log lên Terminal đen
            synchronized(Vf5RegenService.uiLogs) {
                val currentCombinedLogs = Vf5RegenService.uiLogs.joinToString("\n")
                if (tvConsoleLogs.text.toString() != currentCombinedLogs) {
                    tvConsoleLogs.text = currentCombinedLogs

                    // Lệnh ép giao diện tự động cuộn xuống dòng cuối cùng
                    svLogContainer.post {
                        svLogContainer.fullScroll(View.FOCUS_DOWN)
                    }
                }
            }

            mainHandler.postDelayed(this, 250) // Quét chu kỳ 250ms
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 🌟 ÉP HỆ THỐNG ẨN HOÀN TOÀN THANH TITLE BAR CỦA APP
        supportActionBar?.hide()
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        tvConsoleLogs = findViewById(R.id.tvConsoleLogs)
        svLogContainer = findViewById(R.id.svLogContainer)
        btnStart = findViewById(R.id.btnStart)
        btnStop = findViewById(R.id.btnStop)

        btnStart.setOnClickListener {
            Vf5RegenService.logToUI("User bấm nút [KÍCH HOẠT] trên màn hình.")
            val intent = Intent(this, Vf5RegenService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent)
            } else {
                startService(intent)
            }
            toggleButtons(true)
        }

        btnStop.setOnClickListener {
            val intent = Intent(this, Vf5RegenService::class.java)
            stopService(intent)
            toggleButtons(false)
        }
    }

    // 2. Hàm xử lý logic ẩn/hiện nút theo trạng thái thực tế
//    private fun updateUI(running: Boolean) {
//        if (Vf5RegenService.isRunning) {
//            // Nếu đang chạy: Ẩn nút Bật, Hiện nút Tắt
//            tvStatus.text = "Trạng thái: ĐANG CHẠY NGẦM"
//            tvStatus.setTextColor(Color.GREEN)
//
//            btnStart.visibility = View.GONE  // Ẩn hoàn toàn nút Bật
//            btnStop.visibility = View.VISIBLE // Hiện nút Tắt
//        } else {
//            // Nếu đã dừng: Hiện nút Bật, Ẩn nút Tắt
//            tvStatus.text = "Trạng thái: ĐÃ DỪNG"
//            tvStatus.setTextColor(Color.RED)
//
//            btnStart.visibility = View.VISIBLE // Hiện nút Bật
//            btnStop.visibility = View.GONE    // Ẩn hoàn toàn nút Tắt
//        }
//    }

    // 4. Hàm ẩn/hiện nút nhận tham số trực tiếp để không bị lệch pha thời gian
    private fun toggleButtons(isActive: Boolean) {
        if (isActive) {
            btnStart.visibility = View.GONE
            btnStop.visibility = View.VISIBLE
        } else {
            tvStatus.text = "Trạng thái: ĐÃ DỪNG HOẠT ĐỘNG"
            tvStatus.setTextColor(Color.RED)
            btnStart.visibility = View.VISIBLE
            btnStop.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        toggleButtons(Vf5RegenService.isRunning)
        mainHandler.post(updateUiRunnable) // Kích hoạt luồng quét UI

        // 🌟 ĐOẠN ĐỌC LỖI TỰ ĐỘNG KHÔNG CẦN CẮM MÁY TÍNH:
        val prefs = getSharedPreferences("VF5_CRASH_PREFS", MODE_PRIVATE)
        val lỗiTrựcTiếp = prefs.getString("HỒ SƠ BỆNH ÁN CRASH", null)
        if (lỗiTrựcTiếp != null) {
            // In trực tiếp dòng lỗi đỏ/trắng lên bảng đen Console cho bạn đọc
            Vf5RegenService.logToUI("⚠️ PHÁT HIỆN LỖI SẬP APP TRƯỚC ĐÓ:\n$lỗiTrựcTiếp")

            // Đọc xong thì xóa đi để lần sau không hiện lại nếu đã sửa xong
            prefs.edit().remove("HỒ SƠ BỆNH ÁN CRASH").apply()
        }
    }

    override fun onPause() {
        super.onPause()
        mainHandler.removeCallbacks(updateUiRunnable) // Ngắt luồng quét khi thoát app để giảm tải cho CPU của xe
    }
}