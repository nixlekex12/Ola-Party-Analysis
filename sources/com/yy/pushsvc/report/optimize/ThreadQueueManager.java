package com.yy.pushsvc.report.optimize;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes10.dex */
public class ThreadQueueManager {
    private static ThreadQueueManager INSTANCE;
    private Handler mHandler;
    private HandlerThread mThread;

    static {
    }

    public ThreadQueueManager() {
    }

    public static ThreadQueueManager getInstance() {
        if (INSTANCE != null) goto L6;
        INSTANCE = new ThreadQueueManager();
    L6:
        return INSTANCE;
    }

    public synchronized void init() {
        monitor-enter(this);
        if (this.mThread != null) goto L6;
        b r0 = new b("Queue-Thread", "\u200bcom.yy.pushsvc.report.optimize.ThreadQueueManager", "com.yy.pushsvc.report.optimize.ThreadQueueManager#init");     // Catch: Throwable -> L8
        this.mThread = r0;     // Catch: Throwable -> L8
        r0.setDaemon(true);     // Catch: Throwable -> L8
        f.h(this.mThread, "\u200bcom.yy.pushsvc.report.optimize.ThreadQueueManager").start();     // Catch: Throwable -> L8
        this.mHandler = new Handler(this.mThread.getLooper());     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void post(Runnable r2) {
        this.mHandler.post(r2);     // Catch: Throwable -> L4
        return;
    }

    public void postDelayed(Runnable r2, long r3) {
        this.mHandler.postDelayed(r2, r3);     // Catch: Throwable -> L4
        return;
    }

    public void remove(Runnable r2) {
        this.mHandler.removeCallbacks(r2);     // Catch: Throwable -> L4
        return;
    }
}
