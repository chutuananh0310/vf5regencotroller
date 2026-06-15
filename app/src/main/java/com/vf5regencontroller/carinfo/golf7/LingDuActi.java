package com.vf5regencontroller.carinfo.golf7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class LingDuActi extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_wc_lingdu_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((Button) findViewById(R.id.lingdu_btn_trip)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.golf7.LingDuActi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    if (DataCanbus.DATA[1000] == 270) {
                        intent.setClass(LingDuActi.this, Golf7OilMileagePage1LowActi.class);
                    } else if (DataCanbus.DATA[1000] == 279) {
                        intent.setClass(LingDuActi.this, Golf7OilMileageIndexActi.class);
                    }
                    LingDuActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.lingdu_btn_setting)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.golf7.LingDuActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(LingDuActi.this, Golf7FunctionalEscSystemActi.class);
                    LingDuActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
