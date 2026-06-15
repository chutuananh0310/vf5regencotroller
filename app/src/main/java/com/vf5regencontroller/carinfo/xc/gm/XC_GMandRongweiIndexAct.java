package com.vf5regencontroller.carinfo.xc.gm;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.rzc.klc.RzcKlcOnStarAct;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class XC_GMandRongweiIndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0452_xc_gm_rongwei_indexact);
        if (DataCanbus.DATA[1000] == 7471556) {
            findViewById(R.id.layout_view1).setVisibility(8);
        } else {
            findViewById(R.id.layout_view1).setVisibility(0);
        }
        findViewById(R.id.jeep_car_info).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xc.gm.XC_GMandRongweiIndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(XC_GMandRongweiIndexAct.this, XC_GMadRongweiCarInfo.class);
                    XC_GMandRongweiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_settings).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xc.gm.XC_GMandRongweiIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(XC_GMandRongweiIndexAct.this, XC_GMandRongweiCarSet.class);
                    XC_GMandRongweiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_cd).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.xc.gm.XC_GMandRongweiIndexAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(XC_GMandRongweiIndexAct.this, RzcKlcOnStarAct.class);
                    XC_GMandRongweiIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
