package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final Map<String, c> a = null;
    private static final Object b = null;

    static {
        a = new ConcurrentHashMap(16);
        b = new Object();
    }

    public static c a(GrsBaseInfo r5, Context r6) {
        Object r0 = b;
        monitor-enter(r0);
        int r1 = r5.uniqueCode();     // Catch: Throwable -> L16
        Map<String, c> r2 = a;     // Catch: Throwable -> L16
        c r3 = r2.get(r6.getPackageName() + r1);     // Catch: Throwable -> L16
        if (r3 != null) goto L7;
        c r4 = new c(r6, r5);     // Catch: Throwable -> L16
        r2.put(r6.getPackageName() + r1, r4);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r4;
    L7:
        if (r3.a(new c(r5)) == false) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r3;
    L10:
        c r7 = new c(r6, r5);     // Catch: Throwable -> L16
        r2.put(r6.getPackageName() + r1, r7);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r7;
    L16:
        th = move-exception;
        throw th;
    }
}
