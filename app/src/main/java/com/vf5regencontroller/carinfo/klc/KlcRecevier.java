package com.vf5regencontroller.carinfo.klc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class KlcRecevier extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (DataCanbus.DATA[1000] == 458788) {
            if (action.equals("com.vf5regencontroller.onstar.showpip") && !KlcOnStarGl6Act.mIsFront) {
                ShowPip.showWindow();
            } else if (action.equals("com.vf5regencontroller.onstar.showpip") && !KlcOnStarAct.mIsFront) {
                ShowPip.showWindow();
            }
        }
    }
}
