package com.vf5regencontroller.carinfo.oudi.bisu;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityBiSuT3AndM3 extends Activity {
    IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.oudi.bisu.ActivityBiSuT3AndM3.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            if (updateCode != 94) {
                return;
            }
            ActivityBiSuT3AndM3.this.setRadarMuteState(DataCanbus.DATA[updateCode]);
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_216_oudi_bisut3);
        ((CheckedTextView) findViewById(R.id.ctv_oudi_bisu_t3)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.oudi.bisu.ActivityBiSuT3AndM3.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(0, DataCanbus.DATA[94] == 0 ? 1 : 0);
            }
        });
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        DataCanbus.NOTIFY_EVENTS[94].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        DataCanbus.NOTIFY_EVENTS[94].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRadarMuteState(int value) {
        if (((CheckedTextView) findViewById(R.id.ctv_oudi_bisu_t3)) != null) {
            ((CheckedTextView) findViewById(R.id.ctv_oudi_bisu_t3)).setChecked(value != 0);
        }
    }
}
