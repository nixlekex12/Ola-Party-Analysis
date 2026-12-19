package com.yy.appbase.http.utils;

import com.yy.base.g;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class LogUtil {
    public LogUtil() {
    }

    public static void d(Object r0, String r1) {
        boolean r2 = g.a;
    }

    public static void d(Object r0, String r1, Object... r2) {
        boolean r3 = g.a;
    }

    public static void e(Object r1, String r2) {
        if (g.f == false) goto L6;
        m.d(r1, r2, new Object[0]);
        return;
    }

    public static void e(Object r1, String r2, Object... r3) {
        if (g.f == false) goto L6;
        m.d(r1, r2, r3);
        return;
    }

    public static void i(Object r1, String r2) {
        if (g.f == false) goto L6;
        m.l(r1, r2, new Object[0]);
        return;
    }

    public static void i(Object r0, String r1, Object... r2) {
        m.l(r0, r1, r2);
    }

    public static boolean isLogEnable() {
        return g.f;
    }
}
