package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.module.main.DataMain;
import com.vf5regencontroller.ui.air.AirHelper;
import com.vf5regencontroller.ui.air.Air_0101_WC2_Nissan_All;
import com.vf5regencontroller.ui.door.DoorHelper;
import com.vf5regencontroller.ui.parking.ParkingHelper;
import com.vf5regencontroller.ui.parking.Parking_QiJun;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0101_WC1_QiJun extends CallbackCanbusBase {
    public static final int C_PARKING_KEYDOWN = 1;
    public static final int U_CAREQ_A6_D0_B70 = 98;
    public static final int U_CAREQ_A6_D1_B70 = 99;
    public static final int U_CAREQ_A6_D2_B70 = 100;
    public static final int U_CAREQ_A6_D3_B70 = 101;
    public static final int U_CAREQ_A6_D4_B70 = 102;
    public static final int U_CAREQ_A6_D5_B70 = 103;
    public static final int U_CAREQ_A6_D6_B20 = 106;
    public static final int U_CAREQ_A6_D6_B3 = 105;
    public static final int U_CAREQ_A6_D6_B4 = 104;
    public static final int U_CAREQ_A6_D7_B70 = 107;
    public static final int U_CNT_MAX = 108;
    public static final int U_PARK_BTN = 96;
    public static final int U_PARK_CAMERA = 97;
    public static final int U_PARK_PAGE = 95;
    public static final int U_PARK_TXTMSG = 94;

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 108; i++) {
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
        AirHelper.getInstance().buildUi(new Air_0101_WC2_Nissan_All(TheApp.getInstance()));
        for (int i3 = 10; i3 < 93; i3++) {
            DataCanbus.NOTIFY_EVENTS[i3].addNotify(AirHelper.SHOW_AND_REFRESH, 0);
        }
        if (DataCanbus.DATA[1000] == 458853) {
            ParkingHelper.getInstance().buildUi(new Parking_QiJun(TheApp.getInstance()));
            DataMain.NOTIFY_EVENTS[12].addNotify(ParkingHelper.getInstance(), 0);
            for (int i4 = 94; i4 <= 97; i4++) {
                DataCanbus.NOTIFY_EVENTS[i4].addNotify(ParkingHelper.getInstance(), 0);
            }
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 0; i < 6; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(DoorHelper.getInstance());
        }
        DoorHelper.getInstance().destroyUi();
        for (int i2 = 10; i2 < 93; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].removeNotify(AirHelper.SHOW_AND_REFRESH);
        }
        AirHelper.getInstance().destroyUi();
        DataMain.NOTIFY_EVENTS[12].removeNotify(ParkingHelper.getInstance());
        ParkingHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 108) {
            HandlerCanbus.update(updateCode, ints);
        }
    }
}
