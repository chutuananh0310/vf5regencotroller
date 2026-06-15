package com.vf5regencontroller.carinfo.xbs.xbshaimam8;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class XbsHaiMaM8IndexActi extends BaseActivity {
    private IUiNotify notifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xbs.xbshaimam8.XbsHaiMaM8IndexActi.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 94:
                    XbsHaiMaM8IndexActi.this.mUpdaterValue1();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_haimam8);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((CheckedTextView) findViewById(R.id.tv_xbscomehome)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xbs.xbshaimam8.XbsHaiMaM8IndexActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                int value = DataCanbus.DATA[94];
                DataCanbus.PROXY.cmd(0, value == 1 ? 0 : 1);
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[94].addNotify(this.notifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[94].removeNotify(this.notifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mUpdaterValue1() {
        int value = DataCanbus.DATA[94];
        if (((CheckedTextView) findViewById(R.id.tv_xbscomehome)) != null) {
            ((CheckedTextView) findViewById(R.id.tv_xbscomehome)).setChecked(value != 0);
        }
    }
}
