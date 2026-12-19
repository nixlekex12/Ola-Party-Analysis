package com.bytedance.sdk.component.adexpress.Jd;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    public static void icD(com.bytedance.sdk.component.so.so r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.component.adexpress.pvs.pvs.vG r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG();
        ExecutorService r1 = null;
        if (r0 == null) goto L7;
        r1 = r0.Ju();
    L7:
        if (r1 == null) goto L10;
        r2.setPriority(r3);
        r1.execute(r2);
        return;
    L10:
        com.bytedance.sdk.component.so.sUS.pvs(r2);
    }

    public static ScheduledFuture pvs(Runnable r1, long r2, TimeUnit r4) {
        return com.bytedance.sdk.component.so.sUS.sUS().schedule(r1, r2, r4);
    }

    public static void pvs(com.bytedance.sdk.component.so.so r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.component.adexpress.pvs.pvs.vG r0 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().vG();
        ExecutorService r1 = null;
        if (r0 == null) goto L7;
        r1 = r0.IP();
    L7:
        if (r1 == null) goto L10;
        r2.setPriority(r3);
        r1.execute(r2);
        return;
    L10:
        com.bytedance.sdk.component.so.sUS.pvs(r2, r3);
    }
}
