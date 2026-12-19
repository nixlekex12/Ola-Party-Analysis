package com.yy.base.env;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.yy.base.bridge.FrameworkBridge;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j implements i {
    protected static volatile boolean a;
    protected static volatile boolean b;
    protected static volatile boolean c;
    private static volatile boolean d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r2 = true;
            String r0 = com.yy.base.utils.filestorage.b.l().d(true, b.a).getAbsolutePath();
            if (d1.q() == false) goto L28;
            if (d1.g("hasstorageper", true) == false) goto L28;
            if (com.yy.base.g.b == null) goto L28;
            if (com.yy.base.utils.g.e() == true) goto L11;
        L21:
            Context r1 = com.yy.base.g.b;
            String r4 = com.yy.base.g.m;
            String r5 = com.yy.base.g.n;
            if (com.yy.base.g.f == false) goto L24;
        L35:
            com.yy.hago.xlog.g.t(r1, r4, r5, r2, r0);
        L36:
            j.o();
            return;
        L24:
            if (com.yy.base.utils.g.d() == true) goto L35;
            r2 = false;
            goto L35
        L11:
            if (p1.E(com.yy.base.g.m) == false) goto L13;
        L14:
            Context r3 = com.yy.base.g.b;
            if (com.yy.base.g.f == false) goto L17;
        L20:
            com.yy.hago.xlog.g.t(r3, "com.live.party", "com.live.party", r2, r0);
            goto L36
        L17:
            if (com.yy.base.utils.g.d() == true) goto L20;
            r2 = false;
            goto L20
        L13:
            if (p1.E(com.yy.base.g.n) == false) goto L21;
        L28:
            if (com.yy.base.utils.g.e() == false) goto L38;
            r1 = com.yy.base.g.b;
            r4 = com.yy.base.g.m;
            r5 = com.yy.base.g.n;
            if (com.yy.base.g.f == true) goto L35;
            if (com.yy.base.utils.g.d() == true) goto L35;
            r2 = false;
            goto L35
        }
    }

    static {
    }

    public j() {
    }

    private static int f() {
        if (com.yy.base.g.e == 1) goto L5;
        int r0 = com.yy.hago.xlog.i.c;
    L6:
        int r1 = d1.l("loglevel", r0);
        if (com.yy.base.g.f == true) goto L9;
        return r1;
    L9:
        return com.yy.hago.xlog.i.a;
    L5:
        r0 = com.yy.hago.xlog.i.e;
        goto L6
    }

    public static String g(Application r0) {
        return h.c(r0);
    }

    public static void h() {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        a r0 = new a();
        if (l.F() == true) goto L8;
    L10:
        u.q(r0);
        return;
    L8:
        if (com.yy.base.utils.g.e() == false) goto L10;
        r0.run();
    }

    private static void i() {
        l.B();
    }

    protected static void j(Application r1) {
        com.yy.base.utils.filestorage.b.l().E(r1);
        if (com.yy.base.g.d == false) goto L5;
        i();
    L5:
        h();
        l.m0 = true;
    }

    protected static void k(Application r4) {
        com.yy.base.g.b = r4;
        m(r4);
        boolean r0 = true;
        l.l0 = true;
        if (p1.E(com.yy.base.g.m) == false) goto L6;
        com.yy.base.g.m = r4.getPackageName();
    L6:
        if (p1.E(com.yy.base.g.n) == false) goto L9;
        com.yy.base.g.n = g(r4);
    L9:
        if (p1.m(com.yy.base.g.m, com.yy.base.g.n) == false) goto L12;
        com.yy.base.g.d = true;
    L12:
        if (com.yy.base.g.d == true) goto L14;
    L28:
        l.A(r4);
        com.yy.base.utils.filestorage.b.l().v(r4, "com.live.party");
        FrameworkBridge.INSTANCE.init(new com.yy.base.bridge.a.C0799a().b(com.yy.base.g.f).d(l.F()).c(new d()).a());
        com.yy.base.bridge.j.f(r4);
        return;
    L14:
        if (com.yy.base.utils.g.e() == false) goto L20;
        if (d1.e("isDebugModeFromEnv") == false) goto L20;
        r0 = (true ^ m.e) & d1.g("isDebugModeFromEnv", false);
    L18:
        com.yy.base.g.f = r0;
    L27:
        com.yy.base.startup.a.g().j(r4);
    L20:
        if (d1.e("isDebugMode") == false) goto L27;
        if ((d1.g("isDebugMode", false) & (!m.e)) == true) goto L24;
    L26:
        r0 = false;
        goto L18
    L24:
        if (com.yy.base.utils.g.d() == true) goto L26;
        goto L26
    }

    public static void l() {
        o();
    }

    public static void m(Application r0) {
        n(r0);
    }

    private static void n(Application r4) {
        ApplicationInfo r5 = r4.getApplicationInfo();
        if (r5 == null) goto L28;
        boolean r0 = true;
        if ((r5.flags & 2) <= 0) goto L7;
        boolean r6 = true;
    L9:
        if (r6 != com.yy.base.g.f) goto L11;
        return;
    L11:
        if (com.yy.base.utils.g.e() == false) goto L16;
        if (d1.e("isDebugModeFromEnv") == false) goto L16;
        r6 = d1.g("isDebugModeFromEnv", false);
    L16:
        if ((r6 & (!m.e)) == true) goto L18;
    L20:
        r0 = false;
    L21:
        com.yy.base.g.f = r0;
        d1.u("isDebugMode", r0);
        if (com.yy.base.g.f == false) goto L25;
        int r7 = com.yy.hago.xlog.i.a;
    L24:
        com.yy.base.logger.m.v(r7);
        return;
    L25:
        r7 = f();
        if (com.yy.base.logger.m.h() < r7) goto L24;
        return;
    L18:
        if (com.yy.base.utils.g.d() == true) goto L20;
    L7:
        r6 = false;
        goto L9
    }

    public static void o() {
        com.yy.base.logger.m.v(f());
    }

    @Override // com.yy.base.env.i
    public void e(Application r1) {
    }
}
