package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static String a(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.a();
    }

    public static boolean b(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.e() == false) goto L7;
        return true;
    }

    public static j c(String r1, String r2) {
        m r3 = i.c().a(r1);
        if (r3 == null) goto L8;
        k r4 = r3.a(r2);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.j();
    L8:
        return null;
    }

    public static String d(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.b();
    }

    public static boolean e(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.f() == false) goto L7;
        return true;
    }

    public static boolean f(String r1, String r2) {
        m r3 = i.c().a(r1);
        if (r3 == null) goto L8;
        k r4 = r3.a(r2);
        if (r4 != null) goto L7;
        return false;
    L7:
        return r4.c();
    L8:
        return false;
    }

    public static String g(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.d();
    }

    public static boolean h(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.g() == false) goto L7;
        return true;
    }

    public static boolean i(String r1, String r2) {
        m r3 = i.c().a(r1);
        if (r3 == null) goto L8;
        k r4 = r3.a(r2);
        if (r4 != null) goto L7;
        return false;
    L7:
        return r4.e();
    L8:
        return false;
    }

    public static String j(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
        return "";
    L5:
        return r2.c();
    }

    public static boolean k(String r0, String r1) {
        j r2 = c(r0, r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.h() == false) goto L7;
        return true;
    }
}
