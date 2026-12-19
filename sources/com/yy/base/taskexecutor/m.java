package com.yy.base.taskexecutor;

import android.view.animation.Animation;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class m implements i, com.yy.base.memoryrecycle.views.g.a {
    private i.a a;
    private Runnable b;
    private int c;
    private boolean d;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;
    private WeakReference<com.yy.base.memoryrecycle.views.g> k;
    private j l;
    private Runnable m;
    private String n;
    private String o;

    class a implements Runnable {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.h(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.f(this.a) == true) goto L5;
            return;
        L5:
            if (m.e(this.a) == null) goto L9;
            m.e(this.a).onPause();
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.f(this.a) == true) goto L5;
            return;
        L5:
            if (m.e(this.a) == null) goto L9;
            m.e(this.a).onPause();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.f(this.a) == false) goto L5;
            return;
        L5:
            if (m.g(this.a) == false) goto L7;
            return;
        L7:
            if (m.e(this.a) == null) goto L12;
            m.e(this.a).onResume();
            return;
        }
    }

    class e implements Runnable {
        final /* synthetic */ m a;

        e(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.f(this.a) == false) goto L5;
            return;
        L5:
            if (m.g(this.a) == false) goto L7;
            return;
        L7:
            if (m.e(this.a) == null) goto L12;
            m.e(this.a).onResume();
            return;
        }
    }

    public m(Runnable r2, int r3, boolean r4) {
        this.f = Integer.MAX_VALUE;
        this.o = "";
        this.b = r2;
        this.c = r3;
        this.d = r4;
        n(r3);
    }

    static /* bridge */ /* synthetic */ i.a e(m r0) {
        return r0.a;
    }

    static /* bridge */ /* synthetic */ boolean f(m r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ boolean g(m r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ void h(m r0) {
        r0.i();
    }

    private synchronized void i() {
        monitor-enter(this);
        this.i = false;     // Catch: Throwable -> L54
        if (this.g == false) goto L7;
    L51:
        k("executeCommand return, by isPaused:%b, isStoped:%b", new Object[]{Boolean.valueOf(this.h), Boolean.valueOf(this.g)});     // Catch: Throwable -> L54
        monitor-exit(this);
        return;
    L7:
        if (this.h == true) goto L51;
        WeakReference<com.yy.base.memoryrecycle.views.g> r1 = this.k;     // Catch: Throwable -> L54
        if (r1 != null) goto L11;
    L13:
        int r2 = this.j;     // Catch: Throwable -> L54
        if (r2 < this.f) goto L18;
        k("executeCommand return, by curTimes:%d, maxTimes:%d!", new Object[]{Integer.valueOf(r2), Integer.valueOf(this.f)});     // Catch: Throwable -> L54
        monitor-exit(this);
        return;
    L18:
        WeakReference<com.yy.base.memoryrecycle.views.g> r3 = this.k;     // Catch: Throwable -> L54
        if (r3 == null) goto L33;
        com.yy.base.memoryrecycle.views.g r4 = r3.get();     // Catch: Throwable -> L54
        if (r4 == null) goto L33;
        if (r4.isWindowInVisible() == false) goto L25;
    L26:
        k("executeCommand return, by recycleView isAttachToWindow:%b", new Object[]{Boolean.valueOf(r4.isAttachToWindow())});     // Catch: Throwable -> L54
        int r0 = this.c;     // Catch: Throwable -> L54
        if (r0 > 0) goto L29;
    L31:
        monitor-exit(this);
        return;
    L29:
        if (this.j >= this.f) goto L31;
        j(r0);     // Catch: Throwable -> L54
        goto L31
    L25:
        if (r4.isAttachToWindow() == false) goto L26;
    L33:
        i.a r5 = this.a;     // Catch: Throwable -> L54
        if (r5 == null) goto L36;
        r5.a();     // Catch: Throwable -> L54
    L36:
        this.b.run();     // Catch: Throwable -> L54
        int r6 = this.j + 1;     // Catch: Throwable -> L54
        this.j = r6;     // Catch: Throwable -> L54
        k("executeCommand once, curTimes:%d!", new Object[]{Integer.valueOf(r6)});     // Catch: Throwable -> L54
        i.a r7 = this.a;     // Catch: Throwable -> L54
        if (r7 == null) goto L39;
        r7.b(this.j);     // Catch: Throwable -> L54
    L39:
        i.a r8 = this.a;     // Catch: Throwable -> L54
        if (r8 == null) goto L44;
        int r9 = this.j;     // Catch: Throwable -> L54
        if (r9 != this.f) goto L44;
        r8.c(r9);     // Catch: Throwable -> L54
    L44:
        int r10 = this.c;     // Catch: Throwable -> L54
        if (r10 > 0) goto L47;
    L49:
        monitor-exit(this);
        return;
    L47:
        if (this.j >= this.f) goto L49;
        j(r10);     // Catch: Throwable -> L54
        goto L49
    L11:
        if (r1.get() != null) goto L13;
    L54:
        th = move-exception;
        throw th;
    }

    private synchronized void j(int r5) {
        monitor-enter(this);
    L31:
        th = move-exception;
        throw th;
    L4:
        if (this.i == false) goto L9;
        k("executeOnce return by isExecuting!", new Object[0]);     // Catch: Throwable -> L31
        monitor-exit(this);
        return;
    L9:
        this.i = true;     // Catch: Throwable -> L31
        Runnable r0 = this.m;     // Catch: Throwable -> L31
        if (r0 != null) goto L13;
        this.m = new a(this);     // Catch: Throwable -> L31
    L19:
        if (this.d == false) goto L26;
        if (u.O() == false) goto L24;
        if (r5 != 0) goto L24;
        this.m.run();     // Catch: Throwable -> L31
    L29:
        monitor-exit(this);
        return;
    L24:
        u.X(this.m, r5);     // Catch: Throwable -> L31
        goto L29
    L26:
        if (this.l != null) goto L28;
        this.l = u.k();     // Catch: Throwable -> L31
    L28:
        this.l.execute(this.m, r5);     // Catch: Throwable -> L31
        goto L29
    L13:
        if (this.d == false) goto L15;
        u.Y(r0);     // Catch: Throwable -> L31
        goto L19
    L15:
        j r1 = this.l;     // Catch: Throwable -> L31
        if (r1 == null) goto L19;
        r1.a(r0);     // Catch: Throwable -> L31
        goto L19
    }

    private void k(String r3, Object... r4) {
        if (com.yy.base.g.f == true) goto L6;
        return;
    L6:
        if (this.n == null) goto L8;
    L12:
        com.yy.base.a.l(this.n, r3, r4);
        return;
    L8:
        if (p1.E(this.o) == false) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("PollExecutor_");
        String r1 = this.b.toString();
    L11:
        r0.append(r1);
        this.n = r0.toString();
        goto L12
    L10:
        r0 = new StringBuilder();
        r0.append("PollExecutor_");
        r1 = this.o;
        goto L11
    }

    private synchronized void l(boolean r7) {
        monitor-enter(this);
        k("pause byStop:%b, isPaused:%b, isStoped:%b", new Object[]{Boolean.valueOf(r7), Boolean.valueOf(this.h), Boolean.valueOf(this.g)});     // Catch: Throwable -> L41
        if (r7 == false) goto L6;
    L11:
        k("paused!", new Object[0]);     // Catch: Throwable -> L41
        this.i = false;     // Catch: Throwable -> L41
        if (r7 == true) goto L14;
        this.h = true;     // Catch: Throwable -> L41
    L15:
        Runnable r8 = this.m;     // Catch: Throwable -> L41
        if (r8 == null) goto L24;
        if (this.d == false) goto L20;
        u.Y(r8);     // Catch: Throwable -> L41
        goto L24
    L20:
        j r0 = this.l;     // Catch: Throwable -> L41
        if (r0 == null) goto L24;
        r0.a(r8);     // Catch: Throwable -> L41
    L24:
        if (this.h == true) goto L26;
    L39:
        monitor-exit(this);
        return;
    L26:
        if (this.a == null) goto L39;
        if (this.m == null) goto L39;
        if (this.d == false) goto L36;
        if (u.O() == false) goto L34;
        this.a.onPause();     // Catch: Throwable -> L41
        goto L39
    L34:
        u.W(new b(this));     // Catch: Throwable -> L41
        goto L39
    L36:
        if (this.l != null) goto L38;
        this.l = u.k();     // Catch: Throwable -> L41
    L38:
        this.l.execute(new c(this), 0);     // Catch: Throwable -> L41
        goto L39
    L14:
        this.h = false;     // Catch: Throwable -> L41
        goto L15
    L6:
        if (this.h == false) goto L8;
    L9:
        monitor-exit(this);
        return;
    L8:
        if (this.g == false) goto L11;
    L41:
        th = move-exception;
        throw th;
    }

    private synchronized void m(boolean r6) {
        monitor-enter(this);
        k("resume byStart:%b, isPaused:%b, isStoped:%b", new Object[]{Boolean.valueOf(r6), Boolean.valueOf(this.h), Boolean.valueOf(this.g)});     // Catch: Throwable -> L34
        if (r6 == false) goto L6;
    L11:
        k("resumed!", new Object[0]);     // Catch: Throwable -> L34
        this.h = false;     // Catch: Throwable -> L34
        int r7 = this.c;     // Catch: Throwable -> L34
        if (r7 <= 0) goto L17;
        if (this.j >= this.f) goto L17;
        j(r7);     // Catch: Throwable -> L34
    L17:
        if (this.h == false) goto L19;
    L32:
        monitor-exit(this);
        return;
    L19:
        if (this.a == null) goto L32;
        if (this.m == null) goto L32;
        if (this.d == false) goto L29;
        if (u.O() == false) goto L27;
        this.a.onPause();     // Catch: Throwable -> L34
        goto L32
    L27:
        u.W(new d(this));     // Catch: Throwable -> L34
        goto L32
    L29:
        if (this.l != null) goto L31;
        this.l = u.k();     // Catch: Throwable -> L34
    L31:
        this.l.execute(new e(this), 0);     // Catch: Throwable -> L34
        goto L32
    L6:
        if (this.h == true) goto L8;
    L9:
        monitor-exit(this);
        return;
    L8:
        if (this.g == false) goto L11;
    L34:
        th = move-exception;
        throw th;
    }

    private void n(int r3) {
        if (com.yy.base.g.f == false) goto L10;
        if (r3 <= 0) goto L9;
        if (r3 > 100) goto L11;
        com.yy.base.a.q("Watch out: 请确认PoolTime 为" + r3 + " 这么小是否合理？\n", new RuntimeException("").toString(), new Object[0]);
        return;
    L11:
        return;
    L9:
        throw new RuntimeException("why pool millTime <= 0!");
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void a(int r4) {
        monitor-enter(this);
        if (r4 <= 0) goto L15;
    L9:
        this.f = r4;     // Catch: Throwable -> L12
        k("setMaxPollTimes:%d!", new Object[]{Integer.valueOf(r4)});     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L15:
    L12:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.g.f == false) goto L9;
        throw new RuntimeException("why max pool times <= 0!");     // Catch: Throwable -> L12
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void b(int r4) {
        monitor-enter(this);
        n(r4);     // Catch: Throwable -> L6
        this.c = r4;     // Catch: Throwable -> L6
        k("updatePoolTime poolMillTime:%d!", new Object[]{Integer.valueOf(r4)});     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void c(com.yy.base.memoryrecycle.views.g r4) {
        monitor-enter(this);
        k("bindLifecycle:%s!", new Object[]{r4});     // Catch: Throwable -> L16
        if (r4 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        WeakReference<com.yy.base.memoryrecycle.views.g> r0 = this.k;     // Catch: Throwable -> L16
        if (r0 == null) goto L10;
        com.yy.base.memoryrecycle.views.g r1 = r0.get();     // Catch: Throwable -> L16
    L11:
        if (r1 == null) goto L13;
        r1.removeListener(this);     // Catch: Throwable -> L16
    L13:
        this.k = new WeakReference(r4);     // Catch: Throwable -> L16
        r4.addListener(this);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L10:
        r1 = null;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void d(i.a r4) {
        monitor-enter(this);
        this.a = r4;     // Catch: Throwable -> L6
        k("setCallback:%s!", new Object[]{r4});     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(com.yy.base.memoryrecycle.views.g r1) {
        l(false);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(com.yy.base.memoryrecycle.views.g r1) {
        m(false);
    }

    @Override // com.yy.base.taskexecutor.i
    public void setTag(String r3) {
        if (p1.G(r3) == false) goto L6;
        this.o = r3;
        this.n = "PollExecutor_" + r3;
        return;
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void start() {
        monitor-enter(this);
        k("start poolMillTime:%d, runInMainThread:%b!", new Object[]{Integer.valueOf(this.c), Boolean.valueOf(this.d)});     // Catch: Throwable -> L6
        this.g = false;     // Catch: Throwable -> L6
        m(true);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.taskexecutor.i
    public synchronized void stop() {
        monitor-enter(this);
        k("stop!", new Object[0]);     // Catch: Throwable -> L6
        this.g = true;     // Catch: Throwable -> L6
        l(true);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
