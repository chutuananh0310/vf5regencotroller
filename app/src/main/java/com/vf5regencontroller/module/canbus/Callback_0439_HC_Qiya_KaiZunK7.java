package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.ui.air.AirHelper;
import com.vf5regencontroller.ui.air.Air_0439_HC_QiyaKaizunK7;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0439_HC_Qiya_KaiZunK7 extends CallbackCanbusBase {
    public static final int CMD_CAREQ_CTRL = 0;
    public static final int U_CAREQ_BAL = 98;
    public static final int U_CAREQ_BASS = 96;
    public static final int U_CAREQ_BEGIN = 94;
    public static final int U_CAREQ_FAD = 99;
    public static final int U_CAREQ_MID = 100;
    public static final int U_CAREQ_TREBLE = 97;
    public static final int U_CAREQ_VOL = 95;
    public static final int U_CNT_MAX = 101;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 101; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        AirHelper.getInstance().buildUi(new Air_0439_HC_QiyaKaizunK7(TheApp.getInstance()));
        for (int i2 = 10; i2 < 93; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].addNotify(AirHelper.SHOW_AND_REFRESH, 0);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 10; i < 93; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(AirHelper.SHOW_AND_REFRESH);
        }
        AirHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 101) {
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
