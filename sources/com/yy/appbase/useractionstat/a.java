package com.yy.appbase.useractionstat;

import android.os.SystemClock;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.network.g;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static boolean a = true;
    private static volatile c b;
    private static volatile long c;
    private static volatile boolean d;

    /* JADX INFO: renamed from: com.yy.appbase.useractionstat.a$a, reason: collision with other inner class name */
    class RunnableC0791a implements Runnable {
        RunnableC0791a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a();
        }
    }

    static class c {
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public int l;
        public long m;
        public long n;
        public int o;
        public long p;
        public long q;
        public long r;

        c() {
            this.o = -1;
        }
    }

    static {
    }

    static /* synthetic */ void a() {
        o();
    }

    public static void b() {
        b = new c();
    }

    public static void c() {
        b = null;
    }

    public static void d() {
        if (b == null) goto L6;
        c r0 = b;
        r0.g = SystemClock.uptimeMillis();
        return;
    }

    public static void e() {
        if (c > 0) goto L6;
        c = SystemClock.uptimeMillis();
        return;
    }

    public static void f(int r2) {
        if (b != null) goto L5;
        return;
    L5:
        if (b.o != (-1)) goto L9;
        b.o = r2;
        return;
    }

    public static void g() {
        if (b != null) goto L5;
        return;
    L5:
        if (b.q > 0) goto L9;
        c r0 = b;
        r0.q = SystemClock.uptimeMillis();
        return;
    }

    public static void h() {
        if (b != null) goto L5;
        return;
    L5:
        if (b.p > 0) goto L9;
        c r0 = b;
        r0.p = SystemClock.uptimeMillis();
        return;
    }

    public static void i() {
        if (b == null) goto L6;
        c r0 = b;
        r0.h = SystemClock.uptimeMillis();
        return;
    }

    public static void j() {
        if (b == null) goto L6;
        c r0 = b;
        r0.i = SystemClock.uptimeMillis();
        return;
    }

    public static void k() {
        if (b != null) goto L5;
        return;
    L5:
        if (b.k <= 0) goto L9;
        c r0 = b;
        r0.m = SystemClock.uptimeMillis() - b.k;
        return;
    }

    public static void l() {
        if (b == null) goto L6;
        c r0 = b;
        r0.k = SystemClock.uptimeMillis();
        return;
    }

    public static void m() {
        if (b == null) goto L9;
        m.l("StartupStatHelper", "onStartUpProgressFinish!", new Object[0]);
        c r0 = b;
        r0.r = b.r + 1;
        if (b.j <= 0) goto L7;
        return;
    L7:
        c r1 = b;
        r1.j = SystemClock.uptimeMillis();
        u.r(new RunnableC0791a(), 5000);
        return;
    }

    public static void n(int r5) {
        if (b != null) goto L5;
        return;
    L5:
        if (b.k <= 0) goto L9;
        b.l = r5;
        return;
    }

    private static void o() {
        if (d == false) goto L5;
        return;
    L5:
        c r0 = b;
        if (r0 != null) goto L9;
        return;
    L9:
        if (g.O(com.yy.base.g.b) == true) goto L12;
        u.X(new b(), 10000);
        return;
    L12:
        int r1 = 1;
        d = true;
        r0.n = c;
        if (l.Y == true) goto L15;
        long r13 = com.yy.base.g.g;
        if (r13 != (-1)) goto L38;
        r13 = -1;
    L38:
        int r2 = 2;
    L39:
        StatisContent r9 = new StatisContent();
        r9.h("act", "hagoluanch");
        r9.f("launchtype", r2);
        r9.h("hyguid", com.yy.yylite.commonbase.hiido.l.a());
        r9.g("finishcalltimes", r0.r);
        long r10 = r0.g;
        if (r10 > 0) goto L42;
    L45:
        long r11 = r0.h;
        if (r11 <= 0) goto L50;
        long r5 = r0.i;
        if (r5 <= 0) goto L50;
        r9.f("servicecost", (int) (r5 - r11));
    L50:
        long r6 = r0.j;
        if (r6 <= 0) goto L53;
        r9.f("startupfinish", (int) (r6 - r13));
    L53:
        long r7 = r0.p;
        if (r7 <= 0) goto L56;
        r9.f("homestartshow", (int) (r7 - r13));
    L56:
        long r8 = r0.q;
        if (r8 <= 0) goto L59;
        r9.f("homefirstframe", (int) (r8 - r13));
        r9.f("homeshowtime", (int) (r0.q - r0.p));
    L59:
        long r12 = r0.n;
        if (r12 > 0) goto L62;
    L65:
        r9.f("homedatashow", r0.o);
        if (a == false) goto L68;
        r9.h("ext", "1");
    L70:
        if (r0.k <= 0) goto L72;
        r9.h("splashshow", "1");
        r9.f("splashtype", r0.l);
        r9.g("splashhold", r0.m);
    L74:
        if (l.K() == false) goto L77;
        r9.h("fto", "1");
    L80:
        r9.f("databox", com.yy.base.g.e);
        r9.f("cpunum", com.yy.base.utils.u.f());
        r9.f("ram", com.yy.base.utils.xml.a.c());
        if (com.yy.base.g.f == false) goto L83;
        m.l("StartupStatHelper", r9.toString(), new Object[0]);
    L83:
        i.M(r9);
        if (c1.d() == true) goto L86;
        return;
    L86:
        if (r0.j <= 0) goto L98;
        StringBuilder r14 = new StringBuilder();
        r14.append("hystartup/");
        if (a == false) goto L94;
        if (r0.k > 0) goto L97;
        r1 = 0;
    L97:
        r14.append(r1);
        i.I(r14.toString(), (int) (r0.j - r13), "0");
        return;
    L94:
        if (r0.k <= 0) goto L96;
        r1 = 3;
        goto L97
    L96:
        r1 = 2;
        goto L97
    L98:
        StringBuilder r3 = new StringBuilder();
        r3.append("hystartup/");
        if (r0.k > 0) goto L102;
        r1 = 0;
    L102:
        r3.append(r1);
        i.I(r3.toString(), -1, "0");
        return;
    L77:
        if (l.J() == false) goto L79;
        r9.h("fto", "2");
        goto L80
    L79:
        r9.h("fto", "0");
        goto L80
    L72:
        r9.h("splashshow", "0");
        goto L74
    L68:
        r9.h("ext", "0");
        goto L70
    L62:
        if ((r12 - r13) <= 0) goto L64;
        r9.f("homedataready", (int) (r12 - r13));
        goto L65
    L64:
        r9.f("homedataready", 1);
        goto L65
    L42:
        if ((r10 - r13) <= 500) goto L44;
        r9.f("baseenv", (int) (r0.a - r13));
        r9.f("unifyconfigc", (int) (r0.b - r13));
        r9.f("splashc", 1);
        r9.f("homepagec", (int) (r0.c - r13));
        r9.f("loginc", (int) (r0.d - r13));
        r9.f("unifyconfigl", (int) (r0.e - r13));
        r9.f("registerc", (int) (r0.f - r13));
    L44:
        r9.f("envcost", (int) (r0.g - r13));
        goto L45
    L15:
        if (l.K() == false) goto L17;
    L20:
        r2 = 0;
    L21:
        long r15 = com.yy.base.g.l;
        long r16 = com.yy.base.g.k;
        long r17 = r15 - r16;
        if (r16 == (-1)) goto L30;
        long r18 = com.yy.base.g.g;
        r13 = com.yy.base.g.k;
        if (r18 <= r13) goto L30;
        long r19 = com.yy.base.g.g;
        if (r19 <= 0) goto L39;
        if (((r19 - r13) - r17) <= 3000) goto L39;
        r13 = r19;
    L30:
        r13 = com.yy.base.g.g;
        if (r13 != (-1)) goto L39;
        r13 = -1;
        goto L39
    L17:
        if (l.J() == true) goto L20;
        r2 = 1;
        goto L21
    }
}
