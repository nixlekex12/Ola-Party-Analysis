package com.yy.hiyo.module.performancemonitor.perfcollect.generalmonitor;

import android.os.SystemClock;
import com.huawei.hms.android.HwBuildEx;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static c a;
    private static c b;
    private static c c;
    private static c d;
    private static g e;
    private static Runnable f;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("HighFrequencyMonitor", "removeTimeoutItems", new Object[0]);
            long r0 = SystemClock.uptimeMillis();
            c.a(b.a(), r0);
            c.a(b.b(), r0);
            c.a(b.c(), r0);
            c.a(b.d(), r0);
            b.f().execute(b.e());
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.generalmonitor.b$b, reason: collision with other inner class name */
    private static class C2134b {
        public int a;
        public String b;
        public long c;
        public int d;

        private C2134b() {
        }

        /* synthetic */ C2134b(a r1) {
            this();
        }
    }

    private static class c {
        private int a;
        private int b;
        private HashMap<String, C2134b> c;

        public c(int r1, int r2) {
            this.b = r2;
            this.a = r1;
        }

        static /* synthetic */ void a(c r0, long r1) {
            r0.e(r1);
        }

        static /* synthetic */ boolean b(c r0, int r1, String r2, String r3) {
            return r0.d(r1, r2, r3);
        }

        private void c(C2134b r5, long r6, int r8) {
            String r0 = com.yy.base.monitor.c.a.b(r5.a);
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagoperf");
            r1.h("sfield", r0);
            r1.h("sfieldtwo", r5.b);
            if (b.c() == this) goto L5;
        L7:
            r1.f("ifield", r8);
            r1.g("ifieldtwo", r6);
            r1.h("perftype", "HighFrequency_Action");
            i.M(r1);
            m.d("HighFrequencyMonitor", "happen highFrequency action:%s %s, num:%d, inTime:%d", new Object[]{r0, r5.b, Integer.valueOf(r8), Integer.valueOf((int) r6)});
            m.e("HighFrequencyMonitor", new RuntimeException(r0 + " " + r5.b));
            return;
        L5:
            if (com.yy.base.utils.g.e() == false) goto L7;
            r1.h("sfieldthree", m.i(new RuntimeException("")));
            goto L7
        }

        private boolean d(int r7, String r8, String r9) {
            if (r8 == null) goto L4;
            String r0 = r8;
        L6:
            if (p1.G(r9) == false) goto L9;
            r0 = r8 + "_" + r9;
        L9:
            if (p1.E(r0) == false) goto L11;
            return false;
        L11:
            int r10 = r8.indexOf("?");
            if (r10 <= 0) goto L14;
            r0 = r0.substring(0, r10);
        L14:
            monitor-enter(this);
        L33:
            th = move-exception;
            throw th;
        L16:
            if (this.c != null) goto L18;
            this.c = new HashMap(CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: Throwable -> L33
        L18:
            C2134b r11 = this.c.get(r0);     // Catch: Throwable -> L33
            if (r11 != null) goto L22;
            C2134b r12 = new C2134b(null);     // Catch: Throwable -> L33
            r12.a = r7;     // Catch: Throwable -> L33
            r12.b = r0;     // Catch: Throwable -> L33
            r12.d = 1;     // Catch: Throwable -> L33
            r12.c = SystemClock.uptimeMillis();     // Catch: Throwable -> L33
            this.c.put(r0, r12);     // Catch: Throwable -> L33
        L31:
            monitor-exit(this);     // Catch: Throwable -> L33
            return false;
        L22:
            if (r11.a != r7) goto L31;
            r11.d++;     // Catch: Throwable -> L33
            long r2 = SystemClock.uptimeMillis() - r11.c;     // Catch: Throwable -> L33
            if (r2 <= this.a) goto L27;
            this.c.remove(r11.b);     // Catch: Throwable -> L33
            goto L31
        L27:
            if (r11.d <= this.b) goto L31;
            this.c.remove(r11.b);     // Catch: Throwable -> L33
            c(r11, r2, r11.d);     // Catch: Throwable -> L33
            monitor-exit(this);     // Catch: Throwable -> L33
            return true;
        L4:
            r0 = "";
            goto L6
        }

        private void e(long r9) {
            monitor-enter(this);
            HashMap<String, C2134b> r0 = this.c;     // Catch: Throwable -> L26
            if (r0 != null) goto L6;
        L24:
            monitor-exit(this);     // Catch: Throwable -> L26
            return;
        L6:
            if (r0.isEmpty() == true) goto L24;
            Set<String> r1 = this.c.keySet();     // Catch: Throwable -> L26
            ArrayList r2 = new ArrayList();     // Catch: Throwable -> L26
            Iterator<String> r3 = r1.iterator();     // Catch: Throwable -> L26
        L10:
            if (r3.hasNext() == false) goto L17;
            String r4 = r3.next();     // Catch: Throwable -> L26
            C2134b r5 = this.c.get(r4);     // Catch: Throwable -> L26
            if (r5 == null) goto L10;
            if ((r9 - r5.c) <= this.a) goto L10;
            r2.add(r4);     // Catch: Throwable -> L26
            goto L10
        L17:
            if (r2.isEmpty() == true) goto L22;
            Iterator r10 = r2.iterator();     // Catch: Throwable -> L26
        L20:
            if (r10.hasNext() == false) goto L22;
            this.c.remove((String) r10.next());     // Catch: Throwable -> L26
        L22:
            monitor-exit(this);     // Catch: Throwable -> L26
            return;
        L26:
            th = move-exception;
            throw th;
        }
    }

    static /* synthetic */ c a() {
        return c;
    }

    static /* synthetic */ c b() {
        return b;
    }

    static /* synthetic */ c c() {
        return a;
    }

    static /* synthetic */ c d() {
        return d;
    }

    static /* synthetic */ Runnable e() {
        return f;
    }

    static /* synthetic */ g f() {
        return e;
    }

    public static void g() {
        if (com.yy.base.utils.g.e() == false) goto L11;
        boolean r0 = d1.g("pageautoswitch", false);
        boolean r2 = d1.g("pageautovoiceswitch", false);
        if (r0 == true) goto L9;
        if (r2 == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.g.d() == false) goto L11;
        return;
    L9:
        return;
    L11:
        if (com.yy.base.utils.g.e() == false) goto L16;
        c = new c(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 100);
        b = new c(3000, 30);
        a = new c(3000, 100);
        d = new c(60000, 30);
        e = u.h(5000, false);
        a r1 = new a();
        f = r1;
        e.execute(r1);
        return;
    }

    private static void h(int r2, int r3, String r4, String r5) {
        if (r2 == 1) goto L7;
        if (r2 == 20) goto L7;
    L11:
        c r0 = a;
        if (r0 == null) goto L19;
        boolean r1 = c.b(r0, r2, r4, r5);
        if (com.yy.base.utils.g.e() == false) goto L19;
        if (r1 == false) goto L19;
        if (com.yy.base.g.f == true) goto L19;
    L19:
        c r6 = b;
        if (r6 == null) goto L23;
        if (r2 == 6) goto L23;
        c.b(r6, r2, r4, r5);
    L23:
        c r7 = c;
        if (r7 == null) goto L27;
        if (r2 == 6) goto L27;
        c.b(r7, r2, r4, r5);
    L27:
        c r8 = d;
        if (r8 != null) goto L30;
        return;
    L30:
        if (r2 != 100) goto L40;
        boolean r9 = c.b(r8, r2, r4, r5);
        if (com.yy.base.utils.g.e() == false) goto L41;
        if (r9 == true) goto L35;
        return;
    L35:
        if (r3 == 2) goto L38;
        return;
    L38:
        throw new RuntimeException("Proto_Resend发现高频操作，60秒执行超过30次，需要评估是否可以优化:" + r4);
    L41:
        return;
    L40:
        return;
    L7:
        if (p1.G(r4) == false) goto L11;
        if (r4.contains("/ymicro/api") == false) goto L11;
    }

    public static void i(com.yy.base.monitor.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        h(r3.d(), r3.b(), r3.e(), r3.c());
    }
}
