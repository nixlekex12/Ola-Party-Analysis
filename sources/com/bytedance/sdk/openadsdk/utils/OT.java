package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class OT {
    public static boolean pvs;

    static {
        pvs = pvs();
    }

    public static void pvs(int r3) {
        SharedPreferences.Editor r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getSharedPreferences("pag_sp_prop_switch", 0).edit();     // Catch: Throwable -> L4
        r0.putInt("perf_con_use_prop", r3);     // Catch: Throwable -> L4
        r0.apply();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
    }

    private static boolean pvs() {
    L11:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
    L13:
        return true;
    L4:
        if (com.bytedance.sdk.openadsdk.core.mnm.pvs() == null) goto L13;
        SharedPreferences r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getSharedPreferences("pag_sp_prop_switch", 0);     // Catch: Throwable -> L11
        if (r1 == null) goto L13;
        if (r1.getInt("perf_con_use_prop", 1) != 1) goto L10;
        return true;
    L10:
        return false;
    }
}
