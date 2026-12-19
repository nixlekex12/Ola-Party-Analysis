package com.yy.base.utils;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static String a() {
        return "1.13.0";
    }

    public static String b() {
        return "hago-party_release_maint";
    }

    public static int c() {
        return 3254;
    }

    public static boolean d() {
        return false;
    }

    public static boolean e() {
        if (com.yy.base.env.m.e == false) goto L5;
        return false;
    L5:
        int r0 = com.yy.base.env.m.b;
        if (r0 != 0) goto L9;
        return false;
    L9:
        if (r0 != 1) goto L11;
        return true;
    L11:
        return false;
    }
}
