package com.vf5regencontroller.carinfo.dongjian.wc2.ds5;

import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class DS5CarLogAct extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.dongjian.wc2.ds5.DS5CarLogAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 94:
                    DS5CarLogAct.this.updaterSpeed();
                    break;
                case 95:
                    DS5CarLogAct.this.updaterOil();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_302_dongjian_wc2_ds5_car_log);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[94].addNotify(this.mNotifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[95].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[94].removeNotify(this.mNotifyCanbus);
        DataCanbus.NOTIFY_EVENTS[95].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updaterSpeed() {
        int xingshiSpeedValue = DataCanbus.DATA[94];
        ((TextView) findViewById(R.id.dongjian_wc2_ds5_xingshi_speed_tv)).setText(xingshiSpeedValue + "Km/h");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updaterOil() {
        int xunshiOilValue = DataCanbus.DATA[95];
        ((TextView) findViewById(R.id.dongjian_wc2_ds5_xunshi_oil_tv)).setText(String.valueOf(String.format("%.1f", Float.valueOf(xunshiOilValue / 10.0f))) + "L/100Km");
    }
}
