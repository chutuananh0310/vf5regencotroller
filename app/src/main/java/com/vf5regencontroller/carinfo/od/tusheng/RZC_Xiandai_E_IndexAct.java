package com.vf5regencontroller.carinfo.od.tusheng;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.canbus.DataCanbus;
import com.vf5regencontroller.module.canbus.FinalCanbus;

/* JADX INFO: loaded from: classes.dex */
public class RZC_Xiandai_E_IndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_rzc_xiandai_e_indexact);
        ((Button) findViewById(R.id.rzc_jianghuai_car_settings)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.od.tusheng.RZC_Xiandai_E_IndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(RZC_Xiandai_E_IndexAct.this, OD_19Tusheng_CarSettingAct.class);
                    RZC_Xiandai_E_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((Button) findViewById(R.id.rzc_jianghuai_carinfo)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.od.tusheng.RZC_Xiandai_E_IndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    switch (DataCanbus.DATA[1000]) {
                        case FinalCanbus.CAR_RZC3_XianDai_Qiya_Sonata9_E /* 786879 */:
                        case FinalCanbus.CAR_RZC3_XianDai_Qiya_19K5_E /* 917951 */:
                        case FinalCanbus.CAR_RZC3_XianDai_Qiya_Sonata9M_E /* 983487 */:
                        case FinalCanbus.CAR_RZC3_XianDai_Qiya_Sonata9H_E /* 1049023 */:
                            intent.setClass(RZC_Xiandai_E_IndexAct.this, RZC_XiandaiE_CarSettingAct.class);
                            break;
                    }
                    RZC_Xiandai_E_IndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
