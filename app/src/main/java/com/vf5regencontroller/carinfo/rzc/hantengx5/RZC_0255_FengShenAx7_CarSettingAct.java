package com.vf5regencontroller.carinfo.rzc.hantengx5;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class RZC_0255_FengShenAx7_CarSettingAct extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.rzc.hantengx5.RZC_0255_FengShenAx7_CarSettingAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 99:
                    RZC_0255_FengShenAx7_CarSettingAct.this.updateTurnRightSwitch();
                    break;
                case 100:
                    RZC_0255_FengShenAx7_CarSettingAct.this.updateBlindMonitorSwitch();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0255_rzc_fengshenax7_carsetting);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        setSelfClick((CheckedTextView) findViewById(R.id.ctv_checkedtext1), new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.hantengx5.RZC_0255_FengShenAx7_CarSettingAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int switchOn;
                int switchOn2 = DataCanbus.DATA[101];
                int value = DataCanbus.DATA[99];
                if (value == 1) {
                    switchOn = switchOn2 & 1;
                } else {
                    switchOn = switchOn2 | 2;
                }
                DataCanbus.PROXY.cmd(4, new int[]{switchOn}, null, null);
            }
        });
        setSelfClick((CheckedTextView) findViewById(R.id.ctv_checkedtext2), new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.hantengx5.RZC_0255_FengShenAx7_CarSettingAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int switchOn;
                int switchOn2 = DataCanbus.DATA[101] & 255;
                int value = DataCanbus.DATA[100];
                if (value == 1) {
                    switchOn = switchOn2 & 2;
                } else {
                    switchOn = switchOn2 | 1;
                }
                DataCanbus.PROXY.cmd(4, new int[]{switchOn}, null, null);
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[99].addNotify(this.mNotifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[100].addNotify(this.mNotifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[101].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[99].removeNotify(this.mNotifyCanbus);
        DataCanbus.NOTIFY_EVENTS[100].removeNotify(this.mNotifyCanbus);
        DataCanbus.NOTIFY_EVENTS[101].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTurnRightSwitch() {
        int ambientlight = DataCanbus.DATA[99];
        setCheck((CheckedTextView) findViewById(R.id.ctv_checkedtext1), ambientlight != 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBlindMonitorSwitch() {
        int seatcourtesy = DataCanbus.DATA[100];
        setCheck((CheckedTextView) findViewById(R.id.ctv_checkedtext2), seatcourtesy != 0);
    }
}
