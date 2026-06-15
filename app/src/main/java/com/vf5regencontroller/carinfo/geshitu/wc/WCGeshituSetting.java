package com.vf5regencontroller.carinfo.geshitu.wc;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class WCGeshituSetting extends BaseActivity {
    int index;
    int[] times = {0, 2};
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.geshitu.wc.WCGeshituSetting.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 113:
                    WCGeshituSetting.this.mUpdaterTravelMode();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_geshitu_wc_setting);
        ((CheckedTextView) findViewById(R.id.wc_geshitu_right_steer_lamp)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.geshitu.wc.WCGeshituSetting.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                WCGeshituSetting.this.setRightTurnRightCameraSwitch(DataCanbus.DATA[113] == 1 ? 0 : 1);
            }
        });
        ((Button) findViewById(R.id.wc_geshitu_steer_lamp_timer_minus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.geshitu.wc.WCGeshituSetting.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (WCGeshituSetting.this.index > 0) {
                    WCGeshituSetting wCGeshituSetting = WCGeshituSetting.this;
                    wCGeshituSetting.index--;
                    ((TextView) WCGeshituSetting.this.findViewById(R.id.wc_geshitu_steer_lamp_timer)).setText(String.valueOf(WCGeshituSetting.this.times[WCGeshituSetting.this.index]) + "s");
                    WCGeshituSetting.this.saveTimes();
                }
            }
        });
        ((Button) findViewById(R.id.wc_geshitu_steer_lamp_timer_plus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.geshitu.wc.WCGeshituSetting.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                if (WCGeshituSetting.this.index < WCGeshituSetting.this.times.length - 1) {
                    WCGeshituSetting.this.index++;
                    ((TextView) WCGeshituSetting.this.findViewById(R.id.wc_geshitu_steer_lamp_timer)).setText(String.valueOf(WCGeshituSetting.this.times[WCGeshituSetting.this.index]) + "s");
                    WCGeshituSetting.this.saveTimes();
                }
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[113].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[113].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTravelMode() {
        int value = DataCanbus.DATA[113];
        if (DataCanbus.DATA[1000] == 108) {
            ((CheckedTextView) findViewById(R.id.wc_geshitu_right_steer_lamp)).setChecked(value == 1);
        }
    }

    void saveTimes() {
        SharedPreferences sp = getSharedPreferences("geshitu", 32768);
        if (sp != null) {
            sp.edit().putInt("steer_lamp_time", this.times[this.index]).commit();
        }
    }

    int getTimes() {
        SharedPreferences sp = getSharedPreferences("geshitu", 32768);
        if (sp != null) {
            return sp.getInt("steer_lamp_time", 0);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRightTurnRightCameraSwitch(int value) {
        DataCanbus.PROXY.cmd(0, new int[]{value}, null, null);
    }
}
