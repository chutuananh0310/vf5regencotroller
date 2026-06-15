package com.vf5regencontroller.carinfo.xfy.dx7;

import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class XfyDx7PressureTireAct extends BaseActivity {
    private IUiNotify notifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xfy.dx7.XfyDx7PressureTireAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 1:
                    XfyDx7PressureTireAct.this.mUpdaterTireFL();
                    break;
                case 2:
                    XfyDx7PressureTireAct.this.mUpdaterTireFR();
                    break;
                case 3:
                    XfyDx7PressureTireAct.this.mUpdaterTireRL();
                    break;
                case 4:
                    XfyDx7PressureTireAct.this.mUpdaterTireRR();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_xfy_dx7_tire);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[1].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[2].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[3].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[4].addNotify(this.notifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[1].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[2].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[3].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[4].removeNotify(this.notifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireFL() {
        int value = DataCanbus.DATA[1];
        float num = 16777215 & value;
        ((TextView) findViewById(R.id.xfydx7_tv_car_tire_0)).setText(String.format("%dKPa", Integer.valueOf((int) num)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireFR() {
        int value = DataCanbus.DATA[2];
        int num = value & 16777215;
        ((TextView) findViewById(R.id.xfydx7_tv_car_tire_1)).setText(String.format("%dKPa", Integer.valueOf(num)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireRL() {
        int value = DataCanbus.DATA[3];
        int num = value & 16777215;
        ((TextView) findViewById(R.id.xfydx7_tv_car_tire_2)).setText(String.format("%dKPa", Integer.valueOf(num)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireRR() {
        int value = DataCanbus.DATA[4];
        int num = value & 16777215;
        ((TextView) findViewById(R.id.xfydx7_tv_car_tire_3)).setText(String.format("%dKPa", Integer.valueOf(num)));
    }
}
