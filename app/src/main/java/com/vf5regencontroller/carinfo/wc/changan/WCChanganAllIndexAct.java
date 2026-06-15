package com.vf5regencontroller.carinfo.wc.changan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class WCChanganAllIndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_rzc_changan_indexact);
        ((Button) findViewById(R.id.btn_plus1)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.wc.changan.WCChanganAllIndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    if (DataCanbus.DATA[1000] == 393344) {
                        intent.setClass(WCChanganAllIndexAct.this, ActivityChangAnOuShangX70A.class);
                    } else {
                        intent.setClass(WCChanganAllIndexAct.this, ActivityChangAn17CS75.class);
                    }
                    WCChanganAllIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.btn_plus2)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.wc.changan.WCChanganAllIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    if (DataCanbus.DATA[1000] == 393344) {
                        intent.setClass(WCChanganAllIndexAct.this, WCChanganOushangX70ATireAct.class);
                    } else {
                        intent.setClass(WCChanganAllIndexAct.this, WCChanganAllTireAct.class);
                    }
                    WCChanganAllIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
