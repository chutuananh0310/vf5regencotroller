package com.vf5regencontroller.module.sound;

import android.os.RemoteException;
import com.vf5regencontroller.ipc.IModuleCallback;

/* JADX INFO: loaded from: classes.dex */
public class ModuleCallbackSound extends IModuleCallback.Stub {
    private static final ModuleCallbackSound INSTANCE = new ModuleCallbackSound();

    public static ModuleCallbackSound getInstance() {
        return INSTANCE;
    }

    private ModuleCallbackSound() {
    }

    public boolean intsOk(int[] ints, int min) {
        return ints != null && ints.length >= min;
    }

    @Override // com.vf5regencontroller.ipc.IModuleCallback
    public void update(int updateCode, int[] ints, float[] flts, String[] strs) throws RemoteException {
        if (updateCode >= 0 && updateCode < 50 && intsOk(ints, 1)) {
            HandlerSound.update(updateCode, ints[0]);
        }
    }
}
