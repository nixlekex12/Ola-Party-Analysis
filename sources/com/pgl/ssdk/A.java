package com.pgl.ssdk;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes4.dex */
public class A {
    public static int a;
    public static int b;
    public static int c;

    private static void a(Context r1) {
        Display r2 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay();     // Catch: Throwable -> L4
        Point r0 = new Point();     // Catch: Throwable -> L4
        r2.getRealSize(r0);     // Catch: Throwable -> L4
        a = r0.x;     // Catch: Throwable -> L4
        b = r0.y;     // Catch: Throwable -> L4
        return;
    }

    public static String b(Context r2) {
        a(r2);     // Catch: Throwable -> L9
        if (r2 != null) goto L12;
    L5:
        new DisplayMetrics();     // Catch: Throwable -> L9
        float r3 = r2.getResources().getDisplayMetrics().xdpi;     // Catch: Throwable -> L9
        goto L7
    L12:
        new DisplayMetrics();     // Catch: Throwable -> L8
        DisplayMetrics r0 = r2.getResources().getDisplayMetrics();     // Catch: Throwable -> L8
        float r1 = r0.density;     // Catch: Throwable -> L8
        c = r0.densityDpi;     // Catch: Throwable -> L8
    L7:
        return c + "[<!>]" + a + "," + b + "[<!>]";
    }
}
