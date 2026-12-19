package com.yy.base.taskexecutor;

import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class t extends ScheduledThreadPoolExecutor {
    private static final int a = 0;
    private static final ScheduledThreadPoolExecutor b = null;
    private static final ScheduledThreadPoolExecutor c = null;

    static {
        if (com.yy.base.utils.u.f() > 4) goto L5;
    L7:
        int r0 = 3;
    L8:
        a = r0;
        b = new t(1, "YYScheduled");
        c = new t(r0, "YYScheduled");
        return;
    L5:
        if (com.yy.base.g.c() == true) goto L7;
        r0 = 5;
        goto L8
    }

    public t(int r3, String r4) {
        super(r3, new com.yy.base.taskexecutor.threadpool.d(r4), com.yy.base.taskexecutor.hook.g.j);
        setKeepAliveTime(20, TimeUnit.SECONDS);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
        super.allowCoreThreadTimeOut(false);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r1) {
        super.execute(r1);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable r1, long r2, TimeUnit r4) {
        return super.schedule(r1, r2, r4);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable r1, long r2, long r4, TimeUnit r6) {
        return super.scheduleAtFixedRate(r1, r2, r4, r6);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable r1, long r2, long r4, TimeUnit r6) {
        return super.scheduleWithFixedDelay(r1, r2, r4, r6);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return null;
    }
}
