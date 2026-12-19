package com.yy.base.taskexecutor.hook;

import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class g extends ThreadPoolExecutor {
    public static final RejectedExecutionHandler j = null;
    private ThreadPoolExecutor a;
    private final String b;
    private final int c;
    private final BlockingQueue<Runnable> d;
    private final int f;
    private final Object g;
    private boolean h;
    private volatile boolean i;

    static {
        j = new ThreadPoolExecutor.AbortPolicy();
    }

    public g(int r12, int r13, long r14, TimeUnit r16, BlockingQueue<Runnable> r17, String r18, String r19) {
        this(r12, r13, r14, r16, r17, Executors.defaultThreadFactory(), j, r18, r19);
    }

    public g(int r12, int r13, long r14, TimeUnit r16, BlockingQueue<Runnable> r17, ThreadFactory r18, String r19, String r20) {
        this(r12, r13, r14, r16, r17, r18, j, r19, r20);
    }

    public g(int r11, int r12, long r13, TimeUnit r15, BlockingQueue<Runnable> r16, ThreadFactory r17, RejectedExecutionHandler r18, String r19, String r20) {
        super(r11, r12, r13, r15, r16, new com.yy.base.taskexecutor.threadpool.d(r17, r19), r18);
        this.g = new Object();
        this.h = false;
        this.i = false;
        this.b = r20;
        this.f = r12;
        this.c = r11;
        this.d = r16;
        if (com.yy.base.g.f == false) goto L6;
        a(b());
        return;
    }

    public void a(boolean r1) {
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

    public synchronized boolean b() {
        monitor-enter(this);
    L57:
        th = move-exception;
        throw th;
    L4:
        if (this.i == false) goto L8;
        boolean r0 = this.h;     // Catch: Throwable -> L57
        monitor-exit(this);
        return r0;
    L8:
        Object r1 = this.g;     // Catch: Throwable -> L57
        monitor-enter(r1);     // Catch: Throwable -> L57
    L54:
        th = move-exception;
        throw th;     // Catch: Throwable -> L57
    L11:
        if (this.i == false) goto L16;
        boolean r2 = this.h;     // Catch: Throwable -> L54
        monitor-exit(r1);     // Catch: Throwable -> L54
        monitor-exit(this);
        return r2;
    L16:
        boolean r3 = false;
        if (this.a != null) goto L46;
        int r4 = this.c;     // Catch: Throwable -> L54
        if (r4 == 1) goto L21;
    L27:
        if (r4 == 0) goto L29;
    L35:
        boolean r5 = ThreadHookHelper.o(this.b);     // Catch: Throwable -> L54
        if (r5 == false) goto L45;
        boolean r6 = ThreadHookHelper.c(this.b);     // Catch: Throwable -> L54
        com.yy.base.a.l("HookThreadPoolExecutor", String.format("hook by our pool tag: %s, UseWorkPriorityPool: %s!", new Object[]{this.b, Boolean.valueOf(r6)}), new Object[0]);     // Catch: Throwable -> L54
        if (r6 == false) goto L42;
        ThreadPoolExecutor r7 = ThreadPoolManager.m().p(ExecutorTypeEnum.HIGH_EXECUTOR.getType());     // Catch: Throwable -> L54
    L40:
        this.a = r7;     // Catch: Throwable -> L54
        goto L45
    L42:
        if (ThreadHookHelper.d(this.b) == false) goto L44;
        r7 = ThreadPoolManager.m().p(ExecutorTypeEnum.LOW_EXECUTOR.getType());     // Catch: Throwable -> L54
        goto L40
    L44:
        r7 = ThreadPoolManager.m().p(ExecutorTypeEnum.NORMAL_EXECUTOR.getType());     // Catch: Throwable -> L54
    L45:
        r3 = r5;
        goto L46
    L29:
        if (this.f != Integer.MAX_VALUE) goto L35;
        if ((this.d instanceof SynchronousQueue) == false) goto L35;
        r5 = ThreadHookHelper.l(this.b);     // Catch: Throwable -> L54
        if (r5 == false) goto L45;
        com.yy.base.a.l("HookThreadPoolExecutor", String.format("hook by cached pool tag: %s!", new Object[]{this.b}), new Object[0]);     // Catch: Throwable -> L54
        r7 = ThreadPoolManager.m().p(ExecutorTypeEnum.CACHED_EXECUTOR.getType());     // Catch: Throwable -> L54
        goto L40
    L21:
        if (this.f != 1) goto L27;
        r5 = ThreadHookHelper.n(this.b);     // Catch: Throwable -> L54
        if (r5 == false) goto L45;
        com.yy.base.a.l("HookThreadPoolExecutor", String.format("hook by single pool tag: %s!", new Object[]{this.b}), new Object[0]);     // Catch: Throwable -> L54
        this.a = new com.yy.base.taskexecutor.single.b(this.b);     // Catch: Throwable -> L54
        if (ThreadHookHelper.c(this.b) == false) goto L45;
        ((com.yy.base.taskexecutor.single.b) this.a).a(true);     // Catch: Throwable -> L54
    L46:
        this.h = r3;     // Catch: Throwable -> L54
        this.i = true;     // Catch: Throwable -> L54
        monitor-exit(r1);     // Catch: Throwable -> L54
        if (this.h == true) goto L51;
        ThreadPoolManager.m().e(this, this.b);     // Catch: Throwable -> L57
    L51:
        boolean r8 = this.h;     // Catch: Throwable -> L57
        monitor-exit(this);
        return r8;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r2) {
        if (b() == false) goto L5;
        this.a.execute(r2);
        return;
    L5:
        super.execute(r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        if (b() == false) goto L7;
        return this.a.getQueue();
    L7:
        return super.getQueue();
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

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean isTerminating() {
        if (b() == false) goto L7;
        return this.a.isTerminating();
    L7:
        return super.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int prestartAllCoreThreads() {
        if (b() == false) goto L7;
        return this.a.prestartAllCoreThreads();
    L7:
        return super.prestartAllCoreThreads();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        if (b() == false) goto L7;
        return this.a.prestartCoreThread();
    L7:
        return super.prestartCoreThread();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
        if (b() == false) goto L5;
        this.a.purge();
        return;
    L5:
        super.purge();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable r2) {
        if (b() == false) goto L7;
        return this.a.remove(r2);
    L7:
        return super.remove(r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int r2) {
        if (b() == true) goto L6;
        super.setCorePoolSize(r2);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long r2, TimeUnit r4) {
        if (b() == true) goto L6;
        super.setKeepAliveTime(r2, r4);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int r2) {
        if (b() == true) goto L6;
        super.setMaximumPoolSize(r2);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler r2) {
        if (b() == true) goto L6;
        super.setRejectedExecutionHandler(r2);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory r2) {
        if (b() == true) goto L6;
        super.setThreadFactory(r2);
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (b() == false) goto L5;
        this.a.shutdown();
        return;
    L5:
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (b() == false) goto L7;
        return this.a.shutdownNow();
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2) {
        if (b() == false) goto L7;
        return this.a.submit(r2);
    L7:
        return super.submit(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable r2, T r3) {
        if (b() == false) goto L7;
        return this.a.submit(r2, r3);
    L7:
        return super.submit(r2, r3);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> r2) {
        if (b() == false) goto L7;
        return this.a.submit(r2);
    L7:
        return super.submit(r2);
    }
}
