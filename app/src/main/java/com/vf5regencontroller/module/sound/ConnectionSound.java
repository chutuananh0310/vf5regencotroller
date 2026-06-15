package com.vf5regencontroller.module.sound;

import android.os.RemoteException;
import com.vf5regencontroller.ipc.IRemoteToolkit;
import com.vf5regencontroller.module.ConnectionObserver;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionSound implements ConnectionObserver {
    private static final ConnectionSound INSTANCE = new ConnectionSound();

    public static ConnectionSound getInstance() {
        return INSTANCE;
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onConnected(IRemoteToolkit toolkit) {
        try {
            DataSound.PROXY.setRemoteModule(toolkit.getRemoteModule(4));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        ModuleCallbackSound callback = ModuleCallbackSound.getInstance();
        DataSound.PROXY.register(callback, 2, 1);
        DataSound.PROXY.register(callback, 3, 1);
    }

    @Override // com.vf5regencontroller.module.ConnectionObserver
    public void onDisconnected() {
        DataSound.PROXY.setRemoteModule(null);
    }
}
