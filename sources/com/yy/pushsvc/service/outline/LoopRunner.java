package com.yy.pushsvc.service.outline;

import android.util.Log;
import com.yy.pushsvc.executor.DefaultQueueExecutor;
import com.yy.pushsvc.executor.IPushExecutor;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
class LoopRunner implements Runnable {
    volatile long lastDelaySec;
    private final IPushExecutor mPushExecutor;
    volatile Runnable runnable;

    public LoopRunner(Runnable r3) {
        this.lastDelaySec = 15;
        this.mPushExecutor = new DefaultQueueExecutor("outline");
        this.runnable = r3;
    }

    public synchronized void onStart() {
        monitor-enter(this);
        this.mPushExecutor.execute(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void onStop() {
        monitor-enter(this);
        this.mPushExecutor.cancel(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void onUpdate(long r6) {
        monitor-enter(this);
        this.lastDelaySec = r6;     // Catch: Throwable -> L16
        this.mPushExecutor.cancel(this);     // Catch: Throwable -> L16
        if (this.lastDelaySec == (-1)) goto L13;
        long r0 = 300;
        if (this.lastDelaySec > 15) goto L9;
        r0 = 15;
    L12:
        this.lastDelaySec = r0;     // Catch: Throwable -> L16
        this.mPushExecutor.execute(this, this.lastDelaySec * 1000);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L9:
        if (this.lastDelaySec >= 300) goto L12;
        r0 = this.lastDelaySec;     // Catch: Throwable -> L16
        goto L12
    L13:
        PushLog.inst().log("LoopRunner Current Service Stop, Start On Next AppStart");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public void run() {
    L6:
        th = move-exception;
        PushLog.inst().log("LoopRunner, LoopRunner exception:" + Log.getStackTraceString(th));
        return;
    L3:
        if (this.runnable == null) goto L11;
        this.runnable.run();     // Catch: Throwable -> L6
        return;
    }
}
