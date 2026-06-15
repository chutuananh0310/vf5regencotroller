package com.vf5regencontroller.module.canbus;

import android.os.RemoteException;
import com.vf5regencontroller.canbus.JumpPage;
import com.vf5regencontroller.canbus.TheApp;
import com.vf5regencontroller.carinfo.golf7.ConstGolf;
import com.vf5regencontroller.carinfo.golf7.Golf7FunctionalDrivingInfo1Acti;
import com.vf5regencontroller.ipc.IModuleCallback;
import com.vf5regencontroller.ui.air.AirHelper;
import com.vf5regencontroller.ui.air.Air_0040_XP_Golf7;
import com.vf5regencontroller.ui.door.DoorHelper;
import com.vf5regencontroller.util.HandlerUI;
import com.vf5regencontroller.util.ToolkitMisc;

/* JADX INFO: loaded from: classes.dex */
public class Callback_0437_BNR_GaoErfu extends CallbackCanbusBase {
    Runnable mDismissFunctionalDrivingInfo1 = new Runnable() { // from class: com.vf5regencontroller.module.canbus.Callback_0437_BNR_GaoErfu.1
        @Override // java.lang.Runnable
        public void run() {
            if (Golf7FunctionalDrivingInfo1Acti.mIsFront && Golf7FunctionalDrivingInfo1Acti.mInstance != null) {
                Golf7FunctionalDrivingInfo1Acti.mInstance.finish();
            }
        }
    };

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void in() {
        IModuleCallback callback = ModuleCallbackCanbusProxy.getInstance();
        for (int i = 0; i < 470; i++) {
            DataCanbus.PROXY.register(callback, i, 1);
        }
        DoorHelper.sUcDoorEngine = 109;
        DoorHelper.sUcDoorFl = 110;
        DoorHelper.sUcDoorFr = 111;
        DoorHelper.sUcDoorRl = 112;
        DoorHelper.sUcDoorRr = 113;
        DoorHelper.sUcDoorBack = 114;
        AirHelper.getInstance().buildUi(new Air_0040_XP_Golf7(TheApp.getInstance()));
        for (int i2 = 87; i2 < 108; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].addNotify(AirHelper.SHOW_AND_REFRESH, 0);
        }
        DoorHelper.getInstance().buildUi();
        for (int i3 = 109; i3 < 115; i3++) {
            DataCanbus.NOTIFY_EVENTS[i3].addNotify(DoorHelper.getInstance(), 0);
        }
    }

    @Override // com.vf5regencontroller.module.canbus.CallbackCanbusBase
    public void out() {
        for (int i = 109; i < 115; i++) {
            DataCanbus.NOTIFY_EVENTS[i].removeNotify(DoorHelper.getInstance());
        }
        for (int i2 = 87; i2 < 108; i2++) {
            DataCanbus.NOTIFY_EVENTS[i2].removeNotify(AirHelper.SHOW_AND_REFRESH);
        }
        AirHelper.getInstance().destroyUi();
        DoorHelper.getInstance().destroyUi();
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0) {
            switch (updateCode) {
                case 74:
                    warningVehicle(updateCode, ints);
                    break;
                case 75:
                    warningStartStop(updateCode, ints);
                    break;
                case 76:
                    convConsumer(updateCode, ints);
                    break;
                case 82:
                    if (strs != null && strs.length >= 1 && !ToolkitMisc.strEqual(ConstGolf.mCarId, strs[0])) {
                        ConstGolf.mCarId = strs[0];
                        DataCanbus.NOTIFY_EVENTS[updateCode].onNotify();
                        break;
                    }
                    break;
                case 138:
                    convDrivingMode(updateCode, ints);
                    break;
                default:
                    if (updateCode >= 0 && updateCode < 470) {
                        HandlerCanbus.update(updateCode, ints);
                        break;
                    }
                    break;
            }
        }
    }

    private void convDrivingMode(int updateCode, int[] ints) {
        if (updateCode == 138) {
            HandlerCanbus.update(updateCode, ints);
            int value = ints[0];
            if (value == 1 && !Golf7FunctionalDrivingInfo1Acti.mIsFront) {
                JumpPage.startActivity("com.vf5regencontroller.canbus", "com.vf5regencontroller.carinfo.golf7.Golf7FunctionalDrivingInfo1Acti");
            }
            HandlerUI.getInstance().removeCallbacks(this.mDismissFunctionalDrivingInfo1);
            HandlerUI.getInstance().postDelayed(this.mDismissFunctionalDrivingInfo1, 100000L);
        }
    }

    private void convConsumer(int updateCode, int[] ints) {
        if (ints != null && ints.length >= 2 && ints[0] >= 0 && ints[0] < 7) {
            ConstGolf.mConvConsumer[ints[0]] = ints;
            DataCanbus.NOTIFY_EVENTS[updateCode].onNotify(ints, null, null);
        }
    }

    private void warningVehicle(int updateCode, int[] ints) {
        if (ints != null && ints.length >= 2 && ints[0] >= 0 && ints[0] < 16) {
            ConstGolf.mVehicleWarning[ints[0]] = ints;
            DataCanbus.NOTIFY_EVENTS[updateCode].onNotify(ints, null, null);
        }
    }

    private void warningStartStop(int updateCode, int[] ints) {
        if (ints != null && ints.length >= 2 && ints[0] >= 0 && ints[0] < 7) {
            ConstGolf.mSartStop[ints[0]] = ints;
            DataCanbus.NOTIFY_EVENTS[updateCode].onNotify(ints, null, null);
        }
    }
}
