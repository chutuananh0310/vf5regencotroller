package com.vf5regencontroller.carinfo.daojun.b70;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.FuncMain;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class DaojunB70CarSettingAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0439_daojun14b70_time_setting);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        findViewById(R.id.btn_minus1).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(1, new int[]{1}, null, null);
            }
        });
        findViewById(R.id.btn_plus1).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(1, new int[]{2}, null, null);
            }
        });
        findViewById(R.id.btn_minus2).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(2, new int[]{1}, null, null);
            }
        });
        findViewById(R.id.btn_plus2).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(2, new int[]{2}, null, null);
            }
        });
        findViewById(R.id.btn_minus3).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(3, new int[]{1}, null, null);
            }
        });
        findViewById(R.id.btn_plus3).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(3, new int[]{2}, null, null);
            }
        });
        findViewById(R.id.btn_minus4).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(0, new int[]{3, 1}, null, null);
                DataCanbus.PROXY.cmd(0, new int[]{3, 0}, null, null);
            }
        });
        findViewById(R.id.btn_plus4).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.b70.DaojunB70CarSettingAct.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DataCanbus.PROXY.cmd(0, new int[]{2, 1}, null, null);
                DataCanbus.PROXY.cmd(0, new int[]{2, 0}, null, null);
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FuncMain.setChannel(13);
        DataCanbus.PROXY.cmd(4, new int[]{1}, null, null);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            FuncMain.setChannel(0);
            DataCanbus.PROXY.cmd(4, new int[1], null, null);
            finish();
        }
        return true;
    }
}
