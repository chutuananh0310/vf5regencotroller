package com.vf5regencontroller.carinfo.lz.infinit.fx35;

import android.os.Bundle;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.FuncMain;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class LuzInfinitF35CarCD extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0439_luz_infinit_carcd);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FuncMain.setChannel(13);
        addNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }
}
