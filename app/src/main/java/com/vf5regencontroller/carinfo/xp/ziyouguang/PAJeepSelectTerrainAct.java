package com.vf5regencontroller.carinfo.xp.ziyouguang;

import android.os.Bundle;
import android.widget.TextView;
import com.vf5regencontroller.canbus.BaseActivity;
import com.vf5regencontroller.canbus.R;
import com.vf5regencontroller.module.IUiNotify;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class PAJeepSelectTerrainAct extends BaseActivity {
    private IUiNotify mNotifyCanbus = new IUiNotify() { // from class: com.vf5regencontroller.carinfo.xp.ziyouguang.PAJeepSelectTerrainAct.1
        @Override // com.vf5regencontroller.module.IUiNotify
        public void onNotify(int updateCode, int[] ints, float[] flts, String[] strs) {
            int value = DataCanbus.DATA[updateCode];
            switch (updateCode) {
                case 229:
                    switch (value) {
                        case 0:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("AUTO");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode0);
                            break;
                        case 1:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Normal");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode1);
                            break;
                        case 2:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Snow");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode2);
                            break;
                        case 3:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Mud");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode3);
                            break;
                        case 4:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Sand");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode4);
                            break;
                        case 5:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Rock");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode5);
                            break;
                        case 6:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Sport");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode6);
                            break;
                        case 7:
                            ((TextView) PAJeepSelectTerrainAct.this.findViewById(R.id.tv_text1)).setText("Eco");
                            PAJeepSelectTerrainAct.this.findViewById(R.id.id_image1).setBackgroundResource(R.drawable.ic_pa_jeep_mode7);
                            break;
                    }
                    break;
            }
        }
    };

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_0374_pa_jeep_select_terrain);
        init();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void init() {
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        DataCanbus.PROXY.cmd(4, new int[]{82}, null, null);
        addNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        removeNotify();
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void addNotify() {
        DataCanbus.NOTIFY_EVENTS[229].addNotify(this.mNotifyCanbus, 1);
    }

    @Override // com.vf5regencontroller.canbus.BaseActivity
    public void removeNotify() {
        DataCanbus.NOTIFY_EVENTS[229].removeNotify(this.mNotifyCanbus);
    }
}
