package com.hiido.snappy;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static boolean a;
    private static volatile SnappyNative b;

    static {
    }

    private static synchronized void a() {
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (a == true) goto L7;
        com.yy.hiyo.aab.aop.a.d("snappy-android");     // Catch: Throwable -> L9
        a = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(b.class);
    }

    static synchronized SnappyNative b() {
        monitor-enter(b.class);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (b == null) goto L9;
        SnappyNative r1 = b;     // Catch: Throwable -> L12
        monitor-exit(b.class);
        return r1;
    L9:
        a();     // Catch: Throwable -> L12
        c(new SnappyNative());     // Catch: Throwable -> L12
        SnappyNative r2 = b;     // Catch: Throwable -> L12
        monitor-exit(b.class);
        return r2;
    }

    static synchronized void c(SnappyNative r1) {
        monitor-enter(b.class);
        b = r1;     // Catch: Throwable -> L7
        monitor-exit(b.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
