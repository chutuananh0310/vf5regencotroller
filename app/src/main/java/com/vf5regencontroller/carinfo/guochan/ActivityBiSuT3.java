package com.vf5regencontroller.carinfo.guochan;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityBiSuT3 extends BaseActivity implements View.OnClickListener {
    IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.guochan.ActivityBiSuT3.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            int value = DataCanbus.DATA[updateCode];
            switch (updateCode) {
                case 131:
                    ActivityBiSuT3.this.updateRadarSound(value);
                    break;
            }
        }
    };
    int value;

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_265_bisu_t3);
        setListener();
    }

    private void setListener() {
        if (((CheckedTextView) findViewById(R.id.t3_radar_warning_sound)) != null) {
            ((CheckedTextView) findViewById(R.id.t3_radar_warning_sound)).setOnClickListener(this);
        }
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[131].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[131].removeNotify(this.mNotifyCanbus);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.t3_radar_warning_sound /* 2131428988 */:
                this.value = DataCanbus.DATA[131] & 255;
                sendCmd(this.value == 0 ? 1 : 0);
                break;
        }
    }

    private void sendCmd(int value) {
        DataCanbus.PROXY.cmd(2, value);
    }

    protected void updateRadarSound(int value) {
        if (((CheckedTextView) findViewById(R.id.t3_radar_warning_sound)) != null) {
            ((CheckedTextView) findViewById(R.id.t3_radar_warning_sound)).setChecked(value != 0);
        }
    }
}
