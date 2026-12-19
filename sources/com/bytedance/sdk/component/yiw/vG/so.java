package com.bytedance.sdk.component.yiw.vG;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private static HashMap<Integer, sUS> icD;
    private static volatile so pvs;
    private static HashMap<Integer, pvs> vG;

    private so() {
        icD = new HashMap();
        vG = new HashMap();
    }

    public static synchronized so pvs() {
        monitor-enter(so.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (pvs != null) goto L15;
        monitor-enter(so.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (pvs != null) goto L10;
        pvs = new so();     // Catch: Throwable -> L12
    L10:
        monitor-exit(so.class);     // Catch: Throwable -> L12
    L15:
        so r1 = pvs;     // Catch: Throwable -> L18
        monitor-exit(so.class);
        return r1;
    }

    public pvs pvs(int r3, Context r4) {
        pvs r0 = vG.get(Integer.valueOf(r3));
        if (r0 != null) goto L6;
        pvs r1 = new pvs(r4, r3);
        vG.put(Integer.valueOf(r3), r1);
        return r1;
    L6:
        return r0;
    }

    public sUS pvs(int r3) {
        sUS r0 = icD.get(Integer.valueOf(r3));
        if (r0 != null) goto L6;
        sUS r1 = new sUS(r3);
        icD.put(Integer.valueOf(r3), r1);
        return r1;
    L6:
        return r0;
    }
}
