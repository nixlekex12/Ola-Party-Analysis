package com.yy.base.env;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.SparseLongArray;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class l extends com.yy.base.g {
    public static Object A0 = null;
    public static boolean B = false;
    public static Object B0 = null;
    public static boolean C = false;
    public static boolean C0 = false;
    public static long D = -1;
    public static boolean E;
    public static boolean F;
    private static boolean G;
    public static boolean H;
    private static volatile long I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static boolean f889J;
    public static boolean K;
    private static final List<c> L = null;
    public static String M;
    public static String N;
    public static boolean O;
    public static volatile boolean P;
    public static boolean Q;
    public static int R;
    public static boolean S;
    public static boolean T;
    private static boolean U;
    private static boolean V;
    private static boolean W;
    private static String X;
    public static boolean Y;
    public static boolean Z;
    private static int a0;
    private static int b0;
    private static long c0;
    private static long d0;
    private static long e0;
    private static long f0;
    private static String g0;
    public static long h0;
    public static String i0;
    public static volatile boolean j0;
    public static volatile boolean k0;
    public static volatile boolean l0;
    public static volatile boolean m0;
    private static volatile String n0;
    private static volatile String o0;
    public static long p0;
    private static boolean q0;
    private static boolean r0;
    public static String s0;
    public static boolean t0;
    public static boolean u0;
    public static boolean v0;
    public static boolean w0;
    public static boolean x0;
    public static boolean y0;
    public static boolean z0;

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("RuntimeContext", " lastver Debug:%s now ver:%s", new Object[]{l.i0, this.a});
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object[] r0 = new Object[3];
            String r1 = this.a;
            if (r1 != null) goto L6;
            r1 = "";
        L6:
            r0[0] = r1;
            r0[1] = Integer.valueOf(l.g() ? 1 : 0);
            r0[2] = Integer.valueOf(l.h() ? 1 : 0);
            com.yy.base.logger.m.l("RuntimeContext", " lastver:%s sIsStartAtFirstInstalled %d sIsStartAtCoverInstalled %d", r0);
        }
    }

    public static class c {
        protected String A;
        protected String B;
        protected String C;
        public String D;
        protected String a;
        protected String b;
        protected String c;
        protected String d;
        protected String e;
        protected boolean f;
        protected boolean g;
        protected boolean h;
        protected String i;
        protected int j;
        protected int k;
        protected int l;
        protected long m;
        protected int n;
        protected int o;
        private SparseLongArray p;
        private SparseLongArray q;
        private boolean r;
        private String s;
        private String t;
        private int u;
        private String v;
        private int w;
        private String x;
        private long y;
        protected int z;

        public c() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = "";
            this.o = -1;
            this.p = new SparseLongArray();
            this.q = new SparseLongArray();
            this.r = false;
            this.s = "";
            this.t = "";
            this.u = 0;
            this.v = "";
            this.w = -1;
            this.x = "0";
            this.y = 0;
            this.z = -1;
            this.A = "";
            this.B = "";
            this.C = "";
            this.D = "";
        }

        private long I(int r8, boolean r9) {
            long r1 = 0;
            long r3 = this.q.get(r8, 0);
            long r5 = SystemClock.elapsedRealtime();
            if (r3 != 0) goto L5;
            long r4 = 0;
        L6:
            this.q.put(r8, r5);
            long r6 = this.p.get(r8, 0);
            if (r9 == true) goto L10;
            r1 = r6 + r4;
        L10:
            this.p.put(r8, r1);
            return r4 + r6;
        L5:
            r4 = r5 - r3;
            goto L6
        }

        private long K(int r8, boolean r9) {
            long r1 = 0;
            long r3 = this.q.get(r8, 0);
            long r5 = SystemClock.elapsedRealtime();
            if (r3 != 0) goto L5;
            long r6 = 0;
        L6:
            this.q.put(r8, 0);
            long r4 = this.p.get(r8, 0);
            if (r9 == true) goto L10;
            r1 = r4 + r6;
        L10:
            this.p.put(r8, r1);
            return r6 + r4;
        L5:
            r6 = r5 - r3;
            goto L6
        }

        static /* synthetic */ boolean a(c r0, boolean r1) {
            r0.r = r1;
            return r1;
        }

        static /* synthetic */ String b(c r0, String r1) {
            r0.s = r1;
            return r1;
        }

        static /* synthetic */ String c(c r0, String r1) {
            r0.t = r1;
            return r1;
        }

        static /* synthetic */ int d(c r0, int r1) {
            r0.u = r1;
            return r1;
        }

        static /* synthetic */ String e(c r0, String r1) {
            r0.v = r1;
            return r1;
        }

        static /* synthetic */ int f(c r0, int r1) {
            r0.w = r1;
            return r1;
        }

        static /* synthetic */ String g(c r0, String r1) {
            r0.x = r1;
            return r1;
        }

        static /* synthetic */ long h(c r0, long r1) {
            r0.y = r1;
            return r1;
        }

        public String A() {
            return this.i;
        }

        public String B() {
            return this.v;
        }

        public int C() {
            return this.u;
        }

        public boolean D() {
            return this.g;
        }

        public boolean E() {
            return this.r;
        }

        public boolean F() {
            return this.h;
        }

        public boolean G() {
            return this.f;
        }

        public void H(String r20) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l(r20, "cid:%s,joinSession:%s,pluginId:%s,tagId:%s,token:%s,inMic:%d,openVideo:%d,sameCityChannel:%d,subType:%s,pkType:%d,linkMicType:%d,linkMicUidType:%d,linkMicId:%d,seatIndex:%d,showAnchor:%s,showType:%s,teamUpType:%s,teamUpSessionId:%s,onSeatNum:%s", new Object[]{this.a, this.b, this.c, this.d, this.e, Integer.valueOf(this.f ? 1 : 0), Integer.valueOf(this.g ? 1 : 0), Integer.valueOf(this.h ? 1 : 0), this.i, Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l), Long.valueOf(this.m), Integer.valueOf(this.o), this.s, this.t, Integer.valueOf(this.u), this.v, Integer.valueOf(this.w)});
            return;
        L5:
            com.yy.base.logger.m.l(r20, "cid:%s,joinSession:%s,pluginId:%s,tagId:%s,inMic:%d,openVideo:%d,sameCityChannel:%d,subType:%s,pkType:%d,linkMicType:%d,linkMicUidType:%d,linkMicId:%d,seatIndex:%d,teamUpType:%s,teamUpSessionId:%s,onSeatNum:%s", new Object[]{this.a, this.b, this.c, this.d, Integer.valueOf(this.f ? 1 : 0), Integer.valueOf(this.g ? 1 : 0), Integer.valueOf(this.h ? 1 : 0), this.i, Integer.valueOf(this.j), Integer.valueOf(this.k), Integer.valueOf(this.l), Long.valueOf(this.m), Integer.valueOf(this.o), Integer.valueOf(this.u), this.v, Integer.valueOf(this.w)});
        }

        public synchronized void J(int r2) {
            monitor-enter(this);
            I(r2, false);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized void L(int r2) {
            monitor-enter(this);
            K(r2, false);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized long i(int r7) {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (this.q.get(r7, 0) != 0) goto L8;
            long r0 = K(r7, true);     // Catch: Throwable -> L11
            monitor-exit(this);
            return r0;
        L8:
            long r1 = I(r7, true);     // Catch: Throwable -> L11
            monitor-exit(this);
            return r1;
        }

        public String j() {
            return this.c;
        }

        public String k() {
            return this.d;
        }

        public int l() {
            return this.n;
        }

        public String m() {
            return this.C;
        }

        public String n() {
            return this.b;
        }

        public long o() {
            return this.m;
        }

        public int p() {
            return this.k;
        }

        public int q() {
            return this.l;
        }

        public int r() {
            return this.w;
        }

        public int s() {
            return this.j;
        }

        public String t() {
            return this.e;
        }

        public String toString() {
            return "";
        }

        public String u() {
            return this.a;
        }

        public String v() {
            return this.x;
        }

        public long w() {
            return this.y;
        }

        public int x() {
            return this.o;
        }

        public String y() {
            return this.s;
        }

        public String z() {
            return this.t;
        }
    }

    static {
        L = new ArrayList();
        M = "";
        N = "";
        O = false;
        P = false;
        Q = false;
        R = -1;
        S = false;
        T = false;
        U = false;
        V = false;
        W = false;
        Y = true;
        Z = false;
        a0 = 0;
        b0 = -1;
        c0 = 0;
        d0 = 0;
        e0 = 0;
        f0 = 0;
        g0 = "";
        h0 = 0;
        i0 = "";
        j0 = false;
        k0 = false;
        l0 = false;
        m0 = false;
        p0 = 0;
        q0 = false;
        r0 = true;
        t0 = false;
        u0 = true;
        v0 = true;
        w0 = false;
        x0 = false;
        y0 = false;
        z0 = false;
        A0 = null;
        B0 = null;
        C0 = false;
    }

    public static void A(Application r5) {
        if (B == false) goto L5;
        return;
    L5:
        B = true;
        com.yy.base.g.a = true;
        com.yy.base.g.b = r5;
        com.yy.base.g.m = r5.getPackageName();
        if (d1.n("4c41dd1dcb783cde006fcb9744e11455", -1) <= 0) goto L8;
        boolean r6 = true;
    L9:
        com.yy.base.g.w = r6;
        Y = true;
        return;
    L8:
        r6 = false;
        goto L9
    }

    static void B() {
        Z = d1.g("crashinlastrun", false);
    }

    private static void C() {
        if (U == true) goto L27;
        String r1 = VersionUtils.e();
        if (com.yy.base.g.f == false) goto L7;
        i0 = d1.p("appversiondebug", "");
        String r4 = VersionUtils.f();
        d1.y("appversiondebug", r4);
        u.r(new a(r4), 5000);
    L7:
        String r5 = null;
        if (p1.G(r1) == false) goto L17;
        r5 = d1.p("appversion", null);
        if (p1.E(r5) == false) goto L12;
        V = true;
        W = false;
    L14:
        if (p1.m(r1, r5) == true) goto L16;
        d1.y("lastappversion", r5);
        d1.y("appversion", r1);
    L16:
        X = r1;
        goto L17
    L12:
        V = false;
        W = !p1.m(r1, r5);
    L17:
        u.r(new b(r5), 5000);
        if (V == false) goto L20;
    L21:
        p0 = System.currentTimeMillis();
        d1.x("install_time", System.currentTimeMillis());
    L23:
        if (V == false) goto L25;
        d1.x("key_first_install_time", System.currentTimeMillis());
    L25:
        U = true;
        return;
    L20:
        if (W == false) goto L23;
    }

    public static boolean D() {
        return false;
    }

    public static boolean E() {
        if (com.yy.base.g.f == false) goto L5;
    L10:
        return true;
    L5:
        if (G == true) goto L10;
        if (com.yy.base.utils.g.e() == true) goto L10;
        return false;
    }

    public static boolean F() {
        if (m.e == false) goto L5;
    L8:
        return false;
    L5:
        if (r.k("origin/hago-party_release_maint", "unknown") == false) goto L8;
        return true;
    }

    public static boolean G() {
        C();
        return TextUtils.isEmpty(d1.o("lastappversion"));
    }

    public static boolean H() {
        return true;
    }

    @Deprecated
    public static boolean I() {
        if (com.yy.base.g.e == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean J() {
        C();
        return W;
    }

    public static boolean K() {
        C();
        return V;
    }

    public static void L() {
        U = false;
        V = false;
        W = false;
        Y = false;
        com.yy.base.g.g = -1;
        O = false;
        R = -1;
        com.yy.base.g.o = false;
        P = false;
        com.yy.base.g.s = false;
        com.yy.base.g.r = false;
        com.yy.base.g.q = false;
        com.yy.base.g.p = false;
    }

    public static void M(String r5, boolean r6) {
        d1.u("crashinlastrun", true);
        if (p1.G(n0) == false) goto L6;
        d1.y("gameincrash", n0);
    L6:
        if (p1.G(o0) == false) goto L9;
        d1.y("gameversionincrash", o0);
    L9:
        if (p1.G(l()) == false) goto L11;
        d1.y("roomincrash", l());
    L11:
        Object[] r1 = new Object[5];
        String r4 = "";
        if (n0 != null) goto L14;
        String r3 = "";
    L15:
        r1[0] = r3;
        if (o0 != null) goto L18;
        String r2 = "";
    L19:
        r1[1] = r2;
        if (l() == null) goto L23;
        r4 = l();
    L23:
        r1[2] = r4;
        r1[3] = r5;
        r1[4] = Integer.valueOf(r6 ? 1 : 0);
        com.yy.base.logger.m.d("RuntimeContext", "game:%s, gameVersion:%s, room:%s, crashid %s isNative %d", r1);
        Z = true;
        return;
    L18:
        r2 = o0;
        goto L19
    L14:
        r3 = n0;
        goto L15
    }

    public static void N(boolean r8) {
        if (r8 == false) goto L6;
        e0 = SystemClock.uptimeMillis();
        f0 = 0;
        d1.x("key_last_foreground_time", System.currentTimeMillis());
        return;
    L6:
        if (e0 <= 0) goto L8;
        long r1 = SystemClock.uptimeMillis();
        long r2 = c0;
        long r4 = e0;
        c0 = r2 + (r1 - r4);
        d1.x("key_last_foreground_run_time", r1 - r4);
        d0 += r1 - e0;
    L8:
        f0 = SystemClock.elapsedRealtime();
        e0 = -1;
        t0();
    }

    public static void O(String r3, String r4) {
        n0 = r3;
        o0 = r4;
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("RuntimeContext", " onGameStarted:%s, version: %s", new Object[]{r3, r4});
    L5:
        com.yy.base.utils.memory.b.f("onGameStarted" + r3 + ", version: " + r4);
    }

    public static void P() {
        n0 = null;
        o0 = null;
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("RuntimeContext", " onGameStoped", new Object[0]);
    L5:
        com.yy.base.utils.memory.b.f("onGameStoped");
    }

    public static long Q() {
        return d1.n("install_time", 0);
    }

    private static long R() {
        String r1 = d1.p("key_today_foreground_run_time", "");
        if (r.e(r1) == false) goto L5;
        return 0;
    L5:
        com.yy.base.logger.m.l("RuntimeContext", " readTodayForegroundRunTime :%s", new Object[]{r1});
        String[] r2 = r1.split(" ");
        if (r2.length == 2) goto L9;
        return 0;
    L9:
        if (p1.n(r2[0], com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd")) == false) goto L11;
        long r9 = Long.parseLong(r2[1].trim());     // Catch: Exception -> L15
    L18:
        com.yy.base.logger.m.l("RuntimeContext", "readTodayForegroundRunTime count: %s", new Object[]{Long.valueOf(r9)});
        long r3 = d1.n("key_yesterday_foreground_run_time", 0);
        h0 = r3;
        com.yy.base.logger.m.l("RuntimeContext", "readYesterdayForegroundRunTime: %s", new Object[]{Long.valueOf(r3)});
        return r9;
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("RuntimeContext", "readTodayForegroundRunTime ex: %s", e, new Object[0]);
    L17:
        r9 = 0;
        goto L18
    L11:
        if (DateUtils.isToday(com.yy.base.utils.l.c(r2[0], "yyyy-MM-dd").getTime() + 86400000) == false) goto L17;
        d1.x("key_yesterday_foreground_run_time", Long.parseLong(r2[1].trim()));
        goto L17
    }

    private static int S() {
        String r1 = d1.p("key_today_open_app_times", "");
        if (r.e(r1) == false) goto L5;
        return 0;
    L5:
        com.yy.base.logger.m.l("RuntimeContext", " readTodayOpenTimes :%s", new Object[]{r1});
        String[] r2 = r1.split(" ");
        if (r2.length == 2) goto L9;
        return 0;
    L9:
        if (p1.n(r2[0], com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd")) == true) goto L17;
        return 0;
    L17:
        int r3 = Integer.valueOf(r2[1].trim()).intValue();     // Catch: Exception -> L13
    L15:
        com.yy.base.logger.m.l("RuntimeContext", "readTodayOpenTimes count: %s", new Object[]{Integer.valueOf(r3)});
        return r3;
    L13:
        e = move-exception;
        com.yy.base.logger.m.c("RuntimeContext", "readTodayOpenTimes ex: %s", e, new Object[0]);
        r3 = 0;
        goto L15
    }

    public static void T() {
        I = SystemClock.uptimeMillis();
    }

    public static void U() {
        c0 = 0;
        e0 = com.yy.base.g.g;
        a0 = d1.l("runtimes", 0) + 1;
        b0 = S();
        d0 = R();
        d1.w("runtimes", a0);
        u0();
    }

    public static void V() {
        if (Z == false) goto L6;
        d1.u("crashinlastrun", false);
        return;
    }

    public static synchronized void W(String r1, boolean r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.g = r2;     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static synchronized void X(String r1, String r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.c = r2;     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static void Y(String r1, String r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        r3.d = r2;
        return;
    }

    public static void Z(String r1, int r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        r3.n = r2;
        return;
    }

    public static void a0(boolean r1) {
        G = r1;
    }

    public static void b0(String r1, boolean r2) {
        c r3 = m(r1);
        if (r3 == null) goto L9;
        if (r2 == false) goto L6;
        String r4 = "1";
    L7:
        r3.C = r4;
        return;
    L6:
        r4 = "";
        goto L7
    }

    public static void c0(String r1, int r2, long r3, int r4) {
        c r5 = m(r1);
        if (r5 == null) goto L6;
        r5.k = r2;
        r5.m = r3;
        r5.l = r4;
        return;
    }

    public static void d0(String r1, int r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.f(r3, r2);
        return;
    }

    public static void e0(String r1, int r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        r3.j = r2;
        return;
    }

    public static synchronized void f0(String r1, boolean r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        c.a(r3, r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ boolean g() {
        return V;
    }

    public static void g0(String r1, boolean r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        r3.h = r2;
        return;
    }

    static /* synthetic */ boolean h() {
        return W;
    }

    public static void h0(String r1, String r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.g(r3, r2);
        return;
    }

    public static synchronized void i(c r3) {
        monitor-enter(l.class);
        k(r3);     // Catch: Throwable -> L16
        List<c> r1 = L;     // Catch: Throwable -> L16
        r1.add(0, r3);     // Catch: Throwable -> L16
        r3.H("ChannelHeartItem_Main");     // Catch: Throwable -> L16
        if (o() == null) goto L8;
        o().H("ChannelHeartItem_Coexistence");     // Catch: Throwable -> L16
    L8:
        if (com.yy.base.utils.g.e() == true) goto L10;
    L14:
        monitor-exit(l.class);
        return;
    L10:
        if (r1.size() < 4) goto L14;
        throw new RuntimeException("心跳记录 进房数大于等于3");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public static void i0(@Nullable String r1, long r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.h(r3, r2);
        return;
    }

    public static synchronized void j() {
        monitor-enter(l.class);
        L.clear();     // Catch: Throwable -> L7
        monitor-exit(l.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void j0(String r1, int r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.o = r2;     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static synchronized void k(c r6) {
        monitor-enter(l.class);
        c r1 = null;
        Iterator<c> r2 = L.iterator();     // Catch: Throwable -> L25
    L7:
        if (r2.hasNext() == false) goto L13;
        c r3 = r2.next();     // Catch: Throwable -> L25
        if (TextUtils.isEmpty(r3.a) == true) goto L7;
        if (r3.a.equals(r6.a) == false) goto L7;
        r1 = r3;
        goto L7
    L13:
        List<c> r7 = L;     // Catch: Throwable -> L25
        r7.remove(r1);     // Catch: Throwable -> L25
        if (com.yy.base.utils.g.e() == true) goto L16;
    L23:
        monitor-exit(l.class);
        return;
    L16:
        if (r7.size() < 3) goto L23;
        String r4 = r7.get(0).a;     // Catch: Throwable -> L25
        String r8 = r7.get(1).a;     // Catch: Throwable -> L25
        if (r1 != null) goto L20;
        String r5 = "null";
    L22:
        throw new RuntimeException("心跳记录 离开房后剩余房间数大于等于3 " + r4 + ", " + r8 + ", " + r5);     // Catch: Throwable -> L25
    L20:
        r5 = r1.a;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public static void k0(String r1, String r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.b(r3, r2);
        return;
    }

    public static String l() {
        return z();
    }

    public static void l0(boolean r1) {
        r0 = r1;
    }

    @Nullable
    public static c m(String r4) {
        if (p1.E(r4) == false) goto L5;
        return null;
    L5:
        Iterator<c> r1 = L.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        c r2 = r1.next();
        if (r4.equals(r2.a) == false) goto L7;
        return r2;
    L11:
        return null;
    }

    public static void m0(String r1, String r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.c(r3, r2);
        return;
    }

    public static synchronized String n() {
        monitor-enter(l.class);
        List<c> r1 = L;     // Catch: Throwable -> L10
        if (r1.size() <= 0) goto L7;
        String r2 = r1.get(0).c;     // Catch: Throwable -> L10
    L8:
        monitor-exit(l.class);
        return r2;
    L7:
        r2 = "";
    L10:
        th = move-exception;
        throw th;
    }

    public static void n0(String r1, String r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.e(r3, r2);
        return;
    }

    public static c o() {
        List<c> r1 = L;
        if (r1.size() <= 1) goto L7;
        c r2 = r1.get(1);
        if ("base".equals(r2.j()) == true) goto L9;
        return r2;
    L9:
        return null;
    L7:
        return null;
    }

    public static void o0(String r1, int r2) {
        c r3 = m(r1);
        if (r3 == null) goto L6;
        c.d(r3, r2);
        return;
    }

    public static c p() {
        List<c> r2 = L;     // Catch: IndexOutOfBoundsException -> L8
        if (r2.size() <= 0) goto L13;
        return r2.get(0);
    L13:
        return null;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("RuntimeContext", "getCurMainChannel " + e, new Object[0]);
        return null;
    }

    public static void p0(boolean r1) {
        q0 = r1;
    }

    public static String q() {
        return n0;
    }

    public static synchronized void q0(String r1, boolean r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.f = r2;     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static String r() {
        return o0;
    }

    public static synchronized void r0(String r1, int r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.J(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static long s() {
        if (com.yy.base.g.t == false) goto L9;
        if (e0 <= 0) goto L9;
        return c0 + (SystemClock.uptimeMillis() - e0);
    L9:
        return c0;
    }

    public static synchronized void s0(String r1, int r2) {
        monitor-enter(l.class);
        c r3 = m(r1);     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        r3.L(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(l.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static String t() {
        if (TextUtils.isEmpty(g0) == false) goto L11;
        C();
        String r1 = d1.o("lastappversion");
        if (p1.G(r1) == false) goto L11;
        VersionUtils.Ver r2 = VersionUtils.k(r1);     // Catch: Exception -> L8
    L9:
        if (r2 == null) goto L11;
        g0 = r2.f();
    L8:
        r2 = null;
    L11:
        String r3 = g0;
        if (r3 != null) goto L18;
        return "";
    L18:
        return r3;
    }

    private static void t0() {
        String r1 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        d0 = x() + s();
        String r2 = r1 + " " + d0;
        com.yy.base.logger.m.l("RuntimeContext", "updateTodayForegroundRunTime %s", new Object[]{r2});
        d1.y("key_today_foreground_run_time", r2);
    }

    public static long u() {
        return d1.n("key_last_foreground_run_time", -1);
    }

    private static void u0() {
        String r1 = com.yy.base.utils.l.a(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        b0 = y() + 1;
        String r2 = r1 + " " + b0;
        com.yy.base.logger.m.l("RuntimeContext", "updateTodayOpenTimes %s", new Object[]{r2});
        d1.y("key_today_open_app_times", r2);
    }

    public static String v() {
        String r1 = X;
        if (r1 != null) goto L7;
        return "";
    L7:
        return r1;
    }

    public static boolean v0() {
        return q0;
    }

    public static int w() {
        return a0;
    }

    public static long x() {
        if (com.yy.base.g.t == false) goto L9;
        if (e0 <= 0) goto L9;
        return d0 + (SystemClock.uptimeMillis() - e0);
    L9:
        return d0;
    }

    public static int y() {
        if (b0 != (-1)) goto L6;
        b0 = S();
    L6:
        return b0;
    }

    public static synchronized String z() {
        monitor-enter(l.class);
        List<c> r1 = L;     // Catch: Throwable -> L10
        if (r1.size() <= 0) goto L7;
        String r2 = r1.get(0).a;     // Catch: Throwable -> L10
    L8:
        monitor-exit(l.class);
        return r2;
    L7:
        r2 = "";
    L10:
        th = move-exception;
        throw th;
    }
}
