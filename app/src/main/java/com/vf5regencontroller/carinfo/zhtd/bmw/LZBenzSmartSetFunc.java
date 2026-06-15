package com.vf5regencontroller.carinfo.zhtd.bmw;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class LZBenzSmartSetFunc extends BaseActivity implements View.OnClickListener {
    private IUiNotify notifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.zhtd.bmw.LZBenzSmartSetFunc.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            int value = DataCanbus.DATA[updateCode];
            switch (updateCode) {
                case 94:
                    ((CheckedTextView) LZBenzSmartSetFunc.this.findViewById(R.id.ctv_checkedtext1)).setChecked(value == 1);
                    break;
                case 95:
                    ((CheckedTextView) LZBenzSmartSetFunc.this.findViewById(R.id.ctv_checkedtext2)).setChecked(value == 1);
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0452_lz_benz_smart_setfunc);
        init();
        setSelfClick((CheckedTextView) findViewById(R.id.ctv_checkedtext1), this);
        setSelfClick((CheckedTextView) findViewById(R.id.ctv_checkedtext2), this);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int value;
        int value2;
        switch (v.getId()) {
            case R.id.ctv_checkedtext1 /* 2131427530 */:
                int value3 = DataCanbus.DATA[94];
                if (value3 == 0) {
                    value2 = 1;
                } else {
                    value2 = 0;
                }
                setCarInfo(0, value2);
                break;
            case R.id.ctv_checkedtext2 /* 2131427546 */:
                int value4 = DataCanbus.DATA[95];
                if (value4 == 0) {
                    value = 1;
                } else {
                    value = 0;
                }
                setCarInfo(1, value);
                break;
        }
    }

    public void setCarInfo(int value0, int value1) {
        DataCanbus.PROXY.cmd(0, new int[]{value0, value1}, null, null);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[94].addNotify(this.notifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[95].addNotify(this.notifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[94].removeNotify(this.notifyCanbus);
        DataCanbus.NOTIFY_EVENTS[95].removeNotify(this.notifyCanbus);
    }
}
