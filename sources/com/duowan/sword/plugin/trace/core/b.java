package com.duowan.sword.plugin.trace.core;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.trace.config.TraceConfig;
import com.duowan.sword.plugin.trace.listeners.g;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b implements Runnable {
    private static final b u = null;
    private volatile boolean a;
    private long[] b;
    private final HashSet<g> c;
    private volatile long d;
    private boolean f;
    private TraceConfig g;
    private Object h;
    private Object[] i;
    private Method j;
    private Method k;
    private Method l;
    private Choreographer m;
    private Object n;
    private long o;
    private int[] p;
    private boolean[] q;
    private long[] r;
    private boolean s;
    private long[] t;

    class a extends com.duowan.sword.plugin.trace.core.a.b {
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
        }

        @Override // com.duowan.sword.plugin.trace.core.a.b
        public void a() {
            super.a();
            b.c(this.b);
        }

        @Override // com.duowan.sword.plugin.trace.core.a.b
        public void b() {
            super.b();
            b.b(this.b);
        }

        @Override // com.duowan.sword.plugin.trace.core.a.b
        public boolean c() {
            return b.a(this.b);
        }
    }

    /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.core.b$b, reason: collision with other inner class name */
    class C0308b extends g {
        final /* synthetic */ TraceConfig b;
        final /* synthetic */ b c;

        C0308b(b r1, TraceConfig r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.duowan.sword.plugin.trace.listeners.g
        public void c(String r8, long r9, long r11, boolean r13, long r14, long r16, long r18, long r20) {
            if (this.b.isDebug() == false) goto L6;
            s.a("UIThreadMonitor", "focusedActivity[%s] frame cost:%sms isVsyncFrame=%s intendedFrameTimeNs=%s [%s|%s|%s]ns", new Object[]{r8, Long.valueOf((r11 - r9) / 1000000), Boolean.valueOf(r13), Long.valueOf(r14), Long.valueOf(r16), Long.valueOf(r18), Long.valueOf(r20)});
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.e(this.a, 0);
            b.d(this.a, 1);
        }
    }

    class d implements Runnable {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.e(this.a, 1);
            b.d(this.a, 2);
        }
    }

    static {
        u = new b();
    }

    public b() {
        this.b = new long[4];
        this.c = new HashSet();
        this.d = 0;
        this.f = false;
        this.o = 16666666;
        this.p = new int[3];
        this.q = new boolean[3];
        this.r = new long[3];
        this.s = false;
        this.t = null;
    }

    static /* bridge */ /* synthetic */ boolean a(b r0) {
        return r0.a;
    }

    static /* bridge */ /* synthetic */ void b(b r0) {
        r0.h();
    }

    static /* bridge */ /* synthetic */ void c(b r0) {
        r0.i();
    }

    static /* bridge */ /* synthetic */ void d(b r0, int r1) {
        r0.l(r1);
    }

    static /* bridge */ /* synthetic */ void e(b r0, int r1) {
        r0.m(r1);
    }

    private synchronized void f(int r11, Runnable r12, boolean r13) {
        monitor-enter(this);
    L39:
        th = move-exception;
        throw th;
    L4:
        if (this.q[r11] == false) goto L9;
        s.i("UIThreadMonitor", "[addFrameCallback] this type %s callback has exist! isAddHeader:%s", new Object[]{Integer.valueOf(r11), Boolean.valueOf(r13)});     // Catch: Throwable -> L39
        monitor-exit(this);
        return;
    L9:
        if (this.a == true) goto L42;
        if (r11 != 0) goto L42;
        s.i("UIThreadMonitor", "[addFrameCallback] UIThreadMonitor is not alive!", new Object[0]);     // Catch: Throwable -> L39
        monitor-exit(this);
        return;
    L42:
        Object r0 = this.h;     // Catch: Exception -> L35 Throwable -> L39
        monitor-enter(r0);     // Catch: Exception -> L35 Throwable -> L39
        if (r11 == 0) goto L23;
        if (r11 == 1) goto L22;
        if (r11 == 2) goto L21;
        Method r5 = null;
    L24:
        if (r5 == null) goto L30;
        Object r6 = this.i[r11];     // Catch: Throwable -> L32
        Object[] r7 = new Object[3];     // Catch: Throwable -> L32
        if (r13 == true) goto L28;
        long r8 = SystemClock.uptimeMillis();     // Catch: Throwable -> L32
    L29:
        r7[0] = Long.valueOf(r8);     // Catch: Throwable -> L32
        r7[1] = r12;     // Catch: Throwable -> L32
        r7[2] = null;     // Catch: Throwable -> L32
        r5.invoke(r6, r7);     // Catch: Throwable -> L32
        this.q[r11] = true;     // Catch: Throwable -> L32
        goto L30
    L28:
        r8 = -1;
    L30:
        monitor-exit(r0);     // Catch: Throwable -> L32
    L37:
        monitor-exit(this);
        return;
    L21:
        r5 = this.j;     // Catch: Throwable -> L32
        goto L24
    L22:
        r5 = this.l;     // Catch: Throwable -> L32
        goto L24
    L23:
        r5 = this.k;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;     // Catch: Exception -> L35 Throwable -> L39
    L35:
        e = move-exception;
        s.b("UIThreadMonitor", e.toString(), new Object[0]);     // Catch: Throwable -> L39
        goto L37
    }

    private void h() {
        long[] r0 = this.b;
        long r1 = System.nanoTime();
        r0[0] = r1;
        this.d = r1;
        this.b[2] = SystemClock.currentThreadTimeMillis();
        if (this.g.isAppMethodBeatEnable() == false) goto L5;
        AppMethodBeat.i(1048574);
    L5:
        HashSet<g> r2 = this.c;
        monitor-enter(r2);
        Iterator<g> r3 = this.c.iterator();     // Catch: Throwable -> L18
    L9:
        if (r3.hasNext() == false) goto L13;
        g r5 = r3.next();     // Catch: Throwable -> L18
        if (r5.d() == true) goto L9;
        long[] r4 = this.b;     // Catch: Throwable -> L18
        r5.a(r4[0], r4[2], this.d);     // Catch: Throwable -> L18
        goto L9
    L13:
        monitor-exit(r2);     // Catch: Throwable -> L18
        if (this.g.isDebug() == false) goto L28;
        s.a("UIThreadMonitor", "[dispatchBegin#run] inner cost:%sns", new Object[]{Long.valueOf(System.nanoTime() - this.d)});
        return;
    L28:
        return;
    L18:
        th = move-exception;
        throw th;
    }

    private void i() {
        if (this.g.isDebug() == false) goto L5;
        long r2 = System.nanoTime();
    L6:
        char r4 = 2;
        char r6 = 1;
        if (this.g.isFPSEnable() == false) goto L37;
        long r14 = this.d;
        if (this.f == false) goto L11;
        k(this.d);
        long r22 = o(r14);
    L12:
        long r24 = System.nanoTime();
        HashSet<g> r13 = this.c;
        monitor-enter(r13);
        Iterator<g> r0 = this.c.iterator();     // Catch: Throwable -> L31
    L15:
        if (r0.hasNext() == false) goto L29;
        g r7 = r0.next();     // Catch: Throwable -> L31
        if (r7.d() == true) goto L20;
    L26:
        HashSet<g> r27 = r13;
    L27:
        r13 = r27;
        r14 = r14;
        goto L15
    L20:
        if (AppMethodBeat.isVisibleSceneValid() == false) goto L22;
    L23:
        String r8 = AppMethodBeat.getVisibleScene();     // Catch: Throwable -> L31
        boolean r11 = this.f;     // Catch: Throwable -> L31
        long[] r9 = this.r;     // Catch: Throwable -> L31
        r27 = r13;
        r7.c(r8, r14, r24, r11, r22, r9[0], r9[1], r9[2]);     // Catch: Throwable -> L35
    L35:
        th = th;
    L33:
        monitor-exit(r27);     // Catch: Throwable -> L35
        throw th;
    L22:
        if (this.g.isDebug() == false) goto L26;
    L29:
        monitor-exit(r13);     // Catch: Throwable -> L35
    L31:
        th = th;
        r27 = r13;
        goto L33
    L11:
        r22 = r14;
    L37:
        char r10 = 3;
        if (this.g.isEvilMethodTraceEnable() == false) goto L40;
    L41:
        this.b[3] = SystemClock.currentThreadTimeMillis();
        this.b[1] = System.nanoTime();
    L42:
        AppMethodBeat.o(1048574);
        HashSet<g> r12 = this.c;
        monitor-enter(r12);
        Iterator<g> r1 = this.c.iterator();     // Catch: Throwable -> L56
    L46:
        if (r1.hasNext() == false) goto L51;
        g r15 = r1.next();     // Catch: Throwable -> L56
        if (r15.d() == false) goto L50;
        long[] r16 = this.b;     // Catch: Throwable -> L56
        r15.b(r16[0], r16[r4], r16[r6], r16[r10], this.d, this.f);     // Catch: Throwable -> L56
    L50:
        r4 = 2;
        r6 = 1;
        r10 = 3;
        goto L46
    L51:
        monitor-exit(r12);     // Catch: Throwable -> L56
        this.f = false;
        if (this.g.isDebug() == false) goto L70;
        s.a("UIThreadMonitor", "[dispatchEnd#run] inner cost:%sns", new Object[]{Long.valueOf(System.nanoTime() - r2)});
        return;
    L70:
        return;
    L56:
        th = move-exception;
        throw th;
    L40:
        if (this.g.isDebug() == false) goto L42;
    L5:
        r2 = 0;
        goto L6
    }

    private void j(long r1) {
        this.f = true;
    }

    private void k(long r9) {
        m(2);
        int[] r10 = this.p;
        int r0 = r10.length;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L13;
        int r4 = r10[r2];
        if (r4 == 2) goto L12;
        this.r[r4] = -100;
        if (this.g.isDebug() == false) goto L12;
        throw new RuntimeException(String.format("UIThreadMonitor happens type[%s] != DO_QUEUE_END", new Object[]{Integer.valueOf(r4)}));
    L12:
        r2 = r2 + 1;
        goto L4
    L13:
        this.p = new int[3];
        f(0, this, true);
    }

    private void l(int r4) {
        this.p[r4] = 1;
        this.r[r4] = System.nanoTime();
    }

    private void m(int r7) {
        this.p[r7] = 2;
        this.r[r7] = System.nanoTime() - this.r[r7];
        monitor-enter(this);
        this.q[r7] = false;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private long o(long r4) {
        return ((Long) com.duowan.sword.utils.g.d(this.n, "mTimestampNanos", Long.valueOf(r4))).longValue();
    L4:
        e = move-exception;
        e.printStackTrace();
        s.b("UIThreadMonitor", e.toString(), new Object[0]);
        return r4;
    }

    public static b p() {
        return u;
    }

    public void g(g r3) {
        if (this.a == true) goto L5;
        s();
    L5:
        HashSet<g> r0 = this.c;
        monitor-enter(r0);
        this.c.add(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public long n() {
        return this.o;
    }

    public void q(TraceConfig r12) {
        this.g = r12;
        boolean r4 = false;
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L5;
        com.duowan.sword.plugin.trace.core.a.g(new a(this));
        this.s = true;
        Choreographer r2 = Choreographer.getInstance();
        this.m = r2;
        this.o = ((Long) com.duowan.sword.utils.g.d(r2, "mFrameIntervalNanos", 16666667L)).longValue();
        this.h = com.duowan.sword.utils.g.d(this.m, "mLock", new Object());
        Object[] r3 = (Object[]) com.duowan.sword.utils.g.d(this.m, "mCallbackQueues", null);
        this.i = r3;
        if (r3 == null) goto L13;
        Object r5 = r3[0];
        Class r9 = Long.TYPE;
        this.k = com.duowan.sword.utils.g.b(r5, "addCallbackLocked", new Class[]{r9, Object.class, Object.class});
        this.l = com.duowan.sword.utils.g.b(this.i[1], "addCallbackLocked", new Class[]{r9, Object.class, Object.class});
        this.j = com.duowan.sword.utils.g.b(this.i[2], "addCallbackLocked", new Class[]{r9, Object.class, Object.class});
    L13:
        this.n = com.duowan.sword.utils.g.d(this.m, "mDisplayEventReceiver", null);
        Object[] r0 = new Object[7];
        if (this.h != null) goto L16;
        boolean r6 = true;
    L17:
        r0[0] = Boolean.valueOf(r6);
        if (this.i != null) goto L20;
        boolean r7 = true;
    L21:
        r0[1] = Boolean.valueOf(r7);
        if (this.k != null) goto L24;
        boolean r8 = true;
    L25:
        r0[2] = Boolean.valueOf(r8);
        if (this.j != null) goto L28;
        boolean r10 = true;
    L29:
        r0[3] = Boolean.valueOf(r10);
        if (this.l != null) goto L32;
        boolean r11 = true;
    L33:
        r0[4] = Boolean.valueOf(r11);
        if (this.n != null) goto L36;
        r4 = true;
    L36:
        r0[5] = Boolean.valueOf(r4);
        r0[6] = Long.valueOf(this.o);
        s.f("UIThreadMonitor", "[UIThreadMonitor] %s %s %s %s %s %s frameIntervalNanos:%s", r0);
        if (r12.isDebug() == false) goto L40;
        g(new C0308b(this, r12));
        return;
    L40:
        return;
    L32:
        r11 = false;
        goto L33
    L28:
        r10 = false;
        goto L29
    L24:
        r8 = false;
        goto L25
    L20:
        r7 = false;
        goto L21
    L16:
        r6 = false;
        goto L17
    L5:
        if (r12.isDebug() == true) goto L9;
        s.b("UIThreadMonitor", "must be init in main thread!", new Object[0]);
        return;
    L9:
        throw new AssertionError("must be init in main thread!");
    }

    public boolean r() {
        return this.s;
    }

    @Override // java.lang.Runnable
    public void run() {
        long r2 = System.nanoTime();
        j(this.d);     // Catch: Throwable -> L8
        l(0);     // Catch: Throwable -> L8
        f(1, new c(this), true);     // Catch: Throwable -> L8
        f(2, new d(this), true);     // Catch: Throwable -> L8
        if (this.g.isDebug() == false) goto L15;
        s.a("UIThreadMonitor", "[UIThreadMonitor#run] inner cost:%sns", new Object[]{Long.valueOf(System.nanoTime() - r2)});
        return;
    L15:
        return;
    L8:
        th = move-exception;
        if (this.g.isDebug() == false) goto L12;
        s.a("UIThreadMonitor", "[UIThreadMonitor#run] inner cost:%sns", new Object[]{Long.valueOf(System.nanoTime() - r2)});
    L12:
        throw th;
    }

    public synchronized void s() {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.s == true) goto L9;
        s.b("UIThreadMonitor", "[onStart] is never init.", new Object[0]);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L9:
        if (this.a == true) goto L19;
        this.a = true;     // Catch: Throwable -> L21
        monitor-enter(this);     // Catch: Throwable -> L21
        s.f("UIThreadMonitor", "[onStart] callbackExist:%s", new Object[]{Arrays.toString(this.q)});     // Catch: Throwable -> L16
        this.q = new boolean[3];     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
        this.p = new int[3];     // Catch: Throwable -> L21
        this.r = new long[3];     // Catch: Throwable -> L21
        f(0, this, true);     // Catch: Throwable -> L21
        goto L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
    }

    public synchronized void t() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.s == true) goto L9;
        s.b("UIThreadMonitor", "[onStart] is never init.", new Object[0]);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L9:
        if (this.a == false) goto L11;
        this.a = false;     // Catch: Throwable -> L13
        s.f("UIThreadMonitor", "[onStop] callbackExist:%s", new Object[]{Arrays.toString(this.q)});     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
    }

    public void u(g r3) {
        HashSet<g> r0 = this.c;
        monitor-enter(r0);
        this.c.remove(r3);     // Catch: Throwable -> L9
        if (this.c.isEmpty() == false) goto L7;
        t();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
