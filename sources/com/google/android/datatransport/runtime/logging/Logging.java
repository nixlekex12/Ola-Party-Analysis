package com.google.android.datatransport.runtime.logging;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class Logging {
    private Logging() {
    }

    private static String concatTag(String r1, String r2) {
        String r3 = r1 + r2;
        if (r3.length() > 23) goto L5;
        return r3;
    L5:
        return r3.substring(0, 23);
    }

    public static void d(String r0, String r1) {
        Log.isLoggable(getTag(r0), 3);
    }

    public static void d(String r0, String r1, Object r2) {
        Log.isLoggable(getTag(r0), 3);
    }

    public static void d(String r0, String r1, Object r2, Object r3) {
        Log.isLoggable(getTag(r0), 3);
    }

    public static void d(String r0, String r1, Object... r2) {
        Log.isLoggable(getTag(r0), 3);
    }

    public static void e(String r1, String r2, Throwable r3) {
        String r4 = getTag(r1);
        if (Log.isLoggable(r4, 6) == false) goto L6;
        Log.e(r4, r2, r3);
        return;
    }

    private static String getTag(String r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        return concatTag("TRuntime.", r3);
    L7:
        return "TRuntime." + r3;
    }

    public static void i(String r2, String r3, Object r4) {
        String r5 = getTag(r2);
        if (Log.isLoggable(r5, 4) == false) goto L6;
        Log.i(r5, String.format(r3, new Object[]{r4}));
        return;
    }

    public static void w(String r2, String r3, Object r4) {
        String r5 = getTag(r2);
        if (Log.isLoggable(r5, 5) == false) goto L6;
        Log.w(r5, String.format(r3, new Object[]{r4}));
        return;
    }
}
