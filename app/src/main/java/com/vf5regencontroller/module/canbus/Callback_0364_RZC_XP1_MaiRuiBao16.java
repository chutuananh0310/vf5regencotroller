package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.JumpPage;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.carinfo.xp.yinglang.GmConstData;
import com.vf5regencontroller.carinfo.xp.yinglang.XpMrbAirControlAct;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.ui.air.AirHelper;
import com.vf5regencontroller.ui.air.Air_0359_XP1_16mairuibao;
import com.vf5regencontroller.ui.door.DoorHelper;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0364_RZC_XP1_MaiRuiBao16 extends CallbackCanbusBase {
    public static final int U_AIR_END = 113;
    public static final int U_AIR_SYNC = 112;
    public static final int U_CNT_MAX = 126;
    public static final int U_JUMP_AIRCONTRL = 125;
    public static final int U_RAMP_ASSIST = 124;
    public static final int U_WIFI_NAME = 120;
    public static final int U_WIFI_PSWORD = 121;
    public static String WifiName;
    public static String WifiPsword;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 126; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        DoorHelper.sUcDoorEngine = 113;
        DoorHelper.sUcDoorFl = 114;
        DoorHelper.sUcDoorFr = 115;
        DoorHelper.sUcDoorRl = 116;
        DoorHelper.sUcDoorRr = 117;
        DoorHelper.sUcDoorBack = 118;
        AirHelper.getInstance().buildUi(new Air_0359_XP1_16mairuibao(TheApp.getInstance()));
        DoorHelper.getInstance().buildUi();
        for (int i2 = 113; i2 < 119; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].addNotify(DoorHelper.getInstance(), 0);
        }
        for (int i3 = 87; i3 < 113; i3++) {
            DataCanbus.NOTIFY_EVENTS[i3].addNotify(AirHelper.SHOW_AND_REFRESH, 0);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 113; i < 119; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(DoorHelper.getInstance());
        }
        for (int i2 = 87; i2 < 113; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].removeNotify(AirHelper.SHOW_AND_REFRESH);
        }
        AirHelper.getInstance().destroyUi();
        DoorHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        switch (updateCode) {
            case 18:
                if (strs != null && strs.length > 0) {
                    GmConstData.anjixingNumber = strs[0];
                    DataCanbus.NOTIFY_EVENTS[updateCode].onNotify();
                    break;
                }
                break;
            case 120:
                if (strs != null && strs.length > 0) {
                    WifiName = strs[0];
                    DataCanbus.NOTIFY_EVENTS[updateCode].onNotify();
                    break;
                }
                break;
            case 121:
                if (strs != null && strs.length > 0) {
                    WifiPsword = strs[0];
                    DataCanbus.NOTIFY_EVENTS[updateCode].onNotify();
                    break;
                }
                break;
            case 125:
                int value = ints[0];
                if (value == 1 && !XpMrbAirControlAct.mIsFront) {
                    JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.xp.yinglang.XpMrbAirControlAct");
                    break;
                }
                break;
            default:
                if (updateCode >= 0 && updateCode < 126) {
                    HandlerCanbus.update(updateCode, ints);
                    break;
                }
                break;
        }
    }
}
