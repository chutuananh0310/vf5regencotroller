package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.ipc.IModuleCallback;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0349_BAGOO_XP1_PorscheCayenne extends CallbackCanbusBase {
    public static final int U_AVERAGE_SPEED = 4;
    public static final int U_CARINFO_BEGIN = 0;
    public static final int U_CNT_MAX = 5;
    public static final int U_CUR_OIL_EXPEND = 1;
    public static final int U_DRIVING_TIME = 3;
    public static final int U_OPTIMAL_OIL_EXPEND = 2;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 5; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 5) {
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
