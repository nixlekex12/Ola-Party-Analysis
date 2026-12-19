package com.bytedance.sdk.component.sUS.pvs.sUS;

import com.bytedance.sdk.component.sUS.pvs.so;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static volatile icD pvs;

    public static icD pvs() {
        if (pvs != null) goto L15;
        monitor-enter(icD.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG(so.yiw().sUS(), new sUS(so.yiw().sUS()));     // Catch: Throwable -> L11
    L9:
        monitor-exit(icD.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }
}
