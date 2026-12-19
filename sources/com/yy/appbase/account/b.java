package com.yy.appbase.account;

import android.content.SharedPreferences;
import android.text.format.DateUtils;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.g1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static volatile long a = 0;
    private static volatile int b = 0;
    private static volatile boolean c = false;
    private static volatile String d = "";
    private static volatile String e = "";
    private static boolean f = false;
    private static String g = null;
    private static int h = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.c().equals(b.a()) == true) goto L6;
            b.d();
            b.e();
            m.l("AccountUtil", "lastLoginTimeKey", new Object[0]);
            d1.x(b.c(), System.currentTimeMillis());
            b.b(b.c());
            return;
        }
    }

    static {
    }

    public static void A(String r0) {
        e = r0;
    }

    public static void B(String r1) {
        if (r1 == null) goto L5;
        d = r1.toUpperCase(Locale.US);
        return;
    }

    public static void C(int r0) {
        h = r0;
    }

    public static void D() {
        u.q(new a());
    }

    private static void E() {
        long r0 = i();
        if (DateUtils.isToday(r0) == false) goto L5;
        return;
    L5:
        String r2 = h();
        if (DateUtils.isToday(new Date(r0).getTime() + 86400000) == false) goto L8;
        d1.w(r2, d1.l(h(), 0) + 1);
        return;
    L8:
        d1.w(r2, 1);
    }

    private static void F() {
        long r0 = i();
        if (r0 <= 0) goto L9;
        int r1 = (int) ((System.currentTimeMillis() - r0) / 86400000);
        m.l("AccountUtil", "updateIsSevenDayNoLogin days = %d", new Object[]{Integer.valueOf(r1)});
        if (r1 <= 6) goto L7;
        f = true;
        return;
    L7:
        f = false;
        return;
    }

    public static void G(long r9) {
        m.l("AccountUtil", "updateRegisterTimes: " + r9, new Object[0]);
        if (l() != 0) goto L6;
        m.l("AccountUtil", "updateRegisterTimes: " + r9, new Object[0]);
        d1.x(x(), r9);
        z.i().l(y.a(a0.T));
        return;
    }

    public static void H(long r1) {
        a = r1;
        m.l("AccountUtil", "uid:%s", new Object[]{Long.valueOf(r1)});
    }

    static /* synthetic */ String a() {
        return g;
    }

    static /* synthetic */ String b(String r0) {
        g = r0;
        return r0;
    }

    static /* synthetic */ String c() {
        return j();
    }

    static /* synthetic */ void d() {
        F();
    }

    static /* synthetic */ void e() {
        E();
    }

    public static SharedPreferences f() {
        return g1.a.e(g.b, String.valueOf(n()), 0);
    }

    public static int g() {
        return d1.l(h(), 1);
    }

    private static String h() {
        return "continuous_login_count" + a;
    }

    public static long i() {
        String r0 = j();
        if (d1.e(r0) == false) goto L6;
        return d1.m(r0);
    L6:
        return g1.d().getLong(r0, 0);
    }

    private static String j() {
        return "last_login_time" + a;
    }

    public static String k() {
        if (b == 10) goto L6;
        return "other";
    L6:
        return d1.p("key_login_channel", "other");
    }

    public static long l() {
        String r0 = x();
        if (d1.e(r0) == false) goto L6;
        return d1.m(r0);
    L6:
        return g1.d().getLong(r0, 0);
    }

    public static int m() {
        return h;
    }

    public static long n() {
        return a;
    }

    public static int o() {
        return b;
    }

    public static boolean p() {
        if (b != 7) goto L5;
    L6:
        return true;
    L5:
        if (d1.g("key_zalo_accout_bind_" + a, false) == true) goto L6;
        return false;
    }

    public static boolean q() {
        long r0 = l();
        long r2 = System.currentTimeMillis();
        if (r2 > r0) goto L5;
        return true;
    L5:
        if ((r2 - r0) <= 86400000) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean r() {
        if (b != 10) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean s() {
        if (c == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.appbase.envsetting.a.j().n() == true) goto L8;
        return false;
    }

    public static boolean t() {
        if (b != 1) goto L5;
        return false;
    L5:
        if (e0.k() == false) goto L7;
    L8:
        return true;
    L7:
        if (g.f == true) goto L8;
        return false;
    }

    public static boolean u() {
        if (DateUtils.isToday(l()) == false) goto L5;
    L8:
        return true;
    L5:
        if (com.yy.appbase.envsetting.a.j().n() == true) goto L8;
        return false;
    }

    public static String v() {
        return e;
    }

    public static String w() {
        return d;
    }

    private static String x() {
        return "register_time_" + a;
    }

    public static void y(int r0) {
        b = r0;
    }

    public static void z(boolean r3) {
        m.l("AccountUtil", "setNewRegister: " + r3, new Object[0]);
        c = r3;
        if (r3 == false) goto L6;
        d1.x(x(), System.currentTimeMillis());
        return;
    }
}
