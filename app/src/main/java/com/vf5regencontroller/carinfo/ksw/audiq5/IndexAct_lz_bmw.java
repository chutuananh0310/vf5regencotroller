package com.vf5regencontroller.carinfo.ksw.audiq5;

import android.os.Bundle;
import android.view.KeyEvent;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.FuncMain;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class IndexAct_lz_bmw extends BaseActivity {
    public static IndexAct_lz_bmw mInstance;
    public static boolean mIsFront = false;

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_448_lz_bmw);
        mInstance = this;
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        mIsFront = true;
        FuncMain.setChannel(13);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        mIsFront = false;
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            FuncMain.setChannel(0);
            finish();
            return true;
        }
        return true;
    }
}
