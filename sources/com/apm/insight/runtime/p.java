package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class p {
    private static volatile u a;
    private static volatile Handler b;

    static {
    }

    public p() {
    }

    public static HandlerThread a() {
        if (a != null) goto L15;
        monitor-enter(p.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new u("default_npth_thread");     // Catch: Throwable -> L11
        a.b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(p.class);     // Catch: Throwable -> L11
    L15:
        return a.c();
    }

    public static u b() {
        if (a != null) goto L6;
        a();
    L6:
        return a;
    }
}
