package com.tradplus.crosspro.ui.util;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class CommonLogUtil {
    private static boolean DBG_D;
    private static boolean DBG_E;
    private static boolean DBG_I;
    private static boolean DBG_LOG_E;
    public static boolean DBG_THROWEXCETON;
    public static boolean DBG_TOAST;
    private static boolean DBG_V;
    private static boolean DBG_W;

    static {
    }

    private CommonLogUtil() {
    }

    public static void d(String r0, String r1) {
    }

    public static void d(String r0, String r1, Throwable r2) {
    }

    public static void e(String r1, String r2) {
        if (DBG_E == false) goto L6;
        Log.e(r1, r2);
        return;
    }

    public static void e(String r1, String r2, Throwable r3) {
        if (DBG_E == false) goto L6;
        Log.e(r1, r2, r3);
        return;
    }

    public static void i(String r1, String r2) {
        if (DBG_I == false) goto L6;
        Log.i(r1, r2);
        return;
    }

    public static void i(String r1, String r2, Throwable r3) {
        if (DBG_I == false) goto L6;
        Log.i(r1, r2, r3);
        return;
    }

    public static void v(String r0, String r1) {
    }

    public static void v(String r0, String r1, Throwable r2) {
    }

    public static void w(String r1, String r2) {
        if (DBG_W == false) goto L6;
        Log.w(r1, r2);
        return;
    }

    public static void w(String r1, String r2, Throwable r3) {
        if (DBG_W == false) goto L6;
        Log.w(r1, r2, r3);
        return;
    }

    public static void w(String r1, Throwable r2) {
        if (DBG_W == false) goto L6;
        Log.w(r1, r2);
        return;
    }
}
