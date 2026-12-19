package com.dw.android.itna;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class DwItna {
    private static boolean a = false;
    private static int b = 0;
    private static String c = "";
    private static String d = "";
    private static boolean e = true;

    static {
        com.yy.hiyo.aab.aop.a.d("androiditna");     // Catch: Throwable -> L5
        a = true;     // Catch: Throwable -> L5
        b = 0;     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        a = false;
        b = 1;
        Log.e("ipl", "load itna fail, " + th);
    }

    public DwItna() {
    }

    private static native byte[] JavaItnaExec(Context r0, byte[] r1, String r2, String r3, String r4, String r5, int r6, int r7);

    private static native boolean a(Context r0);

    public static native synchronized byte[] b(Context r0, byte[] r1);

    public static native synchronized byte[] c(Context r0, byte[] r1, String r2, int r3, int r4);

    public static native int d();

    public static native boolean e(boolean r0);

    public static native void f(String r0);

    public static native void g(String r0);

    public static native int x1(int r0, double[] r1);

    public static native String x4();
}
