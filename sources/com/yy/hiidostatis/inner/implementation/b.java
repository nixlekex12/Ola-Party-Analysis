package com.yy.hiidostatis.inner.implementation;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiidostatis.inner.util.hdid.i;
import com.yy.hiidostatis.inner.util.k;
import com.yy.hiidostatis.inner.util.n;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static final Object a = null;
    private static final Object b = null;
    private static String c;
    private static final Object d = null;

    static {
        a = new Object();
        b = new Object();
        d = new Object();
    }

    public static String a(String r1, String r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        r0.append(r2);
        r0.append("HiidoYYSystem");
        String r3 = r0.toString();
        r0.setLength(0);
        return com.yy.hiidostatis.inner.util.cipher.c.h(r3).toLowerCase(Locale.getDefault());
    L5:
        return null;
    }

    public static com.yy.hiidostatis.inner.b b(Context r2, com.yy.hiidostatis.inner.b r3, String r4, String r5) {
        d(r3, r4);
        r3.h("imei", f(r2));
        r3.h("imei1", g(r2));
        r3.h("mac", h(r2));
        r3.f("net", com.yy.hiidostatis.inner.util.a.t(r2));
        r3.h("act", r4);
        r3.h("sdkver", r5);
        r3.f("sys", 2);
        r3.h("arid", e(r2));
        r3.h("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(r2));
        r3.h("opid", com.yy.hiidostatis.inner.util.hdid.c.a(r2));
        r3.h("imc", String.format("%s,%s", new Object[]{com.yy.hiidostatis.inner.util.a.l(r2), com.yy.hiidostatis.inner.util.a.q(r2)}));
        r3.h("imsi", com.yy.hiidostatis.inner.util.a.m(r2));
        r3.h("idfv", i.a(r2));
        return r3;
    }

    public static void c(Context r2, com.yy.hiidostatis.inner.b r3) {
        r3.h("sjp", com.yy.hiidostatis.inner.util.a.B(r2));
        r3.h("sjm", com.yy.hiidostatis.inner.util.a.A(r2));
        r3.h("mbos", com.yy.hiidostatis.inner.util.a.v());
        r3.h("mbl", com.yy.hiidostatis.inner.util.a.n());
        r3.h("sr", com.yy.hiidostatis.inner.util.a.z(r2));
        r3.h("ntm", com.yy.hiidostatis.inner.util.a.u(r2));
    }

    public static com.yy.hiidostatis.inner.b d(com.yy.hiidostatis.inner.b r2, String r3) {
        String r0 = String.valueOf(n.q());
        r2.h("act", r3);
        r2.h(CrashHianalyticsData.TIME, r0);
        r2.h("key", a(r3, r0));
        r2.h("guid", k.a());
        return r2;
    }

    public static String e(Context r4) {
        if (n.c(c) == false) goto L5;
        String r0 = com.yy.hiidostatis.inner.util.c.b().d(r4, "PREF_ARID", null);
        c = r0;
        if (n.c(r0) == false) goto L9;
        Object r1 = d;
        monitor-enter(r1);
    L23:
        th = move-exception;
        throw th;
    L13:
        if (n.c(c) == true) goto L17;
        String r5 = c;     // Catch: Throwable -> L23
        monitor-exit(r1);     // Catch: Throwable -> L23
        return r5;
    L17:
        String r2 = com.yy.hiidostatis.inner.util.a.b(r4);     // Catch: Throwable -> L23
        c = r2;     // Catch: Throwable -> L23
        if (n.c(r2) == true) goto L20;
        com.yy.hiidostatis.inner.util.c.b().h(r4, "PREF_ARID", c);     // Catch: Throwable -> L23
    L20:
        monitor-exit(r1);     // Catch: Throwable -> L23
        return c;
    L9:
        return c;
    L5:
        return c;
    }

    public static String f(Context r0) {
        return "";
    }

    public static String g(Context r0) {
        return "";
    }

    public static String h(Context r0) {
        return "";
    }
}
