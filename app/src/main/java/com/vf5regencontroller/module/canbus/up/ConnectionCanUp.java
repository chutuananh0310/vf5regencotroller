package com.vf5regencontroller.module.canbus.up;

import android.os.RemoteException;
import com.vf5regencontroller.ipc.IRemoteToolkit;
import com.vf5regencontroller.module.ConnectionObserver;
import com.vf5regencontroller.module.canbus.ModuleCallbackCanbusProxy;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionCanUp implements ConnectionObserver {
    private static final ConnectionCanUp INSTANCE = new ConnectionCanUp();

    public static ConnectionCanUp getInstance() {
        return INSTANCE;
    }

    private ConnectionCanUp() {
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onConnected(IRemoteToolkit toolkit) {
        try {
            DataCanUp.PROXY.setRemoteModule(toolkit.getRemoteModule(14));
            ModuleCallbackCanUpProxy callback = ModuleCallbackCanUpProxy.getInstance();
            DataCanUp.PROXY.register(callback, 100, 1);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onDisconnected() {
        DataCanUp.PROXY.setRemoteModule(null);
        DataCanUp.DATA[100] = 0;
        ModuleCallbackCanbusProxy.getInstance().setCallbackCanbus(null);
    }
}
