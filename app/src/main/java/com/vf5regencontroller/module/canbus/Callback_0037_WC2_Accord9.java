package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.JumpPage;
import com.vf5regencontroller.carinfo.accord9.wc.Accord9HBackCamera;
import com.vf5regencontroller.ipc.IModuleCallback;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0037_WC2_Accord9 extends CallbackCanbusBase {
    public static final int U_CAR_CAMERA_MODE = 4;
    public static final int U_CAR_RIGHTCAMERA_STATE = 2;
    public static final int U_CAR_SCREEN_BRIGHTNESS_MODE = 1;
    public static final int U_CAR_SCREEN_COLOR = 3;
    public static final int U_CNT_MAX = 5;
    public static final int U_CURRENT_SPEED = 0;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 5; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        DataCanbus.PROXY.register(callback, FinalCanbus.U_ORI_CARBACK, 1);
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode == 1021) {
            int value = ints[0];
            if (value == 1 && !Accord9HBackCamera.isFront) {
                JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.accord9.wc.Accord9HBackCamera");
                return;
            } else {
                if (value == 0 && Accord9HBackCamera.isFront && Accord9HBackCamera.mInstance != null) {
                    Accord9HBackCamera.mInstance.finish();
                    return;
                }
                return;
            }
        }
        if (updateCode >= 0 && updateCode < 5) {
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
