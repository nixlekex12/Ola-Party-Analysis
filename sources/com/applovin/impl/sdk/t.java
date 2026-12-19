package com.applovin.impl.sdk;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.lc;
import com.applovin.impl.oj;
import com.applovin.impl.x3;

/* JADX INFO: loaded from: classes.dex */
public class t {
    private static boolean b;
    private final k a;

    t(k r1) {
        this.a = r1;
        a("SDK Session Begin");
    }

    private void a(String r3) {
        lc r0 = new lc();
        r0.a().a(r3).a();
        g("AppLovinSdk", r0.toString());
    }

    public static void a(boolean r0) {
        b = r0;
    }

    public static boolean a() {
        return a(k.A0);
    }

    public static boolean a(k r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.h0().c() == false) goto L6;
        return true;
    }

    public static void b(String r1, String r2, Throwable r3) {
        k r0 = k.A0;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.L();
        if (a() == false) goto L9;
        k.A0.L().a(r1, r2, r3);
        return;
    }

    public static void c(String r1, String r2) {
        b(r1, r2, null);
    }

    public static void c(String r2, String r3, Throwable r4) {
        if (b == true) goto L5;
    L7:
        Log.e("AppLovinSdk", "[" + r2 + "] " + r3, r4);
        return;
    L5:
        if (a() == true) goto L7;
    }

    public static void e(String r0, String r1) {
        g(r0, r1);
    }

    public static void g(String r0, String r1) {
        if (b == false) goto L6;
        a();
        return;
    }

    public static void h(String r1, String r2) {
        c(r1, r2, null);
    }

    public static void i(String r2, String r3) {
        if (b == true) goto L5;
    L7:
        Log.i("AppLovinSdk", "[" + r2 + "] " + r3);
        return;
    L5:
        if (a() == true) goto L7;
    }

    public static void j(String r2, String r3) {
        if (b == true) goto L5;
    L7:
        Log.w("AppLovinSdk", "[" + r2 + "] " + r3);
        return;
    L5:
        if (a() == true) goto L7;
    }

    public static void l(String r1, String r2) {
        k r0 = k.A0;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.L();
        if (a() == false) goto L9;
        k.A0.L().k(r1, r2);
        return;
    }

    public void a(String r1, String r2) {
    }

    public void a(String r3, String r4, Throwable r5) {
        Log.e("AppLovinSdk", "[" + r3 + "] " + r4, r5);
    }

    public void a(String r4, Throwable r5) {
        if (x3.e() == false) goto L7;
        Throwable[] r6 = r5.getSuppressed();
        int r0 = r6.length;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L9;
        b(r4, r6[r1].toString());
        r1 = r1 + 1;
        goto L5
    L9:
        return;
    }

    public void b(String r2, String r3) {
        a(r2, r3, null);
    }

    public void d(String r3, String r4) {
        Log.i("AppLovinSdk", "[" + r3 + "] " + r4);
    }

    public void d(String r3, String r4, Throwable r5) {
        Log.w("AppLovinSdk", "[" + r3 + "] " + r4, r5);
    }

    public void f(String r7, String r8) {
        if (a(this.a) == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r8) == false) goto L8;
        return;
    L8:
        int r0 = ((Integer) this.a.a(oj.x)).intValue();
        if (r0 <= 0) goto L13;
        int r1 = r8.length();
        int r2 = ((r1 + r0) - 1) / r0;
        int r3 = 0;
    L11:
        if (r3 >= r2) goto L15;
        int r4 = r3 * r0;
        a(r7, r8.substring(r4, Math.min(r1, r4 + r0)));
        r3 = r3 + 1;
        goto L11
    L15:
        return;
    }

    public void k(String r2, String r3) {
        d(r2, r3, null);
    }
}
