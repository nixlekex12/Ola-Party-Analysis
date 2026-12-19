package com.yy.appbase.util;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class v {
    private static ConcurrentHashMap<String, Long> a;

    static {
        a = new ConcurrentHashMap();
    }

    public static synchronized boolean a() {
        monitor-enter(v.class);
        boolean r1 = b("default_key");     // Catch: Throwable -> L7
        monitor-exit(v.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean b(String r3) {
        monitor-enter(v.class);
        boolean r4 = c(r3, 1000);     // Catch: Throwable -> L8
        monitor-exit(v.class);
        return r4;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean c(String r9, long r10) {
        monitor-enter(v.class);
        ConcurrentHashMap<String, Long> r1 = a;     // Catch: Throwable -> L25
        if (r1 != null) goto L7;
        monitor-exit(v.class);
        return true;
    L7:
        if (r1.get(r9) != null) goto L11;
        a.put(r9, Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L25
        monitor-exit(v.class);
        return true;
    L11:
        long r3 = a.get(r9).longValue();     // Catch: Throwable -> L25
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L25
        if ((r5 - r3) <= r10) goto L15;
    L20:
        a.put(r9, Long.valueOf(r5));     // Catch: Throwable -> L25
        monitor-exit(v.class);
        return true;
    L15:
        if (r5 < r3) goto L20;
        monitor-exit(v.class);
        return false;
    L25:
        th = move-exception;
        throw th;
    }
}
