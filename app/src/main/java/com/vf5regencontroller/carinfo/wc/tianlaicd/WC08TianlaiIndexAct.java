package com.vf5regencontroller.carinfo.wc.tianlaicd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class WC08TianlaiIndexAct extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.wc.tianlaicd.WC08TianlaiIndexAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_wc_08tianlai_indexact);
        findViewById(R.id.jeep_car_cd).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.wc.tianlaicd.WC08TianlaiIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    if (DataCanbus.DATA[116] == 15) {
                        intent.setClass(WC08TianlaiIndexAct.this, WC08TianlaiCarCDAct.class);
                    } else {
                        intent.setClass(WC08TianlaiIndexAct.this, WC08TianlaiCar6Cd.class);
                    }
                    WC08TianlaiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_radio).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.wc.tianlaicd.WC08TianlaiIndexAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(WC08TianlaiIndexAct.this, WC08TianlaiCarRadioAct.class);
                    WC08TianlaiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_settings).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.wc.tianlaicd.WC08TianlaiIndexAct.4
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(WC08TianlaiIndexAct.this, WC08TianlaiCarEqAct.class);
                    WC08TianlaiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        addNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[116].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[116].removeNotify(this.mNotifyCanbus);
    }
}
