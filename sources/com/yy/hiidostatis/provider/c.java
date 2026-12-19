package com.yy.hiidostatis.provider;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static ConcurrentHashMap<String, b> a;
    private static b b;

    static {
        a = new ConcurrentHashMap();
        b = null;
    }

    public c() {
    }

    public static b a(Context r3, String r4) {
        b r0 = a.get(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        monitor-enter(c.class);
        b r1 = a.get(r4);     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        monitor-exit(c.class);     // Catch: Throwable -> L14
        return r1;
    L11:
        b r2 = new b(r3, r4, false);     // Catch: Throwable -> L14
        a.put(r4, r2);     // Catch: Throwable -> L14
        monitor-exit(c.class);     // Catch: Throwable -> L14
        return r2;
    L14:
        th = move-exception;
        throw th;
    }

    public static b b(Context r3, String r4) {
        b r0 = b;
        if (r0 == null) goto L6;
        return r0;
    L6:
        monitor-enter(c.class);
        b r1 = b;     // Catch: Throwable -> L15
        if (r1 == null) goto L11;
        monitor-exit(c.class);     // Catch: Throwable -> L15
        return r1;
    L11:
        b r2 = new b(r3, r4, true);     // Catch: Throwable -> L15
        b = r2;     // Catch: Throwable -> L15
        a.put(r4, r2);     // Catch: Throwable -> L15
        monitor-exit(c.class);     // Catch: Throwable -> L15
        return b;
    L15:
        th = move-exception;
        throw th;
    }

    public static b c() {
        return b;
    }
}
