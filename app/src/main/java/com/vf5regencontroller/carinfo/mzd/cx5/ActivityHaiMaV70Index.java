package com.vf5regencontroller.carinfo.mzd.cx5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.carinfo.air.Air_Activity_All_NewAdd_HP;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class ActivityHaiMaV70Index extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_237_index);
        ((CheckedTextView) findViewById(R.id.ctv_checkedtext1)).setOnTouchListener(new View.OnTouchListener() { // from class: com.vf5regencontroller.carinfo.mzd.cx5.ActivityHaiMaV70Index.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                        DataCanbus.PROXY.cmd(0, 176, 1);
                        return true;
                    case 1:
                        DataCanbus.PROXY.cmd(0, 176, 0);
                        return true;
                    default:
                        return true;
                }
            }
        });
        ((CheckedTextView) findViewById(R.id.ctv_checkedtext2)).setOnClickListener(new View.OnClickListener() { // from class: com.vf5regencontroller.carinfo.mzd.cx5.ActivityHaiMaV70Index.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                Intent intent = new Intent(ActivityHaiMaV70Index.this, (Class<?>) Air_Activity_All_NewAdd_HP.class);
                ActivityHaiMaV70Index.this.startActivity(intent);
            }
        });
    }
}
