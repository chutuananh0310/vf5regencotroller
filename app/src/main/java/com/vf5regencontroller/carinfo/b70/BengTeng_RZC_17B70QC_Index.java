package com.vf5regencontroller.carinfo.b70;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_Toyota_prado_HP;

/* JADX INFO: loaded from: classes.dex */
public class BengTeng_RZC_17B70QC_Index extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_14b70qc_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        findViewById(R.id.ctv_checkedtext1).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.b70.BengTeng_RZC_17B70QC_Index.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(BengTeng_RZC_17B70QC_Index.this, BenTeng14B70ClockSet.class);
                    BengTeng_RZC_17B70QC_Index.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.ctv_checkedtext2).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.b70.BengTeng_RZC_17B70QC_Index.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(BengTeng_RZC_17B70QC_Index.this, Air_Activity_All_Toyota_prado_HP.class);
                    BengTeng_RZC_17B70QC_Index.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
