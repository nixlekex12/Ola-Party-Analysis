package com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences;

import android.app.Application;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e1;
import com.yy.base.utils.g;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static boolean a = true;
    private static HashMap<e1, e> b;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.SharedPreferences.a$a, reason: collision with other inner class name */
    class C2124a implements e1.d {
        C2124a() {
        }

        @Override // com.yy.base.utils.e1.d
        public int a(String r2, int r3) {
            if (r2 != null) goto L4;
            return 0;
        L4:
            if (r2.contains("ARGO_PREFRENCE") == true) goto L6;
            return 0;
        L6:
            if (r3 <= 50) goto L12;
            return 2;
        L12:
            return 0;
        }

        @Override // com.yy.base.utils.e1.d
        public int b(String r1, int r2) {
            return 0;
        }

        @Override // com.yy.base.utils.e1.d
        public int c(String r4, long r5) {
            if (r5 < 2097152) goto L14;
            if (r4 != null) goto L6;
            return 0;
        L6:
            if (r4.contains("ARGO_PREFRENCE") == false) goto L10;
            i.S("ARGO_PREFRENCE", r5, "0");
            return 1;
        L10:
            if (c1.d() == false) goto L16;
            i.S("prefrence/" + r4, r5, "0");
            return 0;
        L16:
            return 0;
        L14:
            return 0;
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

    class c implements e1.e {
        c() {
        }

        @Override // com.yy.base.utils.e1.e
        public void a(e1 r1, boolean r2) {
        }

        @Override // com.yy.base.utils.e1.e
        public boolean b() {
            if (g.e() == false) goto L5;
        L8:
            return true;
        L5:
            if (com.yy.appbase.unifyconfig.config.opt.task.a.b() > 0) goto L8;
            return false;
        }

        @Override // com.yy.base.utils.e1.e
        public boolean c(e1 r6, Runnable r7, boolean r8) {
            if (com.yy.base.g.d == true) goto L5;
        L46:
            HashMap r9 = a.c();
            monitor-enter(r9);
            a.c().remove(r6);     // Catch: Throwable -> L51
            monitor-exit(r9);     // Catch: Throwable -> L51
            return false;
        L51:
            th = move-exception;
            throw th;
        L5:
            if (com.yy.appbase.account.b.n() <= 0) goto L46;
            if (a.b() == false) goto L46;
            if (g.e() == true) goto L22;
            if (com.yy.appbase.unifyconfig.config.opt.task.a.f() == true) goto L22;
            HashMap r10 = a.c();
            monitor-enter(r10);
            a.c().remove(r6);     // Catch: Throwable -> L18
            monitor-exit(r10);     // Catch: Throwable -> L18
            return false;
        L18:
            th = move-exception;
            throw th;
        L22:
            if (com.yy.base.g.a() != 3) goto L26;
            if (com.yy.base.g.p == true) goto L26;
        L29:
            HashMap r11 = a.c();
            monitor-enter(r11);
            a.c().put(r6, new e(r7, r6.y()));     // Catch: Throwable -> L35
            monitor-exit(r11);     // Catch: Throwable -> L35
            return true;
        L35:
            th = move-exception;
            throw th;
        L26:
            if (com.yy.base.g.a() != 3) goto L28;
        L38:
            HashMap r12 = a.c();
            monitor-enter(r12);
            a.c().remove(r6);     // Catch: Throwable -> L43
            monitor-exit(r12);     // Catch: Throwable -> L43
            return false;
        L43:
            th = move-exception;
            throw th;
        L28:
            if (com.yy.base.g.q == true) goto L38;
            goto L29
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a();
        }
    }

    private static class e {
        Runnable a;
        String b;

        public e(Runnable r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        b = new HashMap(10);
    }

    static /* synthetic */ void a() {
        d();
    }

    static /* synthetic */ boolean b() {
        return a;
    }

    static /* synthetic */ HashMap c() {
        return b;
    }

    private static void d() {
        HashMap<e1, e> r0 = b;
        monitor-enter(r0);
        Iterator<e> r1 = b.values().iterator();     // Catch: Throwable -> L14
    L6:
        if (r1.hasNext() == false) goto L10;
        e r2 = r1.next();     // Catch: Throwable -> L14
        r2.a.run();     // Catch: Throwable -> L14
        if (g.e() == false) goto L6;
        m.l("SharedPreferencesMonitor", "delay write:%s", new Object[]{r2.b});     // Catch: Throwable -> L14
        goto L6
    L10:
        b.clear();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        a = false;
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public static void e() {
        if (d1.g("keysharepref_monitor", true) == false) goto L6;
        e1.F(new C2124a());
        return;
    }

    public static void f(Application r2) {
        u.X(new b(), 15000);
        e1.G(new c());
    }

    public static void g() {
        if (d1.g("keysharepref_monitor", true) == true) goto L6;
        e1.F(null);
        return;
    }

    public static void h() {
        d r0 = new d();
        if (com.yy.base.g.a() != 3) goto L5;
    L7:
        long r1 = 0;
    L8:
        u.r(r0, r1);
        return;
    L5:
        if (com.yy.base.g.q == true) goto L7;
        r1 = 2000;
        goto L8
    }
}
