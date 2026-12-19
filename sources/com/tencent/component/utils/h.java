package com.tencent.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private static Class<?> a;
    private static Method b;

    static {
        Class<?> r1 = Class.forName("android.os.SystemProperties");     // Catch: Throwable -> L5
        a = r1;     // Catch: Throwable -> L5
        b = r1.getDeclaredMethod("get", new Class[]{String.class, String.class});     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        d.n("PropertyUtils", th);
    }

    public static String a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return r2;
    L6:
        return b(r1, r2);
    }

    private static String b(String r4, String r5) {
        Class<?> r0 = a;
        if (r0 == null) goto L15;
        Method r1 = b;
        if (r1 != null) goto L13;
        return r5;
    L13:
        return (String) r1.invoke(r0, new Object[]{r4, r5});
    L10:
        th = move-exception;
        d.n("PropertyUtils", th);
        return r5;
    L15:
        return r5;
    }
}
