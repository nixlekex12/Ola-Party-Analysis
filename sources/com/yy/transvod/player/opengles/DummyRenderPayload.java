package com.yy.transvod.player.opengles;

import com.yy.transvod.player.log.TLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class DummyRenderPayload {
    private AtomicBoolean processed;

    public DummyRenderPayload() {
        this.processed = new AtomicBoolean(false);
    }

    public synchronized void blockUntilDelivered() throws InterruptedException {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.processed.get() == true) goto L7;
        wait(500);     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    public synchronized void blockUntilDelivered(int r4) throws InterruptedException {
        monitor-enter(this);
        int r0 = r4;
    L14:
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.processed.get() == true) goto L9;
        if (r0 <= 0) goto L9;
        wait(500);     // Catch: Throwable -> L11
        r0 = r0 - 1;     // Catch: Throwable -> L11
        TLog.info(this, "blockUntilDelivered : maxWaitCount = " + r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    public synchronized void markAsProcessed() {
        monitor-enter(this);
        this.processed.set(true);     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
