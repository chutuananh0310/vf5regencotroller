package com.vf5regencontroller.carinfo.mzd.cx5;

import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class FucMZD {
    public static void C_MZD_CX5_CMD(int val1, int val2) {
        DataCanbus.PROXY.cmd(0, new int[]{val1, val2}, null, null);
    }
}
