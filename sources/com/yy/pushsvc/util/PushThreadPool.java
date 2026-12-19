package com.yy.pushsvc.util;

import com.yy.pushsvc.executor.DefaultMainExecutor;
import com.yy.pushsvc.executor.DefaultQueueExecutor;
import com.yy.pushsvc.executor.IPushExecutor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes10.dex */
public class PushThreadPool {
    private static volatile IPushExecutor sMainExecutor;
    private static volatile IPushExecutor sPushStatExecutor;
    private static volatile PushThreadPool sPushThreadPool;
    private final ExecutorService mExecutorService;
    private final IPushExecutor mQueueExecutor;

    private PushThreadPool() {
        this.mExecutorService = com.yy.base.taskexecutor.hook.a.d(5, "\u200bcom.yy.pushsvc.util.PushThreadPool", "com.yy.pushsvc.util.PushThreadPool#<init>");
        this.mQueueExecutor = new DefaultQueueExecutor("internal");
    }

    public static IPushExecutor getMainExecutor() {
        if (sMainExecutor != null) goto L15;
        monitor-enter(PushThreadPool.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sMainExecutor != null) goto L9;
        sMainExecutor = new DefaultMainExecutor();     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushThreadPool.class);     // Catch: Throwable -> L11
    L15:
        return sMainExecutor;
    }

    public static PushThreadPool getPool() {
        if (sPushThreadPool != null) goto L15;
        monitor-enter(PushThreadPool.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sPushThreadPool != null) goto L9;
        sPushThreadPool = new PushThreadPool();     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushThreadPool.class);     // Catch: Throwable -> L11
    L15:
        return sPushThreadPool;
    }

    public static IPushExecutor statExecutor() {
        if (sPushStatExecutor != null) goto L15;
        monitor-enter(PushThreadPool.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (sPushStatExecutor != null) goto L9;
        sPushStatExecutor = new DefaultQueueExecutor("stat");     // Catch: Throwable -> L11
    L9:
        monitor-exit(PushThreadPool.class);     // Catch: Throwable -> L11
    L15:
        return sPushStatExecutor;
    }

    public void cancelQueue(Runnable r2) {
        this.mQueueExecutor.cancel(r2);
    }

    public void execute(Runnable r2) {
        this.mExecutorService.execute(r2);
    }

    public void executeQueue(Runnable r2) {
        this.mQueueExecutor.execute(r2);
    }

    public void executeQueue(Runnable r2, long r3) {
        this.mQueueExecutor.execute(r2, r3);
    }
}
