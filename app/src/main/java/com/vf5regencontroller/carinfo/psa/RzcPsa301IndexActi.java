package com.vf5regencontroller.carinfo.psa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.biaozhi408.BZ408OilMileIndexActi;
import com.vf5regencontroller.carinfo.rzc.biaozhi408.RZC_BZ408AlarmRecordActi;

/* JADX INFO: loaded from: classes.dex */
public class RzcPsa301IndexActi extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_rzc_psa301_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((Button) findViewById(R.id.rzc_psa301_btn_trip)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.psa.RzcPsa301IndexActi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(RzcPsa301IndexActi.this, BZ408OilMileIndexActi.class);
                    RzcPsa301IndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.rzc_psa301_btn_setting)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.psa.RzcPsa301IndexActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
            }
        });
        ((Button) findViewById(R.id.rzc_psa301_btn_info)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.psa.RzcPsa301IndexActi.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(RzcPsa301IndexActi.this, RZC_BZ408AlarmRecordActi.class);
                    RzcPsa301IndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
