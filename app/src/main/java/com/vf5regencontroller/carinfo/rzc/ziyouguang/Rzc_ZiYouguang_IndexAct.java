package com.vf5regencontroller.carinfo.rzc.ziyouguang;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_NewAdd_HP;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class Rzc_ZiYouguang_IndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_jeep_indexact);
        if (TheApp.getConfiguration() == 1 || DataCanbus.DATA[1000] == 1048949) {
            findViewById(R.id.jeep_car_air).setVisibility(8);
        } else {
            findViewById(R.id.jeep_car_air).setVisibility(0);
        }
        ((Button) findViewById(R.id.jeep_car_settings)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.ziyouguang.Rzc_ZiYouguang_IndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    if (DataCanbus.DATA[1000] == 1048949) {
                        intent.setClass(Rzc_ZiYouguang_IndexAct.this, RZC_JeepCarEQSet.class);
                    } else {
                        intent.setClass(Rzc_ZiYouguang_IndexAct.this, Rzc_ZiYouguang_Settings.class);
                    }
                    Rzc_ZiYouguang_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.jeep_car_airset)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.ziyouguang.Rzc_ZiYouguang_IndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(Rzc_ZiYouguang_IndexAct.this, Air_Activity_All_NewAdd_HP.class);
                    Rzc_ZiYouguang_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        if (findViewById(R.id.jeep_car_cd_view) != null) {
            if (DataCanbus.DATA[1000] == 262517 || DataCanbus.DATA[1000] == 328053 || DataCanbus.DATA[1000] == 852341 || DataCanbus.DATA[1000] == 917877) {
                findViewById(R.id.jeep_car_cd_view).setVisibility(8);
            } else {
                findViewById(R.id.jeep_car_cd_view).setVisibility(0);
            }
        }
        ((Button) findViewById(R.id.jeep_car_cd)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.ziyouguang.Rzc_ZiYouguang_IndexAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(Rzc_ZiYouguang_IndexAct.this, Rzc_CdAct.class);
                    Rzc_ZiYouguang_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
