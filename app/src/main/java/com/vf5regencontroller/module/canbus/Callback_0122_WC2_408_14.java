package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.JumpPage;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.carinfo.biaozhi408.BZ408AirControlActi;
import com.vf5regencontroller.carinfo.psa_all.PSAOilMileIndexActi;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.ui.air.AirHelper;
import com.vf5regencontroller.ui.air.Air_0122_WC2_408_14;
import com.vf5regencontroller.ui.door.DoorHelper;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0122_WC2_408_14 extends CallbackCanbusBase {
    public static final int U_CNT_MAX = 163;
    public static final int U_SHOW_AIR_KEY = 162;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 163; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        DoorHelper.sUcDoorEngine = 0;
        DoorHelper.sUcDoorFl = 1;
        DoorHelper.sUcDoorFr = 2;
        DoorHelper.sUcDoorRl = 3;
        DoorHelper.sUcDoorRr = 4;
        DoorHelper.sUcDoorBack = 5;
        AirHelper.getInstance().buildUi(new Air_0122_WC2_408_14(TheApp.getInstance()));
        DoorHelper.getInstance().buildUi();
        for (int i2 = 0; i2 < 6; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].addNotify(DoorHelper.getInstance(), 0);
        }
        for (int i3 = 10; i3 < 93; i3++) {
            DataCanbus.NOTIFY_EVENTS[i3].addNotify(AirHelper.SHOW_AND_REFRESH, 0);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 0; i < 6; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(DoorHelper.getInstance());
        }
        for (int i2 = 10; i2 < 93; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].removeNotify(AirHelper.SHOW_AND_REFRESH);
        }
        AirHelper.getInstance().destroyUi();
        DoorHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 163) {
            if (updateCode == 111) {
                HandlerCanbus.update(updateCode, ints);
                int value = DataCanbus.DATA[111];
                if (value == 1 && !PSAOilMileIndexActi.mIsFront) {
                    JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.biaozhi408.BZ408OilMileIndexActi");
                    return;
                } else {
                    if (value == 0 && PSAOilMileIndexActi.mIsFront && PSAOilMileIndexActi.mInstance != null) {
                        PSAOilMileIndexActi.mInstance.finish();
                        return;
                    }
                    return;
                }
            }
            if (updateCode == 162) {
                if (ints[0] == 1 && !BZ408AirControlActi.mIsFront) {
                    JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.biaozhi408.BZ408AirControlActi");
                    return;
                } else {
                    if (ints[0] == 1 && BZ408AirControlActi.mIsFront && BZ408AirControlActi.mInstance != null) {
                        BZ408AirControlActi.mInstance.finish();
                        return;
                    }
                    return;
                }
            }
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
