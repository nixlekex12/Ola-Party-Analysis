package com.pgl.ssdk;

/* JADX INFO: loaded from: classes4.dex */
public class H implements Thread.UncaughtExceptionHandler {
    private static volatile H c;
    private final Thread.UncaughtExceptionHandler a;
    private volatile boolean b;

    private H() {
        this.b = false;
        this.a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static H b() {
        if (c != null) goto L15;
        monitor-enter(H.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new H();     // Catch: Throwable -> L11
    L9:
        monitor-exit(H.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public boolean a() {
        return this.b;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r2, Throwable r3) {
        this.b = true;
        Thread.UncaughtExceptionHandler r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 == this) goto L8;
        r0.uncaughtException(r2, r3);
        return;
    L8:
        return;
    }
}
