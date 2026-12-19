package com.yy.hiidostatis.inner.util.hdid;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public f() {
    }

    public static long a(Context r2) {
        return b(r2).g;
    }

    private static d b(Context r1) {
        return DeviceManagerV2.instance.getDevice(r1);
    }

    public static int c(Context r0) {
        return b(r0).h;
    }

    public static String d(Context r0) {
        return b(r0).a;
    }

    public static String e(Context r0) {
        return b(r0).i;
    }

    public static String f(Context r0) {
        return b(r0).d;
    }
}
