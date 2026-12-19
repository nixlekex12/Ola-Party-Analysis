package com.bykv.vk.openvk.component.video.pvs.pvs.icD;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    public static final ConcurrentHashMap<String, icD> pvs = null;

    static {
        pvs = new ConcurrentHashMap();
    }

    public static synchronized void pvs(Context r3, com.bykv.vk.openvk.component.video.api.vG.vG r4, com.bykv.vk.openvk.component.video.api.NB.pvs.InterfaceC0181pvs r5) {
        monitor-enter(vG.class);
        if (r4 != null) goto L19;
        monitor-exit(vG.class);
        return;
    L19:
    L16:
        th = move-exception;
        throw th;
    L8:
        if (Build.VERSION.SDK_INT < 23) goto L13;
        ConcurrentHashMap<String, icD> r1 = pvs;     // Catch: Throwable -> L16
        icD r2 = r1.get(r4.IP());     // Catch: Throwable -> L16
        if (r2 != null) goto L12;
        r2 = new icD(r3, r4);     // Catch: Throwable -> L16
        r1.put(r4.IP(), r2);     // Catch: Throwable -> L16
        r4.vG();     // Catch: Throwable -> L16
        r4.IP();     // Catch: Throwable -> L16
    L12:
        r2.pvs(r5);     // Catch: Throwable -> L16
    L13:
        r4.vG();     // Catch: Throwable -> L16
        r4.IP();     // Catch: Throwable -> L16
        monitor-exit(vG.class);
    }

    public static synchronized void pvs(com.bykv.vk.openvk.component.video.api.vG.vG r3) {
        monitor-enter(vG.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (Build.VERSION.SDK_INT < 23) goto L10;
        icD r1 = pvs.remove(r3.IP());     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.pvs(true);     // Catch: Throwable -> L12
    L9:
        r3.vG();     // Catch: Throwable -> L12
        r3.IP();     // Catch: Throwable -> L12
    L10:
        monitor-exit(vG.class);
    }
}
