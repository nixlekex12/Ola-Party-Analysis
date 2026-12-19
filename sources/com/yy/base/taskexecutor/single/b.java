package com.yy.base.taskexecutor.single;

import com.yy.base.g;
import com.yy.base.taskexecutor.f;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.threadpool.d;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class b extends ThreadPoolExecutor {
    private static RejectedExecutionHandler f;
    private String a;
    private ThreadFactory b;
    private j c;
    private f d;

    class a implements RejectedExecutionHandler {
        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r1, ThreadPoolExecutor r2) {
        }
    }

    static {
        f = new a();
    }

    public b(String r4) {
        this(new d("YYProxySingleThread" + r4), r4);
    }

    public b(ThreadFactory r10, String r11) {
        super(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), r10, f);
        this.b = r10;
        this.a = r11;
        this.c = u.k();
    }

    public void a(boolean r1) {
        this.c = u.l(r1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r4, TimeUnit r6) throws InterruptedException {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, awaitTermination!", new Object[]{this.a});
        return super.awaitTermination(r4, r6);
    }

    public void b(f r1) {
        this.d = r1;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r4) {
        f r0 = this.d;
        if (r0 != null) goto L5;
    L6:
        j r1 = this.c;
        if (r1 == null) goto L11;
        r1.execute(r4, 0);
        return;
    L11:
        return;
    L5:
        if (r0.a(r4) == false) goto L6;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r4) throws InterruptedException {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, invokeAll1!", new Object[]{this.a});
        return super.invokeAll(r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r4, long r5, TimeUnit r7) throws InterruptedException {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, invokeAll2!", new Object[]{this.a});
        return super.invokeAll(r4, r5, r7);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r4) throws ExecutionException, InterruptedException {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, invokeAny1!", new Object[]{this.a});
        return (T) super.invokeAny(r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r4, long r5, TimeUnit r7) throws ExecutionException, InterruptedException, TimeoutException {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, invokeAny2!", new Object[]{this.a});
        return (T) super.invokeAny(r4, r5, r7);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return super.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return super.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, shutdown!", new Object[]{this.a});
        j r0 = this.c;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        this.c = null;
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, shutdown!", new Object[]{this.a});
        if (this.c == null) goto L7;
        super.shutdown();
        ArrayList<Runnable> r0 = this.c.c();
        this.c = null;
        return r0;
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r4) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, submit3 task:%s!", new Object[]{this.a, r4});
    L6:
        return super.submit(r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable r4, T r5) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, submit2 task:%s!", new Object[]{this.a, r4});
    L6:
        return super.submit(r4, r5);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> r4) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleThread", "tag:%s, submit task:%s!", new Object[]{this.a, r4});
    L6:
        return super.submit(r4);
    }
}
