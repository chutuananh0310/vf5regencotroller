package com.vf5regencontroller.carinfo.focus.yl;

import com.vf5regencontroller.module.canbus.DataCanbus;

/* JADX INFO: loaded from: classes.dex */
public class FFuncYLFocus {
    public static void C_SET_CONTROT(int modeType, int modeCmd) {
        DataCanbus.PROXY.cmd(3, modeType, modeCmd);
    }

    public static void C_CD_LIST_SELECT(int position) {
        DataCanbus.PROXY.cmd(5, position);
    }

    public static void C_CMD_REQUEST(int cmdCode) {
        DataCanbus.PROXY.cmd(0, cmdCode);
    }
}
