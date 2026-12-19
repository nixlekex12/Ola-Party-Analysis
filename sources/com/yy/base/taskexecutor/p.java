package com.yy.base.taskexecutor;

import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class p implements Executor {
    private static int h;
    private AtomicInteger a;
    private ArrayList<a> b;
    private ArrayList<a> c;
    private int d;
    private String f;
    private boolean g;

    public class a implements Runnable {
        private Runnable a;
        private int b;
        final /* synthetic */ p c;

        public a(p r1, Runnable r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        static /* bridge */ /* synthetic */ Runnable a(a r0) {
            return r0.a;
        }

        public int b() {
            return this.b;
        }

        public Runnable c() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable r1 = this.a;     // Catch: Throwable -> L19
            if (r1 == null) goto L6;
            r1.run();     // Catch: Throwable -> L19
        L6:
            p.c(this.c, this);     // Catch: Throwable -> L19
            if (com.yy.base.g.f == true) goto L9;
            return;
        L9:
            if (this.a == null) goto L26;
            p r2 = this.c;     // Catch: Throwable -> L19
            monitor-enter(r2);     // Catch: Throwable -> L19
            com.yy.base.a.l(p.b(this.c), "onTaskFinished:" + this.a + "  RunnablesToPost" + p.a(this.c).size(), new Object[0]);     // Catch: Throwable -> L15
            monitor-exit(r2);     // Catch: Throwable -> L15
        L27:
            return;
        L15:
            th = move-exception;
            throw th;     // Catch: Throwable -> L19
        L26:
            return;
        L19:
            th = move-exception;
            p.c(this.c, this);
            com.yy.base.a.l(p.b(this.c), "onTaskFinished:" + this.a + " error:" + th, new Object[0]);
            throw th;
        }

        public String toString() {
            return "ProtoRunnable{mRunnable=" + this.a + ", priority=" + this.b + '}';
        }
    }

    static {
        if (com.yy.base.utils.u.f() < 4) goto L5;
        int r0 = 8;
    L6:
        h = r0;
        return;
    L5:
        r0 = 5;
        goto L6
    }

    public p(int r4, String r5) {
        this.a = new AtomicInteger(0);
        this.b = new ArrayList(5);
        this.c = new ArrayList(10);
        this.g = false;
        this.d = r4;
        this.f = r5;
        if (r4 > 0) goto L6;
        this.d = h;
    L6:
        if (p1.E(r5) == false) goto L9;
        this.f = "SdkNormalExecutorAdapter";
        return;
    }

    static /* bridge */ /* synthetic */ ArrayList a(p r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ String b(p r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ void c(p r0, a r1) {
        r0.g(r1);
    }

    private void e() {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() > 0) goto L6;
    L10:
        a r0 = null;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L18
        if (r0 != null) goto L14;
        return;
    L14:
        if (r0.b() == (-1)) goto L16;
        u.s(r0, 0, r0.b());
        return;
    L16:
        u.q(r0);
        return;
    L6:
        if (this.a.get() >= this.d) goto L10;
        r0 = this.b.get(0);     // Catch: Throwable -> L18
        this.b.remove(0);     // Catch: Throwable -> L18
        this.c.add(r0);     // Catch: Throwable -> L18
        if (r0 == null) goto L11;
        this.a.incrementAndGet();     // Catch: Throwable -> L18
        goto L11
    }

    private void g(a r2) {
        this.a.decrementAndGet();
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.c.size() <= 0) goto L7;
        this.c.remove(r2);     // Catch: Throwable -> L10
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        e();
    }

    public void d(Runnable r3, int r4) {
        monitor-enter(this);
        this.b.add(new a(this, r3, r4));     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        e();
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        if (this.g == false) goto L5;
        int r0 = u.a;
    L6:
        d(r2, r0);
        return;
    L5:
        r0 = -1;
        goto L6
    }

    public boolean f(Runnable r3) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() <= 0) goto L13;
        Iterator<a> r0 = this.b.iterator();     // Catch: Throwable -> L16
    L7:
        if (r0.hasNext() == false) goto L13;
        if (a.a(r0.next()) != r3) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L16
        return true;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L16
        return false;
    }

    public boolean h(Runnable r5) {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() <= 0) goto L11;
        Iterator<a> r0 = this.b.iterator();     // Catch: Throwable -> L28
    L7:
        if (r0.hasNext() == false) goto L11;
        a r1 = r0.next();     // Catch: Throwable -> L28
        if (a.a(r1) != r5) goto L7;
        this.b.remove(r1);     // Catch: Throwable -> L28
    L12:
        if (r1 == null) goto L14;
    L23:
        monitor-exit(this);     // Catch: Throwable -> L28
        if (r1 != null) goto L39;
        return false;
    L39:
        return true;
    L14:
        if (this.c.size() <= 0) goto L21;
        Iterator<a> r2 = this.c.iterator();     // Catch: Throwable -> L28
    L17:
        if (r2.hasNext() == false) goto L21;
        a r3 = r2.next();     // Catch: Throwable -> L28
        if (a.a(r3) != r5) goto L17;
        this.c.remove(r3);     // Catch: Throwable -> L28
        r1 = r3;
    L21:
        if (r1 == null) goto L23;
        u.Z(r1);     // Catch: Throwable -> L28
    L11:
        r1 = null;
        goto L12
    }

    public ArrayList<Runnable> i() {
        ArrayList<Runnable> r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.b.size() <= 0) goto L8;
        r0.addAll(this.b);     // Catch: Throwable -> L16
        this.b.clear();     // Catch: Throwable -> L16
    L8:
        if (this.c.size() <= 0) goto L10;
        r1.addAll(this.c);     // Catch: Throwable -> L16
        this.c.clear();     // Catch: Throwable -> L16
    L10:
        monitor-exit(this);     // Catch: Throwable -> L16
        Iterator r2 = r1.iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        u.Z((Runnable) r2.next());
        goto L13
    L15:
        return r0;
    }
}
