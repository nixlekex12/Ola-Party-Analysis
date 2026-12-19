package com.yy.base.taskexecutor;

import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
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
public class r extends ScheduledThreadPoolExecutor {
    private static RejectedExecutionHandler l;
    private int a;
    private int b;
    private long c;
    private TimeUnit d;
    private ThreadFactory f;
    private RejectedExecutionHandler g;
    private String h;
    private f i;
    private ArrayList<ScheduledFuture<?>> j;
    private ArrayList<WeakReference<ScheduledFuture<?>>> k;

    class a implements RejectedExecutionHandler {
        a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r1, ThreadPoolExecutor r2) {
        }
    }

    private class b implements ScheduledFuture<Object> {
        private ScheduledFuture a;
        final /* synthetic */ r b;

        public b(r r1, ScheduledFuture r2, Runnable r3) {
            this.b = r1;
            this.a = r2;
        }

        public int a(Delayed r2) {
            return this.a.compareTo(r2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean r2) {
            r.a(this.b, this);
            return this.a.cancel(r2);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Delayed r1) {
            return a(r1);
        }

        @Override // java.util.concurrent.Future
        public Object get() throws ExecutionException, InterruptedException {
            return this.a.get();
        }

        @Override // java.util.concurrent.Future
        public Object get(long r2, TimeUnit r4) throws ExecutionException, InterruptedException, TimeoutException {
            return this.a.get(r2, r4);
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit r3) {
            return this.a.getDelay(r3);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.a.isDone();
        }
    }

    static {
        l = new a();
    }

    public r(int r3, int r4, long r5, TimeUnit r7, ThreadFactory r8, RejectedExecutionHandler r9, String r10) {
        super(1, new com.yy.base.taskexecutor.a("YYScheduledTask-"));
        this.a = 0;
        this.b = 1;
        this.c = 0;
        this.j = new ArrayList(12);
        this.k = new ArrayList(12);
        this.a = r3;
        this.b = r4;
        this.d = r7;
        this.c = r5;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    public r(int r10, ThreadFactory r11, RejectedExecutionHandler r12, String r13) {
        this(r10, Integer.MAX_VALUE, 10, TimeUnit.MILLISECONDS, r11, r12, r13);
    }

    static /* bridge */ /* synthetic */ void a(r r0, b r1) {
        r0.d(r1);
    }

    private void b() {
        ArrayList<ScheduledFuture<?>> r0 = this.j;
        monitor-enter(r0);
        Iterator<ScheduledFuture<?>> r1 = this.j.iterator();     // Catch: Throwable -> L41
    L6:
        if (r1.hasNext() == false) goto L16;
        r1.next().cancel(false);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (com.yy.base.g.f == true) goto L15;
        com.yy.base.a.d("YYProxyScheduledThreadPoolExecutor", th);     // Catch: Throwable -> L41
        goto L6
    L15:
        throw new RuntimeException(th);     // Catch: Throwable -> L41
    L16:
        this.j.clear();     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        ArrayList<WeakReference<ScheduledFuture<?>>> r2 = this.k;
        monitor-enter(r2);
        Iterator<WeakReference<ScheduledFuture<?>>> r3 = this.k.iterator();     // Catch: Throwable -> L38
    L22:
        if (r3.hasNext() == false) goto L35;
        ScheduledFuture<?> r4 = r3.next().get();     // Catch: Throwable -> L38
        if (r4 == null) goto L22;
    L29:
        th = move-exception;
        if (com.yy.base.g.f == true) goto L34;
        com.yy.base.a.d("YYProxyScheduledThreadPoolExecutor", th);     // Catch: Throwable -> L38
        goto L22
    L34:
        throw new RuntimeException(th);     // Catch: Throwable -> L38
    L26:
        if (r4.isDone() == true) goto L22;
        r4.cancel(false);     // Catch: Throwable -> L29
    L35:
        this.k.clear();     // Catch: Throwable -> L38
        monitor-exit(r2);     // Catch: Throwable -> L38
        return;
    L38:
        th = move-exception;
        throw th;
    L41:
        th = move-exception;
        throw th;
    }

    private ScheduledThreadPoolExecutor c() {
        String r0 = this.h;
        if (r0 == null) goto L11;
        if (ThreadHookHelper.d(r0) == false) goto L11;
        ThreadPoolExecutor r1 = ThreadPoolManager.m().p(ExecutorTypeEnum.LOW_SCHEDULE.getType());
        if ((r1 instanceof ScheduledThreadPoolExecutor) == false) goto L11;
        com.yy.base.a.l("YYProxyScheduledThreadPoolExecutor", "use low priority scheduled tag: %s", new Object[]{this.h});
        return (ScheduledThreadPoolExecutor) r1;
    L11:
        return u.I();
    }

    private void d(b r3) {
        ArrayList<ScheduledFuture<?>> r0 = this.j;
        monitor-enter(r0);
        this.j.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean r1) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public boolean awaitTermination(long r1, TimeUnit r3) throws InterruptedException {
        return true;
    }

    public void e(f r1) {
        this.i = r1;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable r2) {
        f r0 = this.i;
        if (r0 != null) goto L5;
    L6:
        c().execute(r2);
        return;
    L5:
        if (r0.a(r2) == false) goto L6;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2) throws InterruptedException {
        return c().invokeAll(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> r2, long r3, TimeUnit r5) throws InterruptedException {
        return c().invokeAll(r2, r3, r5);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable r4, long r5, TimeUnit r7) {
        ScheduledFuture<?> r6 = c().schedule(r4, r5, r7);
        if (r5 > 0) goto L5;
        return r6;
    L5:
        ArrayList<WeakReference<ScheduledFuture<?>>> r8 = this.k;
        monitor-enter(r8);
        this.k.add(new WeakReference(r6));     // Catch: Throwable -> L10
        monitor-exit(r8);     // Catch: Throwable -> L10
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Callable r4, long r5, TimeUnit r7) {
        ScheduledFuture<?> r6 = c().schedule(r4, r5, r7);
        if (r5 > 0) goto L5;
        return r6;
    L5:
        ArrayList<WeakReference<ScheduledFuture<?>>> r8 = this.k;
        monitor-enter(r8);
        this.k.add(new WeakReference(r6));     // Catch: Throwable -> L10
        monitor-exit(r8);     // Catch: Throwable -> L10
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable r8, long r9, long r11, TimeUnit r13) {
        b r10 = new b(this, c().scheduleAtFixedRate(r8, r9, r11, r13), r8);
        ArrayList<ScheduledFuture<?>> r12 = this.j;
        monitor-enter(r12);
        this.j.add(r10);     // Catch: Throwable -> L7
        monitor-exit(r12);     // Catch: Throwable -> L7
        return r10;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable r8, long r9, long r11, TimeUnit r13) {
        b r10 = new b(this, c().scheduleWithFixedDelay(r8, r9, r11, r13), r8);
        ArrayList<ScheduledFuture<?>> r12 = this.j;
        monitor-enter(r12);
        this.j.add(r10);     // Catch: Throwable -> L7
        monitor-exit(r12);     // Catch: Throwable -> L7
        return r10;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        b();
        super.shutdown();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        b();
        return new ArrayList(0);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2) {
        return c().submit(r2);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable r2, Object r3) {
        return c().submit(r2, r3);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Callable r2) {
        return c().submit(r2);
    }
}
