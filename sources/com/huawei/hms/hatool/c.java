package com.huawei.hms.hatool;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static void a(String r0, String r1, long r2) {
        k r3 = h(r0, r1);
        if (r3 == null) goto L6;
        r3.a(r2);
        return;
    }

    public static boolean a(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        return r2.a();
    }

    public static int b(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return 7;
    L5:
        return r2.d();
    }

    public static boolean c(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return true;
    L5:
        return r2.g();
    }

    public static String d(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.f();
    }

    public static boolean e(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.i();
    }

    public static String f(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.h();
    }

    public static String g(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.n();
    }

    public static k h(String r1, String r2) {
        m r3 = i.c().a(r1);
        if (r3 != null) goto L5;
        return null;
    L5:
        if ("alltype".equals(r2) == false) goto L11;
        k r4 = r3.a("oper");
        if (r4 == null) goto L9;
        return r4;
    L9:
        return r3.a("maint");
    L11:
        return r3.a(r2);
    }

    public static Map<String, String> i(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.k();
    }

    public static long j(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.l();
    }

    public static int k(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return 10;
    L5:
        return r2.b();
    }

    public static String l(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.o();
    }

    public static String m(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.q();
    }

    public static String n(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.m();
    }

    public static String o(String r0, String r1) {
        k r2 = h(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.p();
    }
}
