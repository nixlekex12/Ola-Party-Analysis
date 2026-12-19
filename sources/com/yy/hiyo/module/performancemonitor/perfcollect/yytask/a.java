package com.yy.hiyo.module.performancemonitor.perfcollect.yytask;

import android.os.Debug;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.logger.o;
import com.yy.base.taskexecutor.h;
import com.yy.base.taskexecutor.p;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class a implements h, t {
    private static o.b f;
    private p a;
    private ArrayList<f> b;
    private ArrayList<g> c;
    private boolean d;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.yytask.a$a, reason: collision with other inner class name */
    class RunnableC2143a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2143a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().p(com.yy.framework.core.e.i, this.a);
            z.i().p(com.yy.framework.core.e.j, this.a);
            z.i().p(com.yy.framework.core.e.k, this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.yytask.a$b$a, reason: collision with other inner class name */
        class RunnableC2144a implements Runnable {
            final /* synthetic */ b a;

            RunnableC2144a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.k().c("TimeOut", new Object[0]);
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.a);
            a.c(this.a, true);
            m.l("IdleExecutor", "TimeOutCheck!", new Object[0]);
            a.d(this.a, "TimeOutCheck!", new Object[0]);
            if (com.yy.base.utils.g.e() == false) goto L6;
            u.X(new RunnableC2144a(this), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ long b;
        final /* synthetic */ g c;
        final /* synthetic */ a d;

        c(a r1, Runnable r2, long r3, g r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.g.e() == false) goto L5;
            a.d(this.d, "delay Runnable executed:%s, originTask:%s, delayTime:%s!", new Object[]{this, this.a, Long.valueOf(this.b)});
        L5:
            ArrayList r0 = a.e(this.d);
            monitor-enter(r0);
            a.e(this.d).remove(this.c);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            a.f(this.d, this.a);
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.yytask.a$d$a, reason: collision with other inner class name */
        class RunnableC2145a implements Runnable {
            final /* synthetic */ d a;

            RunnableC2145a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException("Why delayRunnable " + this.a.a.a + " not run after 30000!");
            }
        }

        d(a r1, g r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = a.e(this.b);
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (a.e(this.b).contains(this.a) == true) goto L7;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L7:
            if (com.yy.base.g.t == false) goto L9;
            a.k().c("happen exception", new Object[0]);     // Catch: Throwable -> L11
            u.X(new RunnableC2145a(this), 5000);     // Catch: Throwable -> L11
            goto L9
        }
    }

    class e implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.yytask.a$e$a, reason: collision with other inner class name */
        class RunnableC2146a implements Runnable {
            final /* synthetic */ e a;

            RunnableC2146a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException("Why " + this.a.a + " not run after 30000, still in queue!");
            }
        }

        e(a r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = a.e(this.b);
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (a.g(this.b).f(this.a) == true) goto L7;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L7:
            if (com.yy.base.g.t == false) goto L9;
            a.k().c("happen exception", new Object[0]);     // Catch: Throwable -> L11
            u.X(new RunnableC2146a(this), 5000);     // Catch: Throwable -> L11
            goto L9
        }
    }

    private static class f {
        Runnable a;
        long b;
        long c;

        f(Runnable r1, long r2, long r4) {
            this.a = r1;
            this.c = r2;
            this.b = r4;
        }
    }

    private static class g {
        Runnable a;
        Runnable b;

        g(Runnable r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public a(String r4) {
        this.b = new ArrayList(10);
        this.c = new ArrayList(5);
        this.d = false;
        this.a = new p(1, r4);
        RunnableC2143a r5 = new RunnableC2143a(this);
        if (u.O() == false) goto L5;
        r5.run();
    L6:
        u.X(new b(this), 20000);
        m.l("IdleExecutor", "init!", new Object[0]);
        h("init!", new Object[0]);
        return;
    L5:
        u.W(r5);
        goto L6
    }

    static /* synthetic */ void a(a r0) {
        r0.l();
    }

    static /* synthetic */ boolean c(a r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void d(a r0, String r1, Object[] r2) {
        r0.h(r1, r2);
    }

    static /* synthetic */ ArrayList e(a r0) {
        return r0.c;
    }

    static /* synthetic */ void f(a r0, Runnable r1) {
        r0.j(r1);
    }

    static /* synthetic */ p g(a r0) {
        return r0.a;
    }

    private void h(String r2, Object... r3) {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        k().a(r2, r3);
        m.l("IdleExecutor", r2, r3);
    }

    private void j(Runnable r3) {
        this.a.execute(r3);
        if (com.yy.base.utils.g.e() == false) goto L6;
        h(" post task to executorAdapter queue:%s", new Object[]{r3.toString()});
        return;
    }

    public static o.b k() {
        o.b r0 = f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        o.b r1 = o.d("IdleExecutor", "onStart!", new Object[0]);
        f = r1;
        return r1;
    }

    private void l() {
        m.l("IdleExecutor", "handleToPostRunnables!", new Object[0]);
        h("handleToPostRunnables!", new Object[0]);
        ArrayList<f> r0 = this.b;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.b.size() <= 0) goto L11;
        Iterator<f> r1 = this.b.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        j(r1.next().a);     // Catch: Throwable -> L13
        goto L8
    L10:
        this.b.clear();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    @Override // com.yy.base.taskexecutor.h
    public void b(Runnable r5) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        h("remove task:%s!", new Object[]{r5});
    L5:
        ArrayList<g> r0 = this.c;
        monitor-enter(r0);
    L32:
        th = move-exception;
        throw th;
    L8:
        if (this.c.size() <= 0) goto L15;
        Iterator<g> r1 = this.c.iterator();     // Catch: Throwable -> L32
    L11:
        if (r1.hasNext() == false) goto L15;
        g r2 = r1.next();     // Catch: Throwable -> L32
        if (r2.a != r5) goto L11;
        this.c.remove(r2);     // Catch: Throwable -> L32
        this.a.h(r2.b);     // Catch: Throwable -> L32
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L32
        ArrayList<f> r3 = this.b;
        monitor-enter(r3);
    L29:
        th = move-exception;
        throw th;
    L19:
        if (this.b.size() <= 0) goto L26;
        Iterator<f> r4 = this.b.iterator();     // Catch: Throwable -> L29
    L22:
        if (r4.hasNext() == false) goto L26;
        f r6 = r4.next();     // Catch: Throwable -> L29
        if (r6.a != r5) goto L22;
        this.b.remove(r6);     // Catch: Throwable -> L29
    L26:
        monitor-exit(r3);     // Catch: Throwable -> L29
        this.a.h(r5);
    }

    @Override // com.yy.base.taskexecutor.h
    public void execute(Runnable r3) {
        execute(r3, 0);
    }

    @Override // com.yy.base.taskexecutor.h
    public void execute(Runnable r7, long r8) {
        i(r7, r8, 2147483647L);
    }

    public void i(Runnable r16, long r17, long r19) {
        if (com.yy.base.utils.g.e() == true) goto L7;
        if (com.yy.appbase.unifyconfig.config.opt.task.a.e() == true) goto L7;
    L8:
        u.r(r16, r17);
        return;
    L7:
        if (com.yy.base.g.d == false) goto L8;
        if (com.yy.base.utils.g.e() == false) goto L14;
        h("start execute task:%s, delayTime:%s!", new Object[]{r16, Long.valueOf(r17)});
    L14:
        if (r17 <= 0) goto L35;
        g r14 = new g(r16, null);
        c r6 = new c(this, r16, r17, r14);
        r14.b = r6;
        ArrayList<g> r3 = this.c;
        monitor-enter(r3);
        this.c.add(r14);     // Catch: Throwable -> L31
        monitor-exit(r3);     // Catch: Throwable -> L31
        u.r(r6, r17);
        if (com.yy.base.utils.g.e() == false) goto L23;
        h("start execute delay Runnable:%s, originTask:%s, delayTime:%s!", new Object[]{r6, r16, Long.valueOf(r17)});
    L23:
        if (com.yy.base.utils.g.e() == false) goto L54;
        if (l.F() == true) goto L54;
        if (Debug.isDebuggerConnected() == true) goto L54;
        if (com.yy.base.g.t == false) goto L54;
        u.X(new d(this, r14), r17 + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    L54:
        if (com.yy.base.utils.g.e() == true) goto L56;
        return;
    L56:
        if (l.F() == false) goto L58;
        return;
    L58:
        if (Debug.isDebuggerConnected() == false) goto L60;
        return;
    L60:
        if (com.yy.base.g.t == false) goto L70;
        u.X(new e(this, r16), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL + r17);
        return;
    L70:
        return;
    L31:
        th = move-exception;
        throw th;
    L35:
        if (com.yy.base.g.p == false) goto L37;
    L52:
        j(r16);
        goto L54
    L37:
        if (this.d == true) goto L52;
        if (com.yy.appbase.account.b.n() <= 0) goto L52;
        if (com.yy.base.utils.g.e() == false) goto L44;
        h("add task to RunnablesToPost:%s, delayTime:%s!", new Object[]{r16, Long.valueOf(r17)});
    L44:
        ArrayList<f> r10 = this.b;
        monitor-enter(r10);
        this.b.add(new f(r16, r17, r19));     // Catch: Throwable -> L49
        monitor-exit(r10);     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r6) {
        if (r6 == null) goto L18;
        int r0 = r6.a;
        int r1 = com.yy.framework.core.e.i;
        if (r0 == r1) goto L10;
        if (r0 == com.yy.framework.core.e.j) goto L10;
        if (r0 == com.yy.framework.core.e.k) goto L10;
        return;
    L10:
        if (com.yy.base.utils.g.e() == false) goto L13;
        h("handleNotify:%d!", new Object[]{Integer.valueOf(r6.a)});
    L13:
        if (com.yy.base.g.a() == 1) goto L15;
    L16:
        l();
        return;
    L15:
        if (r6.a != r1) goto L16;
        return;
    }
}
