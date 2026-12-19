package com.ycloud.audio;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static volatile b b;
    AtomicBoolean a;

    static {
    }

    public b() {
        this.a = new AtomicBoolean(false);
    }

    public static b a() {
        if (b != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    public boolean b() {
        return this.a.get();
    }

    public void c(boolean r2) {
        this.a.set(r2);
    }
}
