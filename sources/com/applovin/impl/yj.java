package com.applovin.impl;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class yj implements k5 {
    private final Thread a;
    private final Object b;
    private final ArrayDeque c;
    private final ArrayDeque d;
    private final n5[] e;
    private final wg[] f;
    private int g;
    private int h;
    private n5 i;
    private m5 j;
    private boolean k;
    private boolean l;
    private int m;

    class a extends Thread {
        final /* synthetic */ yj a;

        a(yj r1, String r2) {
            this.a = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.applovin.impl.yj$a"));
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            yj.a(this.a);
        }
    }

    protected yj(n5[] r4, wg[] r5) {
        this.b = new Object();
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = r4;
        this.g = r4.length;
        int r6 = 0;
        int r0 = 0;
    L4:
        if (r0 >= this.g) goto L6;
        this.e[r0] = f();
        r0 = r0 + 1;
        goto L4
    L6:
        this.f = r5;
        this.h = r5.length;
    L8:
        if (r6 >= this.h) goto L10;
        this.f[r6] = g();
        r6 = r6 + 1;
        goto L8
    L10:
        a r7 = new a(this, "ExoPlayer:SimpleDecoder");
        this.a = r7;
        com.yy.base.taskexecutor.hook.f.h(r7, "\u200bcom.applovin.impl.yj").start();
    }

    static /* synthetic */ void a(yj r0) {
        r0.m();
    }

    private void b(n5 r4) {
        r4.b();
        n5[] r0 = this.e;
        int r1 = this.g;
        this.g = r1 + 1;
        r0[r1] = r4;
    }

    private void b(wg r4) {
        r4.b();
        wg[] r0 = this.f;
        int r1 = this.h;
        this.h = r1 + 1;
        r0[r1] = r4;
    }

    private boolean e() {
        if (this.c.isEmpty() == false) goto L5;
    L7:
        return false;
    L5:
        if (this.h <= 0) goto L7;
        return true;
    }

    private boolean h() {
        Object r0 = this.b;
        monitor-enter(r0);
    L56:
    L51:
        th = move-exception;
        throw th;
    L5:
        if (this.l == true) goto L10;
        if (e() == true) goto L10;
        this.b.wait();     // Catch: Throwable -> L51
    L10:
        if (this.l == false) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L51
        return false;
    L13:
        n5 r1 = (n5) this.c.removeFirst();     // Catch: Throwable -> L51
        wg[] r3 = this.f;     // Catch: Throwable -> L51
        int r4 = this.h - 1;     // Catch: Throwable -> L51
        this.h = r4;     // Catch: Throwable -> L51
        wg r5 = r3[r4];     // Catch: Throwable -> L51
        boolean r6 = this.k;     // Catch: Throwable -> L51
        this.k = false;     // Catch: Throwable -> L51
        monitor-exit(r0);     // Catch: Throwable -> L51
        if (r1.e() == false) goto L19;
        r5.b(4);
    L36:
        Object r7 = this.b;
        monitor-enter(r7);
    L48:
        th = move-exception;
        throw th;
    L39:
        if (this.k == false) goto L42;
    L40:
        r5.g();     // Catch: Throwable -> L48
    L45:
        b(r1);     // Catch: Throwable -> L48
        monitor-exit(r7);     // Catch: Throwable -> L48
        return true;
    L42:
        if (r5.d() == false) goto L44;
        this.m++;     // Catch: Throwable -> L48
        goto L40
    L44:
        r5.c = this.m;     // Catch: Throwable -> L48
        this.m = 0;     // Catch: Throwable -> L48
        this.d.addLast(r5);     // Catch: Throwable -> L48
        goto L45
    L19:
        if (r1.d() == false) goto L59;
        r5.b(Integer.MIN_VALUE);
    L59:
        m5 r2 = a(r1, r5, r6);     // Catch: OutOfMemoryError -> L23 Throwable -> L25
    L27:
        if (r2 == null) goto L36;
        Object r8 = this.b;
        monitor-enter(r8);
        this.j = r2;     // Catch: Throwable -> L33
        monitor-exit(r8);     // Catch: Throwable -> L33
        return false;
    L33:
        th = move-exception;
        throw th;
    L25:
        e = move-exception;
        r2 = a(e);
        goto L27
    }

    private void k() {
        if (e() == false) goto L6;
        this.b.notify();
        return;
    }

    private void l() {
        m5 r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    private void m() {
    L9:
        if (h() == true) goto L9;
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    protected abstract m5 a(n5 r1, wg r2, boolean r3);

    protected abstract m5 a(Throwable r1);

    @Override // com.applovin.impl.k5
    public void a() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.l = true;     // Catch: Throwable -> L11
        this.b.notify();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.a.join();     // Catch: InterruptedException -> L9
        return;
    L9:
        Thread.currentThread().interrupt();
        return;
    L11:
        th = move-exception;
        throw th;
    }

    protected final void a(int r5) {
        int r2 = 0;
        if (this.g != this.e.length) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        n5[] r1 = this.e;
        int r3 = r1.length;
    L7:
        if (r2 >= r3) goto L9;
        r1[r2].g(r5);
        r2 = r2 + 1;
        goto L7
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void a(n5 r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        l();     // Catch: Throwable -> L11
        if (r3 != this.i) goto L7;
        boolean r1 = true;
    L8:
        a1.a(r1);     // Catch: Throwable -> L11
        this.c.addLast(r3);     // Catch: Throwable -> L11
        k();     // Catch: Throwable -> L11
        this.i = null;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        r1 = false;
    L11:
        th = move-exception;
        throw th;
    }

    protected void a(wg r2) {
        Object r0 = this.b;
        monitor-enter(r0);
        b(r2);     // Catch: Throwable -> L7
        k();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ void a(Object r1) {
        a((n5) r1);
    }

    @Override // com.applovin.impl.k5
    public final void b() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.k = true;     // Catch: Throwable -> L16
        this.m = 0;     // Catch: Throwable -> L16
        n5 r1 = this.i;     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        b(r1);     // Catch: Throwable -> L16
        this.i = null;     // Catch: Throwable -> L16
    L9:
        if (this.c.isEmpty() == true) goto L12;
        b((n5) this.c.removeFirst());     // Catch: Throwable -> L16
    L12:
        if (this.d.isEmpty() == true) goto L14;
        ((wg) this.d.removeFirst()).g();     // Catch: Throwable -> L16
        goto L12
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object c() {
        return j();
    }

    @Override // com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object d() {
        return i();
    }

    protected abstract n5 f();

    protected abstract wg g();

    public final n5 i() {
        Object r0 = this.b;
        monitor-enter(r0);
        l();     // Catch: Throwable -> L15
        if (this.i != null) goto L7;
        boolean r1 = true;
    L8:
        a1.b(r1);     // Catch: Throwable -> L15
        int r2 = this.g;     // Catch: Throwable -> L15
        if (r2 != 0) goto L11;
        n5 r3 = null;
    L12:
        this.i = r3;     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r3;
    L11:
        n5[] r4 = this.e;     // Catch: Throwable -> L15
        int r5 = r2 - 1;     // Catch: Throwable -> L15
        this.g = r5;     // Catch: Throwable -> L15
        r3 = r4[r5];     // Catch: Throwable -> L15
        goto L12
    L7:
        r1 = false;
    L15:
        th = move-exception;
        throw th;
    }

    public final wg j() {
        Object r0 = this.b;
        monitor-enter(r0);
        l();     // Catch: Throwable -> L12
        if (this.d.isEmpty() == true) goto L7;
        wg r1 = (wg) this.d.removeFirst();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }
}
