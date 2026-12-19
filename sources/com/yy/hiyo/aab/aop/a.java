package com.yy.hiyo.aab.aop;

import com.yy.base.utils.filestorage.b;
import com.yy.base.utils.p1;
import com.yy.hiyo.aab.h;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String a;

    static {
    }

    public static String a() {
        com.yy.hiyo.aab.a.c("AopInjectUtils", "getCppLibPath cppLibPath=" + a, new Object[0]);
        if (p1.E(a) == false) goto L8;
        String r0 = b.l().t(true, "dfmCppLibPath");
        a = r0;
        if (p1.G(r0) == false) goto L8;
        com.yy.hiyo.aab.a.c("AopInjectUtils", "getCppLibPath cppLibPath from file=" + a, new Object[0]);
    L8:
        return a;
    }

    public static String b() {
        return a;
    }

    public static void c(String r1) {
        h.a.a(r1);
    }

    public static void d(String r1) {
        h.a.b(r1);
    }

    public static void e(String r4) {
        com.yy.hiyo.aab.a.c("AopInjectUtils", "setCppLibPath path=" + r4, new Object[0]);
        if (p1.E(r4) == false) goto L5;
        com.yy.hiyo.aab.a.d("AopInjectUtils", "setCppLibPath path is empty", new Object[0]);
    L5:
        a = r4;
        b.l().D(true, r4, "dfmCppLibPath");
    }
}
