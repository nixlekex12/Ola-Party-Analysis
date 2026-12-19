package com.yy.base.taskexecutor.single;

import com.yy.base.g;
import com.yy.base.taskexecutor.f;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.t;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class a extends ScheduledThreadPoolExecutor {
    private static final ScheduledThreadPoolExecutor i = null;
    private static boolean j;
    private static RejectedExecutionHandler k;
    private ThreadFactory a;
    private RejectedExecutionHandler b;
    private String c;
    private j d;
    private f f;
    private ArrayList<ScheduledFuture<?>> g;
    private ArrayList<WeakReference<ScheduledFuture<?>>> h;

    /* JADX INFO: renamed from: com.yy.base.taskexecutor.single.a$a, reason: collision with other inner class name */
    class RejectedExecutionHandlerC0836a implements RejectedExecutionHandler {
        RejectedExecutionHandlerC0836a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r1, ThreadPoolExecutor r2) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ a b;

        b(a r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j r0 = a.a(this.b);
            if (r0 == null) goto L6;
            r0.execute(this.a, 0);
            return;
        }
    }

    class c implements Callable {
        final /* synthetic */ Callable a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.single.a$c$a, reason: collision with other inner class name */
        class RunnableC0837a implements Runnable {
            final /* synthetic */ c a;

            RunnableC0837a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.call();     // Catch: Exception -> L4
                return;
            L4:
                e = move-exception;
                com.yy.base.a.d("YYProxySingleScheduled", e);
            }
        }

        c(a r1, Callable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            j r0 = a.a(this.b);
            if (r0 == null) goto L6;
            r0.execute(new RunnableC0837a(this), 0);
        L6:
            return new Object();
        }
    }

    static {
        i = new t(1, "YYProxySingleScheduleOne");
        j = true;
        k = new RejectedExecutionHandlerC0836a();
    }

    public a(String r2) {
        this(null, r2);
    }

    public a(ThreadFactory r2, String r3) {
        this(r2, null, r3);
    }

    public a(ThreadFactory r5, RejectedExecutionHandler r6, String r7) {
        StringBuilder r1 = new StringBuilder();
        r1.append("YYProxySingleScheduled-");
        if (r7 != null) goto L5;
        String r3 = "";
    L6:
        r1.append(r3);
        super(1, new com.yy.base.taskexecutor.a(r1.toString()));
        this.c = "";
        this.g = new ArrayList(12);
        this.h = new ArrayList(12);
        this.a = r5;
        this.b = r6;
        if (r7 != null) goto L9;
        r7 = "";
    L9:
        this.c = r7;
        this.d = u.k();
        return;
    L5:
        r3 = r7;
        goto L6
    }

    static /* bridge */ /* synthetic */ j a(a r0) {
        return r0.d;
    }

    private Runnable b(Runnable r2) {
        return new b(this, r2);
    }

    private Callable c(Callable r2) {
        return new c(this, r2);
    }

    private ScheduledThreadPoolExecutor d() {
        return i;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r4, TimeUnit r6) throws InterruptedException {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, awaitTermination!", new Object[]{this.c});
        return super.awaitTermination(r4, r6);
    }

    public void e(f r1) {
        this.f = r1;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r4) {
        f r0 = this.f;
        if (r0 != null) goto L5;
    L6:
        j r1 = this.d;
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
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, invokeAll1!", new Object[]{this.c});
        return super.invokeAll(r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r4, long r5, TimeUnit r7) throws InterruptedException {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, invokeAll2!", new Object[]{this.c});
        return super.invokeAll(r4, r5, r7);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r4) throws ExecutionException, InterruptedException {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, invokeAny1!", new Object[]{this.c});
        return (T) super.invokeAny(r4);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> r4, long r5, TimeUnit r7) throws ExecutionException, InterruptedException, TimeoutException {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, invokeAny2!", new Object[]{this.c});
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

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable r2, long r3, TimeUnit r5) {
        return d().schedule(b(r2), r3, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Callable r2, long r3, TimeUnit r5) {
        return d().schedule(c(r2), r3, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable r8, long r9, long r11, TimeUnit r13) {
        return d().scheduleAtFixedRate(b(r8), r9, r11, r13);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable r8, long r9, long r11, TimeUnit r13) {
        return d().scheduleWithFixedDelay(b(r8), r9, r11, r13);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, shutdown!", new Object[]{this.c});
        j r0 = this.d;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        this.d = null;
        super.shutdown();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, shutdown!", new Object[]{this.c});
        if (this.d == null) goto L7;
        super.shutdown();
        ArrayList<Runnable> r0 = this.d.c();
        this.d = null;
        return r0;
    L7:
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r4) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, submit3 task:%s!", new Object[]{this.c, r4});
    L6:
        return super.submit(r4);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable r4, T r5) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, submit2 task:%s!", new Object[]{this.c, r4});
    L6:
        return super.submit(r4, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> r4) {
        if (g.f == false) goto L6;
        com.yy.base.a.l("YYProxySingleScheduled", "tag:%s, submit task:%s!", new Object[]{this.c, r4});
    L6:
        return super.submit(r4);
    }
}
