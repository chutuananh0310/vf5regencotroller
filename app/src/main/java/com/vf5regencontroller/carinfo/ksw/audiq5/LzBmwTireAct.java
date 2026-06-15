package com.vf5regencontroller.carinfo.ksw.audiq5;

import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class LzBmwTireAct extends BaseActivity {
    private IUiNotify notifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.ksw.audiq5.LzBmwTireAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 21:
                    LzBmwTireAct.this.mUpdaterTireFL();
                    break;
                case 22:
                    LzBmwTireAct.this.mUpdaterTireFR();
                    break;
                case 23:
                    LzBmwTireAct.this.mUpdaterTireRL();
                    break;
                case 24:
                    LzBmwTireAct.this.mUpdaterTireRR();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_oudi_zt_t600_tire);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[21].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[22].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[23].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[24].addNotify(this.notifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[21].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[22].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[23].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[24].removeNotify(this.notifyCanbus);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireFL() {
        int value = DataCanbus.DATA[21];
        if (value == 0) {
            ((TextView) findViewById(R.id.oudi_changan_tire1)).setText(R.string.tireflnormal);
        } else {
            ((TextView) findViewById(R.id.oudi_changan_tire1)).setText(R.string.tireflalarm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireFR() {
        int value = DataCanbus.DATA[22];
        if (value == 0) {
            ((TextView) findViewById(R.id.oudi_changan_tire2)).setText(R.string.tireflnormal);
        } else {
            ((TextView) findViewById(R.id.oudi_changan_tire2)).setText(R.string.tireflalarm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireRL() {
        int value = DataCanbus.DATA[23];
        if (value == 0) {
            ((TextView) findViewById(R.id.oudi_changan_tire3)).setText(R.string.tireflnormal);
        } else {
            ((TextView) findViewById(R.id.oudi_changan_tire3)).setText(R.string.tireflalarm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterTireRR() {
        int value = DataCanbus.DATA[24];
        if (value == 0) {
            ((TextView) findViewById(R.id.oudi_changan_tire4)).setText(R.string.tireflnormal);
        } else {
            ((TextView) findViewById(R.id.oudi_changan_tire4)).setText(R.string.tireflalarm);
        }
    }
}
