package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SafePrintException {
    public SafePrintException() {
    }

    private static boolean a(String r10) {
        String[] r0 = {"java.io.FileNotFoundException", "java.util.jar.JarException", "java.util.MissingResourceException", "java.security.acl.NotOwnerException", "java.util.ConcurrentModificationException", "javax.naming.InsufficientResourcesException", "java.net.BindException", "java.lang.OutOfMemoryError", "java.lang.StackOverflowError", "java.sql.SQLException"};
        int r2 = 0;
    L4:
        if (r2 >= 10) goto L10;
        if (r10.contains(r0[r2]) == true) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public static String getStackTrace(String r4, Throwable r5) {
        StringBuilder r0 = new StringBuilder();
        if (TextUtils.isEmpty(r4) == true) goto L5;
        r0.append(r4);
        r0.append(" ");
    L5:
        r0.append("Exception: ");
        r0.append(r5.getClass().getName());
        r0.append('\n');
        if (a(r5.getClass().getCanonicalName()) == true) goto L14;
        StackTraceElement[] r6 = r5.getStackTrace();
        if (r6 != null) goto L10;
        r0.append("Stack trace is NULL!");
        r0.append('\n');
        goto L14
    L10:
        int r1 = r6.length;
        int r2 = 0;
    L11:
        if (r2 >= r1) goto L14;
        r0.append(r6[r2].toString());
        r0.append('\n');
        r2 = r2 + 1;
    L14:
        return r0.toString();
    }

    public static void print(String r0, String r1, Throwable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        Log.w(r0, getStackTrace(r1, r2));
    }
}
