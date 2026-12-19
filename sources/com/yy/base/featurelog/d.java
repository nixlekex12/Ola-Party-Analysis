package com.yy.base.featurelog;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static void a(String r0, String r1, Object... r2) {
        m.d(c(r0), r1, r2);
    }

    public static void b(String r0, String r1, Object... r2) {
        m.l(c(r0), r1, r2);
    }

    private static String c(String r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public static void d(String r0, String r1, Object... r2) {
        m.w(c(r0), r1, r2);
    }
}
