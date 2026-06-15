package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.JumpPage;
import com.vf5regencontroller.carinfo.biaozhi408.BZ408OilMileIndexActi;
import com.vf5regencontroller.carinfo.psa_all.PSAOilMileIndexActi;
import com.vf5regencontroller.carinfo.rzc.biaozhi408.RZC_BZ408AlarmRecordActi;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.ui.door.DoorHelper;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0123_RZC4_PSA301 extends CallbackCanbusBase {
    public static final int U_CNT_MAX = 162;
    public static int mSum = -1;
    public static int mCurrPage = -1;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 162; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        DoorHelper.sUcDoorEngine = 0;
        DoorHelper.sUcDoorFl = 1;
        DoorHelper.sUcDoorFr = 2;
        DoorHelper.sUcDoorRl = 3;
        DoorHelper.sUcDoorRr = 4;
        DoorHelper.sUcDoorBack = 5;
        DoorHelper.getInstance().buildUi();
        for (int i2 = 0; i2 < 6; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].addNotify(DoorHelper.getInstance(), 0);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 0; i < 6; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(DoorHelper.getInstance());
        }
        DoorHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 162) {
            if (updateCode == 111) {
                HandlerCanbus.update(updateCode, ints);
                int value = DataCanbus.DATA[111];
                if (value == 1 && !BZ408OilMileIndexActi.mIsFront) {
                    JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.biaozhi408.BZ408OilMileIndexActi");
                    return;
                } else {
                    if (value == 0 && BZ408OilMileIndexActi.mIsFront && PSAOilMileIndexActi.mInstance != null) {
                        PSAOilMileIndexActi.mInstance.finish();
                        return;
                    }
                    return;
                }
            }
            if (updateCode == 112) {
                HandlerCanbus.update(updateCode, ints);
                int value2 = DataCanbus.DATA[112];
                if (value2 != 0 && !RZC_BZ408AlarmRecordActi.mIsFront) {
                    JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.rzc.biaozhi408.RZC_BZ408AlarmRecordActi");
                    return;
                } else {
                    if (value2 == 0 && RZC_BZ408AlarmRecordActi.mIsFront && RZC_BZ408AlarmRecordActi.mInstance != null) {
                        RZC_BZ408AlarmRecordActi.mInstance.finish();
                        return;
                    }
                    return;
                }
            }
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
