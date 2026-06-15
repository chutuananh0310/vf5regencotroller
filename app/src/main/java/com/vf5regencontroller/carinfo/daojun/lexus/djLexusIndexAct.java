package com.vf5regencontroller.carinfo.daojun.lexus;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_NewAdd_HP;

/* JADX INFO: loaded from: classes.dex */
public class djLexusIndexAct extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_djlexus_indexact);
        findViewById(R.id.lexus_car_radio).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.lexus.djLexusIndexAct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(djLexusIndexAct.this, djLexusRadio.class);
                    djLexusIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.lexus_car_air).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.lexus.djLexusIndexAct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(djLexusIndexAct.this, Air_Activity_All_NewAdd_HP.class);
                    djLexusIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.lexus_car_cd).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.daojun.lexus.djLexusIndexAct.3
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(djLexusIndexAct.this, djLexusCd.class);
                    djLexusIndexAct.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
