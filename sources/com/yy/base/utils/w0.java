package com.yy.base.utils;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes5.dex */
public class w0 {
    private static float a;
    private static Point b;
    private static boolean c;

    static {
    }

    public static void a() {
        b = null;
    }

    public static float b(float r2, Context r3) {
        float r0 = a;
        if (r0 <= 0.0f) goto L7;
        return r2 * r0;
    L7:
        if (r3 == null) goto L9;
        float r4 = r3.getResources().getDisplayMetrics().densityDpi / 160.0f;     // Catch: Exception -> L13
        a = r4;     // Catch: Exception -> L13
        return r2 * r4;
    L13:
        e = move-exception;
        Log.e("ResolutionUtils", "Empty Catch on convertDpToPixel", e);
        return -1.0f;
    L9:
        return (r2 * 160.0f) / 160.0f;
    }

    public static float c(float r2, Context r3) {
        float r0 = a;     // Catch: Exception -> L11
        if (r0 > 0.0f) goto L5;
        if (r3 != null) goto L8;
        return r2;
    L8:
        float r4 = r3.getResources().getDisplayMetrics().densityDpi / 160.0f;     // Catch: Exception -> L11
        a = r4;     // Catch: Exception -> L11
        return r2 / r4;
    L5:
        return r2 / r0;
    L11:
        e = move-exception;
        Log.e("ResolutionUtils", "Empty Catch on convertPixelsToDp", e);
        return -1.0f;
    }

    public static int d(float r4) {
        double r0 = b(r4, com.yy.base.b.a());     // Catch: Exception -> L9
        if (r4 <= 0.0f) goto L6;
        double r2 = 0.5d;
    L8:
        return (int) (r0 + r2);
    L6:
        r2 = -0.5d;
    L9:
        e = move-exception;
        Log.e("ResolutionUtils", "Empty Catch on convertDpToPixel", e);
        return -1;
    }

    public static int e(Context r2) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        WindowManager r3 = (WindowManager) r2.getSystemService("window");
        DisplayMetrics r0 = new DisplayMetrics();
        r3.getDefaultDisplay().getRealMetrics(r0);
        return r0.densityDpi;
    L5:
        return r2.getResources().getConfiguration().densityDpi;
    }

    public static int f() {
        return g(com.yy.base.b.a());
    }

    public static int g(Context r1) {
        return h(r1, null).y;
    }

    public static Point h(Context r2, Point r3) {
        if (r3 != null) goto L5;
        r3 = new Point();
    L5:
        if (c == false) goto L14;
        Point r0 = b;
        if (r0 == null) goto L14;
        int r1 = r0.x;
        if (r1 <= 0) goto L14;
        int r4 = r0.y;
        if (r4 <= 0) goto L14;
        r3.x = r1;
        r3.y = r4;
        return r3;
    L14:
        o.b(r2, r3);
        if (c == false) goto L17;
        b = new Point(r3);
    L17:
        return r3;
    }

    public static int i() {
        return j(com.yy.base.b.a());
    }

    public static int j(Context r1) {
        return h(r1, null).x;
    }

    public static int k(int r2) {
        return (int) c(r2 + 0.5f, com.yy.base.b.a());
    L6:
        e = move-exception;
        Log.e("ResolutionUtils", "Empty Catch on convertDpToPixel", e);
        return -1;
    }

    public static int l(float r1) {
        return (int) ((r1 / com.yy.base.b.a().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static void m(boolean r2) {
        c = r2;
        if (com.yy.base.a.b == false) goto L6;
        Log.i("ResolutionUtils", "setScreenSizeUseCache:" + r2);
        return;
    }

    public static int n(float r1) {
        return (int) ((r1 * com.yy.base.b.a().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
