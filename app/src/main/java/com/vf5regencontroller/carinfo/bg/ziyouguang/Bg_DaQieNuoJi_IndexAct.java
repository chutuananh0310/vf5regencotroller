package com.vf5regencontroller.carinfo.bg.ziyouguang;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.canbus.TheApp;

/* JADX INFO: loaded from: classes.dex */
public class Bg_DaQieNuoJi_IndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_jeep_indexact);
        ((Button) findViewById(R.id.jeep_car_settings)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.bg.ziyouguang.Bg_DaQieNuoJi_IndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(Bg_DaQieNuoJi_IndexAct.this, Bg_DaQieNuoJi_Settings.class);
                    Bg_DaQieNuoJi_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.jeep_car_airset)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.bg.ziyouguang.Bg_DaQieNuoJi_IndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(Bg_DaQieNuoJi_IndexAct.this, Bg_ZiYouGuangAirControlAct.class);
                    Bg_DaQieNuoJi_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.jeep_car_cd)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.bg.ziyouguang.Bg_DaQieNuoJi_IndexAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(Bg_DaQieNuoJi_IndexAct.this, Bg_CdAct.class);
                    Bg_DaQieNuoJi_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (TheApp.isPortrait()) {
            setViewVisible(findViewById(R.id.jeep_car_air), false);
        }
    }
}
