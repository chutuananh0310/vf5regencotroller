package com.vf5regencontroller.carinfo.xbs.tule;

import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class XBSTuleHistoryActDZSJ extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xbs.tule.XBSTuleHistoryActDZSJ.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            int value = DataCanbus.DATA[updateCode];
            switch (updateCode) {
                case 96:
                    if (value >= 32768) {
                        ((TextView) XBSTuleHistoryActDZSJ.this.findViewById(R.id.xbs_tule_distamce_empty_tv)).setText(R.string.str_oil_signal_low);
                    } else {
                        ((TextView) XBSTuleHistoryActDZSJ.this.findViewById(R.id.xbs_tule_distamce_empty_tv)).setText(new StringBuilder(String.valueOf(value)).toString());
                    }
                    break;
                case 97:
                    if (value == 65535) {
                        ((TextView) XBSTuleHistoryActDZSJ.this.findViewById(R.id.xbs_tule_oil_tv)).setText("----");
                    } else {
                        ((TextView) XBSTuleHistoryActDZSJ.this.findViewById(R.id.xbs_tule_oil_tv)).setText(String.valueOf(value / 10) + "." + (value % 10));
                    }
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_xbs_tule_dzsj_history);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[96].addNotify(this.mNotifyCanbus, 1);
        DataCanbus.NOTIFY_EVENTS[97].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[96].removeNotify(this.mNotifyCanbus);
        DataCanbus.NOTIFY_EVENTS[97].removeNotify(this.mNotifyCanbus);
    }
}
