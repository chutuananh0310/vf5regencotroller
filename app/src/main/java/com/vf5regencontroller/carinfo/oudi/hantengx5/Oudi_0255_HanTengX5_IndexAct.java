package com.vf5regencontroller.carinfo.oudi.hantengx5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_NewAdd_HP;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class Oudi_0255_HanTengX5_IndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0255_oudi_hantengx5_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        this.mClick = new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.oudi.hantengx5.Oudi_0255_HanTengX5_IndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Class<?> cls = null;
                switch (v.getId()) {
                    case R.id.id_airset /* 2131427691 */:
                        if (DataCanbus.DATA[1000] == 12124612) {
                            cls = Oudi_0452_Hongqi_AirControlAct.class;
                        } else {
                            cls = Air_Activity_All_NewAdd_HP.class;
                        }
                        break;
                    case R.id.id_carsettings /* 2131427692 */:
                        if (DataCanbus.DATA[1000] == 459007) {
                            cls = Oudi_0255_XiaoYao_CarSettingAct.class;
                        } else if (DataCanbus.DATA[1000] == 12124612) {
                            cls = Oudi_0452_Hongqi_CarSettingAct.class;
                        } else {
                            cls = Oudi_0255_HanTengX5_CarSettingAct.class;
                        }
                        break;
                    case R.id.id_tire /* 2131427693 */:
                        if (DataCanbus.DATA[1000] == 12124612) {
                            cls = Oudi_0452_Hongqi_TireAct.class;
                        } else {
                            cls = Oudi_0255_HanTengX5_TireAct.class;
                        }
                        break;
                }
                if (cls != null) {
                    try {
                        Intent ii = new Intent();
                        ii.setClass(Oudi_0255_HanTengX5_IndexAct.this, cls);
                        Oudi_0255_HanTengX5_IndexAct.this.startActivity(ii);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        View v = findViewById(R.id.id_airset);
        setClick(v);
        View v2 = findViewById(R.id.id_carsettings);
        setClick(v2);
        View v3 = findViewById(R.id.id_tire);
        setClick(v3);
    }
}
