package com.apm.insight.l;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static void a(Object r1) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.i("npth", String.valueOf(r1));
        return;
    }

    public static void a(String r1) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.w("npth", r1);
        return;
    }

    public static void a(String r1, Object r2) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.i("npth", r1 + " " + r2);
        return;
    }

    public static void a(String r1, Object r2, Throwable r3) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.e("npth", r1 + " " + r2, r3);
        return;
    }

    public static void a(String r1, Throwable r2) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.e("npth", r1 + " NPTH Catch Error", r2);
        return;
    }

    public static void a(Throwable r2) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.e("npth", "NPTH Catch Error", r2);
        return;
    }

    public static void b(Object r0) {
        com.apm.insight.i.i().isDebugMode();
    }

    public static void b(Throwable r2) {
        if (com.apm.insight.i.i().isDebugMode() == false) goto L6;
        Log.w("npth", "NPTH Catch Error", r2);
        return;
    }
}
