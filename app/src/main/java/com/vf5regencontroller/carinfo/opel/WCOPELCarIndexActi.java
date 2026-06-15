package com.vf5regencontroller.carinfo.opel;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class WCOPELCarIndexActi extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0443_wc_opel_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        findViewById(R.id.btn_plus1).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.opel.WCOPELCarIndexActi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(WCOPELCarIndexActi.this, WCOPELCarInfoActivity.class);
                    WCOPELCarIndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        findViewById(R.id.btn_plus2).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.opel.WCOPELCarIndexActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(WCOPELCarIndexActi.this, WCOPELCarListActivity.class);
                    WCOPELCarIndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
