package com.yy.hiyo.proto.callback;

import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    private static long e;
    private static long f;

    static {
    }

    public static long a() {
        long r0 = e;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return 0;
    }

    public static long b() {
        long r0 = f;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return 0;
    }

    public static void c(long r3) {
        if (r3 < 0) goto L5;
    L9:
        e = r3;
        m.l("DefaultCacheEffectiveTimeUtil", "setDefaultHttpCacheEffectiveTime:%s", new Object[]{String.valueOf(r3)});
        return;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L9;
        throw new RuntimeException("");
    }

    public static void d(long r3) {
        if (r3 < 0) goto L5;
    L9:
        f = r3;
        m.l("DefaultCacheEffectiveTimeUtil", "setDefaultProtoCacheEffectiveTime:%s", new Object[]{String.valueOf(r3)});
        return;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L9;
        throw new RuntimeException("");
    }
}
