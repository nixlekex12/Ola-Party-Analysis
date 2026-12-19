package com.yy.yylite.hiido;

import com.yy.base.g;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.utils.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class a implements com.yy.mobile.perf.taskexecutor.c {
    private static int g;
    private AtomicInteger a;
    private final ArrayList<b> b;
    private final HashMap<Runnable, b> c;
    private ScheduledThreadPoolExecutor d;
    private boolean e;
    private final boolean f;

    /* JADX INFO: renamed from: com.yy.yylite.hiido.a$a, reason: collision with other inner class name */
    private static class C2734a implements com.yy.mobile.perf.taskexecutor.a {
        private j a;

        C2734a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.mobile.perf.taskexecutor.b
        public void execute(Runnable r2, long r3) {
            this.a.execute(r2, r3);
        }
    }

    private class b implements Runnable {
        public Runnable a;
        public Runnable b;
        public long c;
        public int d;
        final /* synthetic */ a f;

        b(a r1, Runnable r2, Runnable r3, long r4, int r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.f, this);     // Catch: Throwable -> L19
            Runnable r3 = this.a;     // Catch: Throwable -> L19
            if (r3 == null) goto L6;
            r3.run();     // Catch: Throwable -> L19
        L6:
            a.d(this.f, this);     // Catch: Throwable -> L19
            if (g.f == true) goto L9;
            return;
        L9:
            if (this.a == null) goto L26;
            a r4 = this.f;     // Catch: Throwable -> L19
            monitor-enter(r4);     // Catch: Throwable -> L19
            com.yy.base.a.b("HiidoExecutor", "onTaskFinished: %s, RunnableToPost: %s", new Object[]{this.a.getClass().getName(), Integer.valueOf(a.b(this.f).size())});     // Catch: Throwable -> L15
            monitor-exit(r4);     // Catch: Throwable -> L15
        L27:
            return;
        L15:
            th = move-exception;
            throw th;     // Catch: Throwable -> L19
        L26:
            return;
        L19:
            th = move-exception;
            a.d(this.f, this);
            com.yy.base.a.c("HiidoExecutor", "onTaskFinished: %s, error: %s", new Object[]{this.a, th});
            throw th;
        }

        public String toString() {
            return "HiidoRunnable{mRunnable=" + this.a + '}';
        }
    }

    static {
        if (u.f() < 4) goto L5;
        int r0 = 8;
    L6:
        g = r0;
        return;
    L5:
        r0 = 6;
        goto L6
    }

    public a(boolean r3) {
        this.a = new AtomicInteger(0);
        this.b = new ArrayList(0);
        this.c = new HashMap();
        this.e = false;
        this.f = r3;
    }

    static /* bridge */ /* synthetic */ ArrayList b(a r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ void c(a r0, b r1) {
        r0.h(r1);
    }

    static /* bridge */ /* synthetic */ void d(a r0, b r1) {
        r0.i(r1);
    }

    private void f() {
        ArrayList<b> r0 = this.b;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.b.size() > 0) goto L7;
    L10:
        b r1 = null;
    L11:
        b r3 = r1;
        monitor-exit(r0);     // Catch: Throwable -> L16
        if (r3 == null) goto L21;
        j(r3, r3.b, r3.c, r3.d);
        return;
    L21:
        return;
    L7:
        if (this.a.get() >= g) goto L9;
        this.a.incrementAndGet();     // Catch: Throwable -> L16
        r1 = this.b.get(0);     // Catch: Throwable -> L16
        this.b.remove(0);     // Catch: Throwable -> L16
        goto L11
    L9:
        com.yy.base.a.b("HiidoExecutor", "executeNext fail, tasks is over max", new Object[0]);     // Catch: Throwable -> L16
        goto L10
    }

    private ScheduledThreadPoolExecutor g() {
        if (this.f == true) goto L6;
        return null;
    L6:
        ScheduledThreadPoolExecutor r0 = this.d;
        if (r0 == null) goto L9;
    L29:
        return r0;
    L9:
        if (this.e == true) goto L29;
        monitor-enter(this);
        ScheduledThreadPoolExecutor r1 = this.d;     // Catch: Throwable -> L26
        if (r1 == null) goto L15;
    L24:
        monitor-exit(this);     // Catch: Throwable -> L26
        return r1;
    L15:
        if (this.e == true) goto L24;
        ThreadPoolExecutor r2 = ThreadPoolManager.m().p(ExecutorTypeEnum.LOW_SCHEDULE.getType());     // Catch: Throwable -> L26
        if ((r2 instanceof ScheduledThreadPoolExecutor) == false) goto L20;
        this.d = (ScheduledThreadPoolExecutor) r2;     // Catch: Throwable -> L26
    L20:
        this.e = true;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return this.d;
    L26:
        th = move-exception;
        throw th;
    }

    private void h(b r5) {
        if (r5.c <= 0) goto L6;
        com.yy.base.a.b("HiidoExecutor", "onTaskBegin tasks: %d", new Object[]{Integer.valueOf(this.a.get())});
        this.a.incrementAndGet();
        return;
    }

    private void i(b r3) {
        this.a.decrementAndGet();
        if (r3 == null) goto L12;
        HashMap<Runnable, b> r0 = this.c;
        monitor-enter(r0);
        this.c.remove(r3.a);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L12:
        f();
    }

    private void j(b r2, Runnable r3, long r4, int r6) {
        if (this.f == false) goto L12;
        if (r3 != null) goto L12;
        if (r6 > 10) goto L12;
        ScheduledThreadPoolExecutor r5 = g();
        if (r5 == null) goto L11;
        r5.schedule(r2, r4, TimeUnit.MILLISECONDS);
        return;
    L11:
        r3 = null;
    L12:
        com.yy.base.taskexecutor.u.v(r2, r3, r4, r6);
    }

    @Override // com.yy.mobile.perf.taskexecutor.c
    public com.yy.mobile.perf.taskexecutor.a a() {
        return new C2734a(com.yy.base.taskexecutor.u.n(this.f, true));
    }

    public void e(Runnable r13, Runnable r14, long r15, int r17) {
        if (r13 != null) goto L6;
        return;
    L6:
        if (r15 <= 0) goto L16;
        com.yy.base.a.b("HiidoExecutor", "execute task: %s, delay: %d", new Object[]{r13.getClass().getName(), Long.valueOf(r15)});
        b r9 = new b(this, r13, r14, r15, r17);
        HashMap<Runnable, b> r1 = this.c;
        monitor-enter(r1);
        this.c.put(r13, r9);     // Catch: Throwable -> L13
        monitor-exit(r1);     // Catch: Throwable -> L13
        j(r9, r14, r15, r17);
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        ArrayList<b> r10 = this.b;
        monitor-enter(r10);
        this.b.add(new b(this, r13, r14, r15, r17));     // Catch: Throwable -> L22
        monitor-exit(r10);     // Catch: Throwable -> L22
        f();
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mobile.perf.taskexecutor.b
    public void execute(Runnable r7, long r8) {
        e(r7, null, r8, 10);
    }
}
