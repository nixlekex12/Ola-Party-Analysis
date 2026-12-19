package com.yy.base.taskexecutor;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public class d implements g {
    private volatile long a;
    private Runnable b;
    private volatile long c;
    private volatile Runnable d;
    private long e;
    private boolean f;
    private j g;
    private int h;
    private boolean i;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.c(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ d b;

        b(d r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
        }
    }

    public d(long r2, boolean r4) {
        this(r2, r4, null);
    }

    public d(long r4, boolean r6, j r7) {
        this.a = -1;
        this.e = r4;
        this.f = r6;
        if (r4 <= 0) goto L13;
        this.g = r7;
        if (u.o() == true) goto L9;
        if (r6 == true) goto L9;
        boolean r5 = false;
    L10:
        this.i = r5;
        return;
    L9:
        r5 = true;
        goto L10
    L13:
        throw new RuntimeException("频率限制的时间必须大于0");
    }

    static /* bridge */ /* synthetic */ void c(d r0) {
        r0.d();
    }

    private synchronized void d() {
        monitor-enter(this);
        this.a = SystemClock.uptimeMillis();     // Catch: Throwable -> L15
        if (this.d == null) goto L13;
        Runnable r0 = this.d;     // Catch: Throwable -> L15
        if (this.f == false) goto L9;
        u.W(new b(this, r0));     // Catch: Throwable -> L15
    L12:
        this.d = null;     // Catch: Throwable -> L15
        goto L13
    L9:
        if (this.g != null) goto L11;
        this.g = u.k();     // Catch: Throwable -> L15
    L11:
        this.g.execute(r0, 0);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private synchronized void e(long r4) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.e == r4) goto L6;
        this.e = r4;     // Catch: Throwable -> L15
    L6:
        Runnable r5 = this.b;     // Catch: Throwable -> L15
        if (r5 != null) goto L9;
    L12:
        d();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L9:
        if (this.i == false) goto L11;
        u.Y(r5);     // Catch: Throwable -> L15
        goto L12
    L11:
        u.B().removeCallbacks(this.b);     // Catch: Throwable -> L15
        goto L12
    }

    @Override // com.yy.base.taskexecutor.g
    public void a() {
        Runnable r0 = this.b;
        if (r0 != null) goto L5;
    L8:
        this.d = null;
        return;
    L5:
        if (this.i == false) goto L7;
        u.Y(r0);
        goto L8
    L7:
        u.B().removeCallbacks(this.b);
        goto L8
    }

    @Override // com.yy.base.taskexecutor.g
    public void b(long r4) {
        if (this.e == r4) goto L6;
        e(r4);
        return;
    }

    @Override // com.yy.base.utils.bridge.a
    public synchronized void execute(Runnable r10) {
        monitor-enter(this);
        if (r10 != null) goto L55;
        monitor-exit(this);
        return;
    L55:
        this.d = r10;     // Catch: Throwable -> L52
        long r0 = this.e;     // Catch: Throwable -> L52
        if (r0 > 0) goto L11;
        d();     // Catch: Throwable -> L52
        monitor-exit(this);
        return;
    L11:
        long r4 = SystemClock.uptimeMillis();     // Catch: Throwable -> L52
        long r6 = r4 - this.a;     // Catch: Throwable -> L52
        if (r4 > 0) goto L14;
    L29:
        this.c = 0;     // Catch: Throwable -> L52
        r0 = 0;
    L30:
        Runnable r5 = this.b;     // Catch: Throwable -> L52
        if (r5 != null) goto L33;
        this.b = new a(this);     // Catch: Throwable -> L52
    L38:
        if (r0 <= 0) goto L47;
        int r2 = this.h + 1;     // Catch: Throwable -> L52
        this.h = r2;     // Catch: Throwable -> L52
        if (com.yy.base.g.f == false) goto L43;
        com.yy.base.a.l("FrequencyLimitExecutor", "discard num: %d, delayTime: %d, task: %s", new Object[]{Integer.valueOf(r2), Long.valueOf(r0), r10});     // Catch: Throwable -> L52
    L43:
        if (this.i == false) goto L45;
        u.X(this.b, r0);     // Catch: Throwable -> L52
    L50:
        monitor-exit(this);
        return;
    L45:
        u.B().postDelayed(this.b, r0);     // Catch: Throwable -> L52
        goto L50
    L47:
        if (com.yy.base.g.f == false) goto L49;
        com.yy.base.a.l("FrequencyLimitExecutor", "execute discard num: %d, task: %s", new Object[]{Integer.valueOf(this.h), r10});     // Catch: Throwable -> L52
    L49:
        d();     // Catch: Throwable -> L52
        goto L50
    L33:
        if (this.i == false) goto L35;
        u.Y(r5);     // Catch: Throwable -> L52
        goto L38
    L35:
        u.B().removeCallbacks(this.b);     // Catch: Throwable -> L52
        goto L38
    L14:
        if (this.a <= 0) goto L29;
        if (r6 < 0) goto L29;
        if (r6 >= r0) goto L29;
        if (r6 <= 0) goto L21;
        long r7 = r0 - r6;     // Catch: Throwable -> L52
    L25:
        if (r7 > r0) goto L28;
        r0 = r7;
    L28:
        this.c = r0;     // Catch: Throwable -> L52
        goto L30
    L21:
        if (r6 != 0) goto L23;
        r7 = r0;
        goto L25
    L23:
        r7 = 0;
    L52:
        th = move-exception;
        throw th;
    }
}
