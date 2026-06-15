package com.vf5regencontroller.carinfo.wc.changan;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChangAnCS75 extends Activity {
    private IUiNotify canbusNotify = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.wc.changan.ActivityChangAnCS75.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 95:
                    ((TextView) ActivityChangAnCS75.this.findViewById(R.id.cs75_tv_current_speed)).setText(String.valueOf(DataCanbus.DATA[updateCode]) + " km/h");
                    break;
                case 96:
                    ((TextView) ActivityChangAnCS75.this.findViewById(R.id.cs75_tv_engine_speed)).setText(String.valueOf(DataCanbus.DATA[updateCode]) + " r/min");
                    break;
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_128_wc_changancs75);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        addNotify();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    private void addNotify() {
        DataCanbus.NOTIFY_EVENTS[95].addNotify(this.canbusNotify, 1);
        DataCanbus.NOTIFY_EVENTS[96].addNotify(this.canbusNotify, 1);
    }

    private void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[95].removeNotify(this.canbusNotify);
        DataCanbus.NOTIFY_EVENTS[96].removeNotify(this.canbusNotify);
    }
}
