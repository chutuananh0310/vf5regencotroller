package com.vf5regencontroller.carinfo.klc;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckedTextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class KlcPannelselectAct extends BaseActivity implements View.OnClickListener {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.klc.KlcPannelselectAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            switch (updateCode) {
                case 65:
                    KlcPannelselectAct.this.updateSpeedBeiGuangSet();
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_klc_pannel_select);
        setUI();
    }

    private void setUI() {
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setOnClickListener(this);
        ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.klc_btn_pannel_select1_check /* 2131431966 */:
                KlcFunc.C_CAR_PANNEL_SELECT(1);
                break;
            case R.id.klc_btn_pannel_select2_check /* 2131431968 */:
                KlcFunc.C_CAR_PANNEL_SELECT(2);
                break;
            case R.id.klc_btn_pannel_select3_check /* 2131431970 */:
                KlcFunc.C_CAR_PANNEL_SELECT(5);
                break;
            case R.id.klc_btn_pannel_select4_check /* 2131431972 */:
                KlcFunc.C_CAR_PANNEL_SELECT(6);
                break;
            case R.id.klc_btn_pannel_select5_check /* 2131431974 */:
                KlcFunc.C_CAR_PANNEL_SELECT(7);
                break;
            case R.id.klc_btn_pannel_select6_check /* 2131431976 */:
                KlcFunc.C_CAR_PANNEL_SELECT(8);
                break;
            case R.id.klc_btn_pannel_select7_check /* 2131431978 */:
                KlcFunc.C_CAR_PANNEL_SELECT(0);
                break;
        }
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        addNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[65].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[65].removeNotify(this.mNotifyCanbus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSpeedBeiGuangSet() {
        int val = DataCanbus.DATA[65];
        int switchOn = val & 255;
        if (switchOn == 1) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 2) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 5) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 6) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 7) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 8) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(false);
            return;
        }
        if (switchOn == 0) {
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select7_check)).setChecked(true);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select1_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select2_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select3_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select4_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select5_check)).setChecked(false);
            ((CheckedTextView) findViewById(R.id.klc_btn_pannel_select6_check)).setChecked(false);
        }
    }
}
