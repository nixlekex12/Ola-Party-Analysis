package com.yy.base.taskexecutor.threadpool;

import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class r extends ThreadPoolExecutor {
    private static final RejectedExecutionHandler d = null;
    private String a;
    private String b;
    private a c;

    static {
        d = new ThreadPoolExecutor.AbortPolicy();
    }

    public r(int r1, int r2, long r3, TimeUnit r5, BlockingQueue<Runnable> r6, ThreadFactory r7, RejectedExecutionHandler r8, String r9) {
        super(r1, r2, r3, r5, r6, r7, r8);
        this.b = "defaultTask";
        this.a = r9;
    }

    public void a(a r1) {
        this.c = r1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r1, Throwable r2) {
        super.afterExecute(r1, r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread r1, Runnable r2) {
        super.beforeExecute(r1, r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r3) {
        a r0 = this.c;
        if (r0 != null) goto L5;
    L6:
        super.execute(r3);
        return;
    L5:
        if (r0.a(this.a, r3) == false) goto L6;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        com.yy.base.a.q("YYThreadPoolExecutor", "shutdown", new Object[]{new RuntimeException("不允许关闭线程池")});
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        com.yy.base.a.q("YYThreadPoolExecutor", "shutdownNow", new Object[]{new RuntimeException("不允许关闭线程池")});
        return null;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r1) {
        return super.submit(r1);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable r1, T r2) {
        return super.submit(r1, r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> r1) {
        return super.submit(r1);
    }
}
