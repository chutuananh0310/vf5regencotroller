package com.vf5regencontroller.carinfo.xfy.psa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class ActivityPSA3008Index extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_huiteng_indexact);
        findViewById(R.id.layout_view1).setVisibility(8);
        findViewById(R.id.jeep_car_info).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xfy.psa.ActivityPSA3008Index.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(ActivityPSA3008Index.this, PSA3008OilMileIndexActi.class);
                    ActivityPSA3008Index.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_settings).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xfy.psa.ActivityPSA3008Index.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(ActivityPSA3008Index.this, PSA3008SettingAct.class);
                    ActivityPSA3008Index.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
