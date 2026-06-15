package com.vf5regencontroller.carinfo.rzc.mingjueruiteng;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_NewAdd_HP;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActRuiTengIndex extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_rzc_ruiteng_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((CheckedTextView) findViewById(R.id.rzc_ruiteng_carset)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.mingjueruiteng.ActRuiTengIndex.1
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                Intent intent;
                if (196881 == DataCanbus.DATA[1000]) {
                    intent = new Intent(ActRuiTengIndex.this, (Class<?>) Act17RuiTengCarSet.class);
                } else {
                    intent = new Intent(ActRuiTengIndex.this, (Class<?>) ActRuiTengCarSet.class);
                }
                ActRuiTengIndex.this.startActivity(intent);
            }
        });
        ((CheckedTextView) findViewById(R.id.rzc_ruiteng_air_set)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.mingjueruiteng.ActRuiTengIndex.2
            @Override // android.view.View.OnClickListener
            public void onClick(View arg0) {
                Intent intent = new Intent(ActRuiTengIndex.this, (Class<?>) Air_Activity_All_NewAdd_HP.class);
                ActRuiTengIndex.this.startActivity(intent);
            }
        });
    }
}
