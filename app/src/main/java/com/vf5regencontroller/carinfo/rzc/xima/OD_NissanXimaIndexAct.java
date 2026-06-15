package com.vf5regencontroller.carinfo.rzc.xima;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.rzc.sanlin.LZGmAllCarSet;
import com.vf5regencontroller.carinfo.rzc.sanlin.LZGmAllOnstar;
import com.vf5regencontroller.module.canbus.DataCanbus;
import com.vf5regencontroller.module.canbus.FinalCanbus;

/* JADX INFO: loaded from: classes.dex */
public class OD_NissanXimaIndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_od_nissan_indexact);
        switch (DataCanbus.DATA[1000]) {
            case FinalCanbus.CAR_453_LZ_GM_Camaro_17 /* 2163141 */:
            case FinalCanbus.CAR_453_LZ_GM_GMC_TERRAIN_17 /* 2228677 */:
            case FinalCanbus.CAR_453_LZ_GM_Equinox_17 /* 2294213 */:
            case FinalCanbus.CAR_454_LZ_GM_Camaro_17_Auto /* 6947270 */:
            case FinalCanbus.CAR_454_LZ_GM_Equinox_17_Auto /* 7012806 */:
                ((TextView) findViewById(R.id.tv_text1)).setText(R.string.klc_anjixing_str);
                ((TextView) findViewById(R.id.tv_text2)).setText(R.string.wc_jianianhua_settings_title);
                break;
            default:
                ((TextView) findViewById(R.id.tv_text1)).setText(R.string.app_name);
                ((TextView) findViewById(R.id.tv_text2)).setText(R.string.str_guandao_amp);
                break;
        }
        findViewById(R.id.jeep_car_info).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.xima.OD_NissanXimaIndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    switch (DataCanbus.DATA[1000]) {
                        case FinalCanbus.CAR_453_LZ_GM_Camaro_17 /* 2163141 */:
                        case FinalCanbus.CAR_453_LZ_GM_GMC_TERRAIN_17 /* 2228677 */:
                        case FinalCanbus.CAR_453_LZ_GM_Equinox_17 /* 2294213 */:
                        case FinalCanbus.CAR_454_LZ_GM_Camaro_17_Auto /* 6947270 */:
                        case FinalCanbus.CAR_454_LZ_GM_Equinox_17_Auto /* 7012806 */:
                            intent.setClass(OD_NissanXimaIndexAct.this, LZGmAllOnstar.class);
                            break;
                        default:
                            intent.setClass(OD_NissanXimaIndexAct.this, OD_NissanXimaCarinfoAct.class);
                            break;
                    }
                    OD_NissanXimaIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.jeep_car_settings).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.xima.OD_NissanXimaIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    switch (DataCanbus.DATA[1000]) {
                        case FinalCanbus.CAR_453_LZ_GM_Camaro_17 /* 2163141 */:
                        case FinalCanbus.CAR_453_LZ_GM_GMC_TERRAIN_17 /* 2228677 */:
                        case FinalCanbus.CAR_453_LZ_GM_Equinox_17 /* 2294213 */:
                        case FinalCanbus.CAR_454_LZ_GM_Camaro_17_Auto /* 6947270 */:
                        case FinalCanbus.CAR_454_LZ_GM_Equinox_17_Auto /* 7012806 */:
                            intent.setClass(OD_NissanXimaIndexAct.this, LZGmAllCarSet.class);
                            break;
                        default:
                            intent.setClass(OD_NissanXimaIndexAct.this, Rzc_80_DspinfoActi.class);
                            break;
                    }
                    OD_NissanXimaIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
