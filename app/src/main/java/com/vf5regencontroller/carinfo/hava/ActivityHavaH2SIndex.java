package com.vf5regencontroller.carinfo.hava;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_Toyota_prado_HP;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityHavaH2SIndex extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_index_siyu);
        findViewById(R.id.layout_view1).setVisibility(8);
        findViewById(R.id.layout_view3).setVisibility(8);
        ((Button) findViewById(R.id.btn_plus3)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.hava.ActivityHavaH2SIndex.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (DataCanbus.DATA[1000] == 196740) {
                    ActivityHavaH2SIndex.this.startActivity(new Intent(ActivityHavaH2SIndex.this, (Class<?>) Air_Activity_All_Toyota_prado_HP.class));
                } else {
                    ActivityHavaH2SIndex.this.startActivity(new Intent(ActivityHavaH2SIndex.this, (Class<?>) Air_Activity_All_Toyota_prado_HP.class));
                }
            }
        });
        ((Button) findViewById(R.id.btn_plus2)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.hava.ActivityHavaH2SIndex.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (DataCanbus.DATA[1000] == 196740) {
                    ActivityHavaH2SIndex.this.startActivity(new Intent(ActivityHavaH2SIndex.this, (Class<?>) ActivityHavaH2SCarInfo.class));
                } else {
                    ActivityHavaH2SIndex.this.startActivity(new Intent(ActivityHavaH2SIndex.this, (Class<?>) ActivityHavaRZCH2SCarInfo.class));
                }
            }
        });
    }
}
