package com.yy.abtest.utils;

import com.yy.abtest.h;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static h a;

    static {
    }

    public static void a(String r2) {
        h r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.debug("YYABTestSDK", r2);
    }

    public static void b(String r2) {
        h r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.error("YYABTestSDK", r2);
    }

    public static void c(String r2) {
        h r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.info("YYABTestSDK", r2);
    }

    public static void d(h r0) {
        a = r0;
    }

    public static void e(String r2) {
        h r0 = a;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.warn("YYABTestSDK", r2);
    }
}
