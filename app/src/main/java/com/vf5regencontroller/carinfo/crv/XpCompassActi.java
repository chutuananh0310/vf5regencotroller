package com.vf5regencontroller.carinfo.crv;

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
public class XpCompassActi extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.crv.XpCompassActi.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 102:
                    XpCompassActi.this.compassArea();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_xp_crv_compass);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((CheckedTextView) findViewById(R.id.xp_crv_compass_calibration)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.crv.XpCompassActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                DataCanbus.PROXY.cmd(2);
            }
        });
        ((Button) findViewById(R.id.xp_crv_btn_compass_area_minus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.crv.XpCompassActi.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[102];
                if (value > 1) {
                    value--;
                }
                DataCanbus.PROXY.cmd(1, value);
            }
        });
        ((Button) findViewById(R.id.xp_crv_btn_compass_area_plus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.crv.XpCompassActi.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[102];
                if (value < 15) {
                    value++;
                }
                DataCanbus.PROXY.cmd(1, value);
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[102].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[102].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void compassArea() {
        int value = DataCanbus.DATA[102];
        ((TextView) findViewById(R.id.xp_crv_tv_compass_area_plus)).setText(new StringBuilder().append(value).toString());
    }
}
