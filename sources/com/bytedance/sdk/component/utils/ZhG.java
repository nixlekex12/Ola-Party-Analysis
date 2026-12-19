package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ZhG {
    public ZhG() {
    }

    public static Class<?> pvs(String r2) {
        return Class.forName(r2, true, pvs());
    L5:
        return Class.forName(r2, true, ZhG.class.getClassLoader());
    L7:
        return Class.forName(r2);
    L9:
        return null;
    }

    private static ClassLoader pvs() {
        ClassLoader r0 = Thread.currentThread().getContextClassLoader();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return ZhG.class.getClassLoader();
    }

    public static Method pvs(String r2, String r3, Class<?>... r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L17;
        Class<?> r5 = pvs(r2);     // Catch: Throwable -> L12
        if (r5 == null) goto L16;
        return r5.getMethod(r3, r4);
    L16:
        return null;
    L18:
        return null;
    L17:
        return null;
    }
}
