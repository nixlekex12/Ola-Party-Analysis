package com.ycloud.player.pragma;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DebugLog {
    public DebugLog() {
    }

    public static int d(String r0, String r1) {
        return Log.d(r0, r1);
    }

    public static int d(String r0, String r1, Throwable r2) {
        return Log.d(r0, r1, r2);
    }

    public static int dfmt(String r1, String r2, Object... r3) {
        return Log.d(r1, String.format(Locale.US, r2, r3));
    }

    public static int e(String r0, String r1) {
        return Log.e(r0, r1);
    }

    public static int e(String r0, String r1, Throwable r2) {
        return Log.e(r0, r1, r2);
    }

    public static int efmt(String r1, String r2, Object... r3) {
        return Log.e(r1, String.format(Locale.US, r2, r3));
    }

    public static int i(String r0, String r1) {
        return Log.i(r0, r1);
    }

    public static int i(String r0, String r1, Throwable r2) {
        return Log.i(r0, r1, r2);
    }

    public static int ifmt(String r1, String r2, Object... r3) {
        return Log.i(r1, String.format(Locale.US, r2, r3));
    }

    public static void printCause(Throwable r1) {
        Throwable r0 = r1.getCause();
        if (r0 == null) goto L5;
        r1 = r0;
    L5:
        printStackTrace(r1);
    }

    public static void printStackTrace(Throwable r0) {
    }

    public static int v(String r0, String r1) {
        return Log.v(r0, r1);
    }

    public static int v(String r0, String r1, Throwable r2) {
        return Log.v(r0, r1, r2);
    }

    public static int vfmt(String r1, String r2, Object... r3) {
        return Log.v(r1, String.format(Locale.US, r2, r3));
    }

    public static int w(String r0, String r1) {
        return Log.w(r0, r1);
    }

    public static int w(String r0, String r1, Throwable r2) {
        return Log.w(r0, r1, r2);
    }

    public static int wfmt(String r1, String r2, Object... r3) {
        return Log.w(r1, String.format(Locale.US, r2, r3));
    }
}
