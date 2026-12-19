package com.yy.base;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static boolean A = false;
    public static boolean a = false;
    public static volatile Context b = null;
    public static volatile Activity c = null;
    public static boolean d = false;
    public static int e = 1;
    public static boolean f = false;
    public static long g = -1;
    public static boolean h = false;
    public static boolean i = false;
    public static boolean j = false;
    public static long k = -1;
    public static long l = -1;
    public static String m = null;
    public static String n = null;
    public static volatile boolean o = false;
    public static volatile boolean p = false;
    public static volatile boolean q = false;
    public static volatile boolean r = false;
    public static volatile boolean s = false;
    public static volatile boolean t = false;
    public static String u = "";
    public static String v = "";
    public static boolean w = false;
    private static boolean x = false;
    private static boolean y = false;
    private static boolean z = true;

    static {
    }

    public static int a() {
        return e;
    }

    public static boolean b() {
        if (x == false) goto L5;
    L8:
        return true;
    L5:
        if (y == true) goto L8;
        return false;
    }

    public static boolean c() {
        if (e == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static void d(boolean r1) {
        if (z == false) goto L6;
        x = r1;
        return;
    }

    public static void e(boolean r1) {
        if (z == false) goto L6;
        y = r1;
        return;
    }

    public static void f(boolean r0) {
        z = r0;
    }
}
