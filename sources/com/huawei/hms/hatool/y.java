package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class y {
    public static z a;

    static {
        a = new z();
    }

    public static void a(int r1) {
        a.a(r1);
    }

    public static void a(String r2, String r3) {
        if (a() == false) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        a.b(3, r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public static void a(String r1, String r2, Object... r3) {
        if (c() == false) goto L8;
        if (r1 == null) goto L9;
        if (r2 == null) goto L10;
        String r4 = String.format(r2, r3);
        a.b(4, r1, r4);
        return;
    L10:
        return;
    L9:
        return;
    }

    public static boolean a() {
        return a.b(3);
    }

    public static void b(String r2, String r3) {
        if (b() == false) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        a.b(6, r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public static void b(String r0, String r1, Object... r2) {
        d(r0, String.format(r1, r2));
    }

    public static boolean b() {
        return a.b(6);
    }

    public static void c(String r2, String r3) {
        if (c() == false) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        a.b(4, r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public static boolean c() {
        return a.b(4);
    }

    public static void d(String r2, String r3) {
        if (r2 == null) goto L6;
        if (r3 == null) goto L7;
        a.b(4, r2, r3);
        return;
    L7:
        return;
    }

    public static boolean d() {
        return a.b(5);
    }

    public static void e(String r2, String r3) {
        if (r2 == null) goto L6;
        if (r3 == null) goto L7;
        a.b(5, r2, r3);
        return;
    L7:
        return;
    }

    public static void f(String r2, String r3) {
        if (d() == false) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        a.b(5, r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }
}
