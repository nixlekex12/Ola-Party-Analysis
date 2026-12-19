package com.yy.hiyo.module.performancemonitor.perfcollect.memorythread;

import android.os.SystemClock;
import com.yy.appbase.util.i;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static String a = "com.appsflyer.internal.w";
    private static volatile Class b;
    private static volatile long c;
    private static com.yy.base.taskexecutor.f d;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.a$a, reason: collision with other inner class name */
    class C2137a implements com.yy.base.taskexecutor.f {
        C2137a() {
        }

        @Override // com.yy.base.taskexecutor.f
        public boolean a(Runnable r11) {
            if (g.e() == false) goto L5;
        L14:
            Class<?> r0 = r11.getClass();
            if (a.a() == null) goto L30;
            if (g.e() == false) goto L20;
            m.l("AppsFlyerIntercept", "intercept:%s, interceptClass:%s, className:%s", new Object[]{r11, r0, r0.getName()});
        L20:
            if (r0 != a.a()) goto L28;
            long r1 = SystemClock.uptimeMillis();
            if ((r1 - a.c()) < 100) goto L24;
            a.d(r1);
            goto L28
        L24:
            if (g.e() == false) goto L26;
            i.a("AppsFlyerIntercept");
            m.l("AppsFlyerIntercept", "happen intercept:%s", new Object[]{r11});
        L26:
            return true;
        L28:
            return false;
        L30:
            if (a.f(r11, r0).startsWith(a.e()) == false) goto L33;
            a.b(r0);
            a.d(SystemClock.uptimeMillis());
        L33:
            if (g.e() == false) goto L35;
            m.l("AppsFlyerIntercept", "intercept:%s, class:%s, className:%s", new Object[]{r11, r0, r0.getName()});
        L35:
            return false;
        L5:
            if (l.w() > 3) goto L7;
        L13:
            return false;
        L7:
            if (l.K() == true) goto L13;
            if (l.J() == true) goto L13;
            if (com.yy.appbase.unifyconfig.config.opt.crash.a.c() == false) goto L13;
            goto L13
        }
    }

    static {
        d = new C2137a();
    }

    static /* synthetic */ Class a() {
        return b;
    }

    static /* synthetic */ Class b(Class r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ long c() {
        return c;
    }

    static /* synthetic */ long d(long r0) {
        c = r0;
        return r0;
    }

    static /* synthetic */ String e() {
        return a;
    }

    static /* synthetic */ String f(Runnable r0, Class r1) {
        return g(r0, r1);
    }

    private static String g(Runnable r1, Class r2) {
        String r3 = r2.getName();
        if (p1.E(r3) == false) goto L5;
        r3 = r1.toString();
    L5:
        if (r3 != null) goto L8;
        return "";
    L8:
        return r3;
    }

    public static com.yy.base.taskexecutor.f h() {
        if (g.e() == false) goto L6;
        m.l("AppsFlyerIntercept", "getExecuteIntercepter!", new Object[0]);
    L6:
        return d;
    }
}
