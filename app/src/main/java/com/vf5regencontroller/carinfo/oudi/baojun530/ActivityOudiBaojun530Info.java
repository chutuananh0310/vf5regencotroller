package com.vf5regencontroller.carinfo.oudi.baojun530;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityOudiBaojun530Info extends Activity {
    IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.oudi.baojun530.ActivityOudiBaojun530Info.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 95:
                    ActivityOudiBaojun530Info.this.updateRearVautoChoose(DataCanbus.DATA[updateCode]);
                    break;
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_baojun730_rearvauto);
        ((CheckedTextView) findViewById(R.id.ctv_baojun730_rearvauto_choose)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.oudi.baojun530.ActivityOudiBaojun530Info.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int value = DataCanbus.DATA[95];
                DataCanbus.PROXY.cmd(0, value == 1 ? 0 : 1);
            }
        });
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
        DataCanbus.NOTIFY_EVENTS[95].addNotify(this.mNotifyCanbus, 1);
    }

    private void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[95].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRearVautoChoose(int value) {
        if (((CheckedTextView) findViewById(R.id.ctv_baojun730_rearvauto_choose)) != null) {
            ((CheckedTextView) findViewById(R.id.ctv_baojun730_rearvauto_choose)).setChecked(value != 0);
        }
    }
}
