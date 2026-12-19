package com.yy.base.taskexecutor;

import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class s extends ThreadPoolExecutor {
    private static RejectedExecutionHandler j;
    private int a;
    private int b;
    private long c;
    private TimeUnit d;
    private ThreadFactory f;
    private RejectedExecutionHandler g;
    private p h;
    private f i;

    class a implements RejectedExecutionHandler {
        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r1, ThreadPoolExecutor r2) {
        }
    }

    static {
        j = new a();
    }

    public s(int r10, int r11, long r12, TimeUnit r14, BlockingQueue<Runnable> r15, String r16) {
        this(r10, r11, r12, r14, r15, new com.yy.base.taskexecutor.threadpool.d(r16), r16);
    }

    public s(int r11, int r12, long r13, TimeUnit r15, BlockingQueue<Runnable> r16, ThreadFactory r17, String r18) {
        this(r11, r12, r13, r15, r16, r17, j, r18);
    }

    public s(int r1, int r2, long r3, TimeUnit r5, BlockingQueue<Runnable> r6, ThreadFactory r7, RejectedExecutionHandler r8, String r9) {
        super(r1, r2, r3, r5, r6, r7, r8);
        this.a = r1;
        this.b = r2;
        this.d = r5;
        this.c = r3;
        this.f = this.f;
        this.g = r8;
        int r4 = u.c;
        if (r2 <= (r4 / 2)) goto L6;
        this.b = r4 / 2;
    L6:
        if (this.b > 0) goto L9;
        r2 = 2;
    L9:
        this.h = new p(r2, r9);
    }

    public s(int r2, String r3) {
        this(r2, new com.yy.base.taskexecutor.threadpool.d(r3), r3);
    }

    public s(int r9, ThreadFactory r10, String r11) {
        this(r9, Integer.MAX_VALUE, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), r11);
    }

    public void a(f r1) {
        this.i = r1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
        super.allowCoreThreadTimeOut(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean allowsCoreThreadTimeOut() {
        return super.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r1, TimeUnit r3) throws InterruptedException {
        return super.awaitTermination(r1, r3);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r2) {
        f r0 = this.i;
        if (r0 != null) goto L5;
    L6:
        this.h.execute(r2);
        return;
    L5:
        if (r0.a(r2) == false) goto L6;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public BlockingQueue<Runnable> getQueue() {
        return super.getQueue();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return super.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return super.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean isTerminating() {
        return super.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public int prestartAllCoreThreads() {
        return 1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean prestartCoreThread() {
        return true;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void purge() {
        super.purge();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public boolean remove(Runnable r2) {
        return this.h.h(r2);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int r1) {
        this.a = r1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long r1, TimeUnit r3) {
        this.c = r1;
        this.d = r3;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setMaximumPoolSize(int r1) {
        this.b = r1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setRejectedExecutionHandler(RejectedExecutionHandler r1) {
        super.setRejectedExecutionHandler(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory r1) {
        super.setThreadFactory(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (isShutdown() == true) goto L5;
        super.shutdown();
    L5:
        this.h.i();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.h.i();
    }
}
