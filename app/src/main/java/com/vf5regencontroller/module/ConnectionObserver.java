package com.vf5regencontroller.module;

import com.vf5regencontroller.ipc.IRemoteToolkit;

/* JADX INFO: loaded from: classes.dex */
public interface ConnectionObserver {
    void onConnected(IRemoteToolkit iRemoteToolkit);

    void onDisconnected();
}
