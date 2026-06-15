package com.vf5regencontroller.carinfo.xp.SanlinSeries;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class SanlinXPIndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_354_xp_sanlin_indexact);
        ((Button) findViewById(R.id.xbs_418_car_settings)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xp.SanlinSeries.SanlinXPIndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(SanlinXPIndexAct.this, SanlinXPCarSet.class);
                    SanlinXPIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.xbs_418_car_oil_set)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xp.SanlinSeries.SanlinXPIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(SanlinXPIndexAct.this, SanlinXPEQCarSet.class);
                    SanlinXPIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
