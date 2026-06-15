package com.vf5regencontroller.carinfo.xfy.xc60;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class Xc60SettingsAct extends BaseActivity {
    private IUiNotify notifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xfy.xc60.Xc60SettingsAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 121:
                    Xc60SettingsAct.this.updateCarAudio(DataCanbus.DATA[updateCode]);
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_xfy_xc60_setfunc);
        ((Button) findViewById(R.id.xc60_btn_car_audio_minus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xfy.xc60.Xc60SettingsAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[121] - 1;
                if (value < 0) {
                    value = 1;
                }
                DataCanbus.PROXY.cmd(4, new int[]{value}, null, null);
            }
        });
        ((Button) findViewById(R.id.xc60_btn_car_audio_plus)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xfy.xc60.Xc60SettingsAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[121] + 1;
                if (value > 1) {
                    value = 0;
                }
                DataCanbus.PROXY.cmd(4, new int[]{value}, null, null);
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[121].addNotify(this.notifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[121].removeNotify(this.notifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCarAudio(int value) {
        switch (value) {
            case 0:
                ((TextView) findViewById(R.id.tv_xc60_car_audio)).setText(R.string.str_sbd_x80_media_state_15);
                break;
            case 1:
                ((TextView) findViewById(R.id.tv_xc60_car_audio)).setText(R.string.crv_source_usb);
                break;
        }
    }
}
