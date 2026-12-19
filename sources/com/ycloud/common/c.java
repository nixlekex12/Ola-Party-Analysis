package com.ycloud.common;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private final AtomicBoolean a;

    public c() {
        this.a = new AtomicBoolean(false);
    }

    public synchronized void a(int r4) throws InterruptedException {
        monitor-enter(this);
        int r0 = r4;
    L14:
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.a.get() == true) goto L9;
        if (r0 <= 0) goto L9;
        wait(500);     // Catch: Throwable -> L11
        r0 = r0 - 1;     // Catch: Throwable -> L11
        com.ycloud.toolbox.log.c.j(this, "blockUntilDelivered : maxWaitCount = " + r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public synchronized void b() {
        monitor-enter(this);
        this.a.set(true);     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
