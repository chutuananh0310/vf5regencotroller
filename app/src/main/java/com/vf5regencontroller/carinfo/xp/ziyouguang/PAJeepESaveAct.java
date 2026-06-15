package com.vf5regencontroller.carinfo.xp.ziyouguang;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class PAJeepESaveAct extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xp.ziyouguang.PAJeepESaveAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            int i = R.drawable.ic_pa_jeep_on2;
            int value = DataCanbus.DATA[updateCode];
            switch (updateCode) {
                case 235:
                    Button button = (Button) PAJeepESaveAct.this.findViewById(R.id.btn_pa_jeep_onoff1);
                    if (value != 1) {
                        i = R.drawable.ic_pa_jeep_off2;
                    }
                    button.setBackgroundResource(i);
                    break;
                case 236:
                    Button button2 = (Button) PAJeepESaveAct.this.findViewById(R.id.btn_pa_jeep_onoff);
                    if (value != 1) {
                        i = R.drawable.ic_pa_jeep_off2;
                    }
                    button2.setBackgroundResource(i);
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0374_pa_jeep_e_save);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((Button) findViewById(R.id.btn_pa_jeep_onoff)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xp.ziyouguang.PAJeepESaveAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[236];
                if (value == 1) {
                    DataCanbus.PROXY.cmd(11, new int[]{1, 0}, null, null);
                } else {
                    DataCanbus.PROXY.cmd(11, new int[]{1, 1}, null, null);
                }
            }
        });
        ((Button) findViewById(R.id.btn_pa_jeep_onoff1)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xp.ziyouguang.PAJeepESaveAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[235];
                if (value == 1) {
                    DataCanbus.PROXY.cmd(11, new int[]{2, 0}, null, null);
                } else {
                    DataCanbus.PROXY.cmd(11, new int[]{2, 1}, null, null);
                }
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        DataCanbus.PROXY.cmd(4, new int[]{83}, null, null);
        addNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[235].addNotify(this.mNotifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[236].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[235].removeNotify(this.mNotifyCanbus);
        DataCanbus.NOTIFY_EVENTS[236].removeNotify(this.mNotifyCanbus);
    }
}
