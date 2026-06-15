package com.vf5regencontroller.carinfo.crv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.FuncMain;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.dasauto.DasAutoXpAct;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class KangshengXpCrvActi extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_047_xp_crv_index);
        findViewById(R.id.car_settings).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.crv.KangshengXpCrvActi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(KangshengXpCrvActi.this, DasAutoXpAct.class);
                    KangshengXpCrvActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.CarInfo).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.crv.KangshengXpCrvActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(KangshengXpCrvActi.this, XpCrvActi.class);
                    if (DataCanbus.DATA[95] == 0) {
                        FuncMain.tips(KangshengXpCrvActi.this.getString(R.string.vehicle_not_exist));
                    } else {
                        KangshengXpCrvActi.this.startActivity(intent);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
