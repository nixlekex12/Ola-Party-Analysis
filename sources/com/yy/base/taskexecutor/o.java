package com.yy.base.taskexecutor;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
class o implements j {
    private ArrayList<Runnable> a;
    private c b;
    private c c;
    private boolean d;
    private boolean e;
    private boolean f;
    private long g;
    private boolean h;
    private ThreadPoolExecutor i;

    class a extends com.yy.base.taskexecutor.b {
        final /* synthetic */ o p;

        a(o r1) {
            this.p = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            o r0 = this.p;
            monitor-enter(r0);
        L15:
            th = move-exception;
            throw th;
        L5:
            if (o.e(this.p).h() > 0) goto L7;
        L9:
            Runnable r1 = null;
        L10:
            Runnable r3 = r1;
            monitor-exit(r0);     // Catch: Throwable -> L15
            if (r3 == null) goto L20;
            this.p.n(r3, this.b, 0, this.c);
            return;
        L20:
            return;
        L7:
            if (o.e(this.p).g(this.a) == null) goto L9;
            r1 = this.a;     // Catch: Throwable -> L15
            goto L10
        }
    }

    class b extends com.yy.base.taskexecutor.b {
        final /* synthetic */ o p;

        class a implements Runnable {
            final /* synthetic */ Throwable a;
            final /* synthetic */ b b;

            a(b r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(u.J(this.a), this.a);
            }
        }

        b(o r1) {
            this.p = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            o r0 = this.p;
            monitor-enter(r0);
        L48:
            th = move-exception;
            throw th;
        L5:
            if (o.g(this.p).size() <= 0) goto L8;
            o.g(this.p).remove(this.a);     // Catch: Throwable -> L48
        L8:
            if (o.f(this.p).h() <= 0) goto L11;
            o.f(this.p).f(this);     // Catch: Throwable -> L48
        L11:
            if (o.g(this.p).size() <= 0) goto L14;
            o.g(this.p).remove(this.a);     // Catch: Throwable -> L48
        L14:
            if (o.f(this.p).h() <= 0) goto L18;
            o.f(this.p).g(this.a);     // Catch: Throwable -> L48
            if (o.f(this.p).h() != 0) goto L18;
            o.i(this.p, 0);     // Catch: Throwable -> L48
        L18:
            monitor-exit(r0);     // Catch: Throwable -> L48
        L28:
            th = move-exception;
        L34:
            th = move-exception;
            com.yy.base.a.d("YYTaskExecutor error:", th);
            Log.e("YYTaskExecutor error:", th.toString());
        L36:
            o r1 = this.p;
            monitor-enter(r1);
            o.j(this.p, false);     // Catch: Throwable -> L45
            monitor-exit(r1);     // Catch: Throwable -> L45
            if (this.b == null) goto L43;
            u.F().post(this.b);
        L43:
            o.k(this.p, this.a);
            return;
        L45:
            th = move-exception;
            throw th;
        L30:
            if (com.yy.base.g.f == false) goto L32;
            u.F().post(new a(this, th));     // Catch: Throwable -> L34
        L32:
            u.R(th, this);     // Catch: Throwable -> L34
            com.yy.base.a.d("YYTaskExecutor error:", th);     // Catch: Throwable -> L34
            Log.e("YYTaskExecutor error:", th.toString());     // Catch: Throwable -> L34
            goto L36
        L20:
            if (o.h(this.p) == true) goto L22;
        L26:
            this.a.run();     // Catch: Throwable -> L28
        L51:
            goto L36
        L22:
            if (u.u == null) goto L26;
            if (com.yy.base.g.f == false) goto L26;
            this.h = SystemClock.uptimeMillis();     // Catch: Throwable -> L28
            u.u.e(this, o.d(this.p));     // Catch: Throwable -> L28
            this.a.run();     // Catch: Throwable -> L28
            u.u.d(this, o.d(this.p));     // Catch: Throwable -> L28
            goto L51
        }
    }

    public o(ThreadPoolExecutor r3) {
        this.a = new ArrayList();
        this.b = new c();
        this.c = new c();
        this.d = false;
        this.e = false;
        this.g = 0;
        this.h = true;
        this.f = u.o();
        this.i = r3;
    }

    public o(ThreadPoolExecutor r3, boolean r4, boolean r5) {
        this.a = new ArrayList();
        this.b = new c();
        this.c = new c();
        this.d = false;
        this.e = false;
        this.g = 0;
        this.h = true;
        this.f = u.o();
        this.e = r4;
        this.h = r5;
        this.i = r3;
    }

    static /* bridge */ /* synthetic */ ThreadPoolExecutor d(o r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ c e(o r0) {
        return r0.c;
    }

    static /* bridge */ /* synthetic */ c f(o r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ ArrayList g(o r0) {
        return r0.a;
    }

    static /* bridge */ /* synthetic */ boolean h(o r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ void i(o r0, long r1) {
        r0.g = r1;
    }

    static /* bridge */ /* synthetic */ void j(o r0, boolean r1) {
        r0.d = r1;
    }

    static /* bridge */ /* synthetic */ void k(o r0, Runnable r1) {
        r0.o(r1);
    }

    private void l(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.b r0 = null;
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.c.h() <= 0) goto L9;
        r0 = this.c.g(r3);     // Catch: Throwable -> L16
    L9:
        monitor-exit(this);     // Catch: Throwable -> L16
        if (r0 != null) goto L12;
        return;
    L12:
        if (this.f == true) goto L14;
        u.B().removeCallbacks(r0);
        return;
    L14:
        u.Y(r0);
    }

    private void o(@Nullable Runnable r6) {
        monitor-enter(this);
    L39:
        th = move-exception;
        throw th;
    L4:
        if (this.d == false) goto L21;
        if (u.u != null) goto L8;
    L18:
        monitor-exit(this);     // Catch: Throwable -> L39
        return;
    L8:
        if (this.g <= 0) goto L18;
        if (this.a.size() <= 0) goto L18;
        if (this.h == false) goto L18;
        if (com.yy.base.g.f == true) goto L18;
        if ((SystemClock.uptimeMillis() - this.g) <= 100000) goto L18;
        u.u.b(r6, (int) (SystemClock.uptimeMillis() - this.g), 3);     // Catch: Throwable -> L39
        goto L18
    L21:
        if (this.a.size() > 0) goto L23;
    L27:
        com.yy.base.taskexecutor.b r7 = null;
    L28:
        monitor-exit(this);     // Catch: Throwable -> L39
        if (r7 != null) goto L31;
        return;
    L31:
        if (this.e == false) goto L34;
        long r1 = r7.i;
        int r3 = u.a;
    L33:
        u.v(r7, null, r1, r3);
        return;
    L34:
        ThreadPoolExecutor r2 = this.i;
        if (r2 == null) goto L37;
        r2.execute(r7);
        return;
    L37:
        r1 = r7.i;
        r3 = r7.c;
        goto L33
    L23:
        if (this.b.h() <= 0) goto L27;
        r7 = this.b.b(this.a.get(0));     // Catch: Throwable -> L39
        this.d = true;     // Catch: Throwable -> L39
        if (u.u == null) goto L28;
        this.g = SystemClock.uptimeMillis();     // Catch: Throwable -> L39
        goto L28
    }

    @Override // com.yy.base.taskexecutor.l
    public void a(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        l(r3);
        com.yy.base.taskexecutor.b r0 = null;
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.a.size() <= 0) goto L10;
        this.a.remove(r3);     // Catch: Throwable -> L16
    L10:
        if (this.b.h() <= 0) goto L12;
        r0 = this.b.g(r3);     // Catch: Throwable -> L16
    L12:
        monitor-exit(this);     // Catch: Throwable -> L16
        if (r0 == null) goto L21;
        u.Z(r0);
        return;
    }

    @Override // com.yy.base.taskexecutor.l
    public void b(Runnable r7, Runnable r8, long r9) {
        n(r7, r8, r9, 10);
    }

    @Override // com.yy.base.taskexecutor.j
    public ArrayList<Runnable> c() {
        monitor-enter(this);
        ArrayList<Runnable> r0 = new ArrayList(this.a.size());     // Catch: Throwable -> L14
        if (this.a.size() <= 0) goto L7;
        r0.addAll(this.a);     // Catch: Throwable -> L14
        this.a.clear();     // Catch: Throwable -> L14
    L7:
        if (this.b.h() <= 0) goto L10;
        this.b.e();     // Catch: Throwable -> L14
    L10:
        if (this.c.h() <= 0) goto L12;
        this.c.e();     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return r0;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.taskexecutor.l
    public /* synthetic */ void execute(Runnable r1) {
        k.a(this, r1);
    }

    @Override // com.yy.base.taskexecutor.l
    public void execute(Runnable r2, long r3) {
        m(r2, r3, 10);
    }

    public void m(Runnable r7, long r8, int r10) {
        n(r7, null, r8, r10);
    }

    public void n(Runnable r5, Runnable r6, long r7, int r9) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r7 <= 0) goto L18;
        l(r5);
        a r10 = new a(this);
        monitor-enter(this);
        r10.a = r5;     // Catch: Throwable -> L15
        r10.b = r6;     // Catch: Throwable -> L15
        this.c.d(r5, r10);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        r10.j = false;
        if (this.f == true) goto L13;
        u.B().postDelayed(r10, r7);
        return;
    L13:
        u.X(r10, r7);
        return;
    L15:
        th = move-exception;
        throw th;
    L18:
        b r0 = new b(this);
        r0.a = r5;
        r0.b = r6;
        r0.i = r7;
        r0.c = r9;
        r0.j = false;
        r0.g = SystemClock.uptimeMillis() + r7;
        l(r5);
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L21:
        if (this.a.size() <= 0) goto L23;
        this.a.remove(r5);     // Catch: Throwable -> L27
    L23:
        this.a.add(r5);     // Catch: Throwable -> L27
        this.b.d(r5, r0);     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
        o(null);
    }
}
