package com.vf5regencontroller.module.main;

import android.os.RemoteException;
import com.vf5regencontroller.ipc.IRemoteToolkit;
import com.vf5regencontroller.module.ConnectionObserver;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionMain implements ConnectionObserver {
    private static final ConnectionMain INSTANCE = new ConnectionMain();

    public static ConnectionMain getInstance() {
        return INSTANCE;
    }

    private ConnectionMain() {
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onConnected(IRemoteToolkit toolkit) {
        try {
            DataMain.PROXY.setRemoteModule(toolkit.getRemoteModule(0));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        ModuleCallbackMain callback = ModuleCallbackMain.getInstance();
        DataMain.PROXY.register(callback, 0, 1);
        DataMain.PROXY.register(callback, 12, 1);
        DataMain.PROXY.register(callback, 174, 1);
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onDisconnected() {
        DataMain.PROXY.setRemoteModule(null);
    }
}
