package com.vf5regencontroller.carinfo.rzc.biaozhi408;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class RZC_BZ408_Panel_IndexActi extends BaseActivity {
    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_217_index);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
        ((CheckedTextView) findViewById(R.id.rzc_keys)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.biaozhi408.RZC_BZ408_Panel_IndexActi.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(RZC_BZ408_Panel_IndexActi.this, RZC_BZ408_Panel_Keys.class);
                    RZC_BZ408_Panel_IndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        ((CheckedTextView) findViewById(R.id.rzc_oil)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.rzc.biaozhi408.RZC_BZ408_Panel_IndexActi.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                try {
                    Intent intent = new Intent();
                    intent.setClass(RZC_BZ408_Panel_IndexActi.this, RZC_BZ408_Panel_Oil_Index.class);
                    RZC_BZ408_Panel_IndexActi.this.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
