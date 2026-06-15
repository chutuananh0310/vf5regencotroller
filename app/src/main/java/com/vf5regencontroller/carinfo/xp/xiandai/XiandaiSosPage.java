package com.vf5regencontroller.carinfo.xp.xiandai;

import android.os.Bundle;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class XiandaiSosPage extends BaseActivity {
    public static XiandaiSosPage mInstance;
    public static boolean mIsFront = false;

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0355_xp_xiandai_sos);
        mInstance = this;
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        mIsFront = true;
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        mIsFront = false;
        DataCanbus.PROXY.cmd(238, new int[1], null, null);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
    }
}
