package com.yy.socialplatformbase;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static c a;
    private static Activity b;
    private static a c;

    public interface a {
        com.yy.socialplatformbase.a a(int r1);
    }

    static {
        a = new c();
    }

    private c() {
    }

    public static boolean a(Context r1, String r2) {
        return b(r1, r2, 0);
    }

    public static boolean b(Context r1, String r2, int r3) {
        if (r1.getPackageManager().getPackageInfo(r2, r3) != null) goto L6;
        return false;
    L6:
        return true;
    L11:
        return false;
    }

    public static c c() {
        if (b == null) goto L7;
        return a;
    L7:
        throw new RuntimeException("Must call init first!");
    }

    public static void e(Activity r0, a r1) {
        b = r0;
        c = r1;
    }

    public com.yy.socialplatformbase.a d(int r2) {
        return c.a(r2);
    }
}
