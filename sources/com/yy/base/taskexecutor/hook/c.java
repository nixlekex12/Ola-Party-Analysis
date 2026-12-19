package com.yy.base.taskexecutor.hook;

import com.yy.base.taskexecutor.r;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class c extends ScheduledThreadPoolExecutor {
    private ScheduledThreadPoolExecutor a;
    private final String b;
    private ThreadFactory c;
    private RejectedExecutionHandler d;
    private final int f;
    private final Object g;
    private boolean h;
    private volatile boolean i;

    public c(int r7, String r8, String r9) {
        this(r7, Executors.defaultThreadFactory(), g.j, r8, r9);
    }

    public c(int r7, ThreadFactory r8, String r9, String r10) {
        this(r7, r8, g.j, r9, r10);
    }

    public c(int r1, ThreadFactory r2, RejectedExecutionHandler r3, String r4, String r5) {
        super(r1, r2, r3);
        this.g = new Object();
        this.h = false;
        this.i = false;
        this.b = r5;
        this.f = r1;
        this.c = r2;
        this.d = r3;
        if (com.yy.base.g.f == false) goto L6;
        a(b());
        return;
    }

    private void a(boolean r1) {
    }

    private boolean b() {
        if (this.i == true) goto L5;
        Object r0 = this.g;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L9:
        if (this.i == false) goto L13;
        boolean r1 = this.h;     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r1;
    L13:
        boolean r2 = ThreadHookHelper.o(this.b);     // Catch: Throwable -> L25
        if (r2 == true) goto L16;
    L18:
        this.h = r2;     // Catch: Throwable -> L25
        this.i = true;     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        if (this.h == true) goto L24;
        ThreadPoolManager.m().e(this, this.b);
    L24:
        return this.h;
    L16:
        if (this.a != null) goto L18;
        this.a = new r(this.f, this.c, this.d, this.b);     // Catch: Throwable -> L25
        goto L18
    L5:
        return this.h;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean allowsCoreThreadTimeOut() {
        if (b() == false) goto L7;
        return this.a.allowsCoreThreadTimeOut();
    L7:
        return super.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r2, TimeUnit r4) throws InterruptedException {
        if (b() == false) goto L7;
        return this.a.awaitTermination(r2, r4);
    L7:
        return super.awaitTermination(r2, r4);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r2) {
        if (b() == false) goto L5;
        this.a.execute(r2);
        return;
    L5:
        super.execute(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2) throws InterruptedException {
        if (b() == false) goto L7;
        return this.a.invokeAll(r2);
    L7:
        return super.invokeAll(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2, long r3, TimeUnit r5) throws InterruptedException {
        if (b() == false) goto L7;
        return this.a.invokeAll(r2, r3, r5);
    L7:
        return super.invokeAll(r2, r3, r5);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r2) throws InterruptedException, ExecutionException {
        if (b() == false) goto L7;
        return (T) this.a.invokeAny(r2);
    L7:
        return (T) super.invokeAny(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r2, long r3, TimeUnit r5) throws InterruptedException, ExecutionException, TimeoutException {
        if (b() == false) goto L7;
        return (T) this.a.invokeAny(r2, r3, r5);
    L7:
        return (T) super.invokeAny(r2, r3, r5);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        if (b() == false) goto L7;
        return this.a.isShutdown();
    L7:
        return super.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        if (b() == false) goto L7;
        return this.a.isTerminated();
    L7:
        return super.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable r2, long r3, TimeUnit r5) {
        if (b() == false) goto L7;
        return this.a.schedule(r2, r3, r5);
    L7:
        return super.schedule(r2, r3, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> r2, long r3, TimeUnit r5) {
        if (b() == false) goto L7;
        return this.a.schedule(r2, r3, r5);
    L7:
        return super.schedule(r2, r3, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable r9, long r10, long r12, TimeUnit r14) {
        if (b() == false) goto L7;
        return this.a.scheduleAtFixedRate(r9, r10, r12, r14);
    L7:
        return super.scheduleAtFixedRate(r9, r10, r12, r14);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable r9, long r10, long r12, TimeUnit r14) {
        if (b() == false) goto L7;
        return this.a.scheduleWithFixedDelay(r9, r10, r12, r14);
    L7:
        return super.scheduleWithFixedDelay(r9, r10, r12, r14);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (b() == false) goto L5;
        this.a.shutdown();
        return;
    L5:
        super.shutdown();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (b() == false) goto L7;
        return this.a.shutdownNow();
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2) {
        if (b() == false) goto L7;
        return this.a.submit(r2);
    L7:
        return super.submit(r2);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2, Object r3) {
        if (b() == false) goto L7;
        return this.a.submit(r2, r3);
    L7:
        return super.submit(r2, r3);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Callable r2) {
        if (b() == false) goto L7;
        return this.a.submit(r2);
    L7:
        return super.submit(r2);
    }
}
