package com.yy.base.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.Size;
import androidx.core.view.p3;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 {
    private static a1 g;
    private DisplayMetrics a;
    private float b;
    private int c;
    private int d;
    private Point e;
    private String f;

    static {
    }

    private a1() {
        this.e = new Point();
    }

    private String c(String r7) {
        StringBuffer r0 = new StringBuffer();
        int r1 = r7.length();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L13;
        char r4 = r7.charAt(r3);
        if (r4 > 31) goto L7;
    L10:
        r0.append(String.format("\\u%04x", new Object[]{Integer.valueOf(r4)}));
    L11:
        r3 = r3 + 1;
        goto L3
    L7:
        if (r4 >= 127) goto L10;
        r0.append(r4);
        goto L11
    L13:
        return r0.toString();
    }

    private String d() {
        if (TextUtils.isEmpty(this.f) == false) goto L5;
        this.f = c(Build.MANUFACTURER + " " + Build.MODEL);
    L5:
        String r0 = this.f;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    public static a1 f() {
        if (g != null) goto L6;
        a1 r0 = new a1();
        g = r0;
        r0.s(com.yy.base.b.a());
    L6:
        return g;
    }

    public static int h() {
        return com.yy.base.b.a().getResources().getConfiguration().orientation;
    }

    public static int k(Activity r2) {
        int r3 = r2.getRequestedOrientation();
        if (r3 != 0) goto L5;
        return 0;
    L5:
        if (r3 != 1) goto L7;
        return 3;
    L7:
        if (r3 != 8) goto L9;
        return 2;
    L9:
        if (r3 == 9) goto L11;
        return r3;
    L11:
        return 1;
    }

    public static boolean t(Activity r2, int r3, boolean r4) {
        if (r4 == false) goto L5;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L11;
        r2.setRequestedOrientation(9);     // Catch: Exception -> L6
    L22:
    L19:
        return true;
    L11:
        if (r3 != 2) goto L13;
        r2.setRequestedOrientation(8);     // Catch: Exception -> L6
        goto L22
    L13:
        if (r3 != 3) goto L19;
        r2.setRequestedOrientation(1);     // Catch: Exception -> L6
        goto L22
    L18:
        r2.setRequestedOrientation(0);     // Catch: Exception -> L6
        goto L22
    L5:
        r2.setRequestedOrientation(-1);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.base.a.d("lockScreen", e);
        return false;
    }

    public static String w(long r7) {
        long r2 = r7 / 60000;
        long r8 = Math.round((r7 % 60000) / 1000.0f);
        String r1 = "";
        if (r2 >= 10) goto L5;
        r1 = "0";
    L5:
        String r3 = r1 + r2 + ":";
        if (r8 >= 10) goto L9;
        r3 = r3 + "0";
    L9:
        return r3 + r8;
    }

    public int a(float r2) {
        return (int) ((this.b * r2) + 0.5f);
    }

    public int b(int r2) {
        return (int) ((this.b * r2) + 0.5f);
    }

    public int e() {
        return this.d;
    }

    public int g() {
        if (w0.j(com.yy.base.b.a()) <= 640) goto L6;
        return 0;
    L6:
        return 1;
    }

    public int i() {
        return this.e.y;
    }

    public int j() {
        return this.e.x;
    }

    public void l(View r6, boolean r7, @Size int[] r8) {
        if (r8 == null) goto L15;
        if (r8.length < 2) goto L15;
        r8[0] = 0;
        r8[1] = 0;
        if (r6 == null) goto L16;
        r6.getLocationInWindow(r8);
        int r3 = r6.getWidth();
        int r9 = r6.getHeight();
        f().u(r8);
        if (e0.i() == false) goto L11;
        if (r7 == true) goto L11;
        r8[0] = (-(f().m() - r8[0])) + (r3 / 2);
    L12:
        r8[1] = r8[1] + (r9 / 2);
        return;
    L11:
        r8[0] = r8[0] + (r3 / 2);
        goto L12
    L16:
        return;
    L15:
        throw new IllegalArgumentException("outLocation must be an array of two integers");
    }

    public int m() {
        return this.c;
    }

    public boolean n(Activity r4) {
        if (Build.VERSION.SDK_INT < 28) goto L8;
        if (r(r4) == false) goto L8;
        return true;
    L8:
        if ("vivo X21A".equalsIgnoreCase(d()) == false) goto L11;
        return false;
    L11:
        if (o(r4) == false) goto L13;
        return true;
    L13:
        if (p(r4) == false) goto L15;
        return true;
    L15:
        if (q(r4) == true) goto L21;
        return false;
    L21:
        return true;
    }

    public boolean o(Context r4) {
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (u.r() == true) goto L6;
        return false;
    L6:
        Class<?> r5 = r4.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");     // Catch: Exception -> L8
        return ((Boolean) r5.getMethod("hasNotchInScreen", new Class[0]).invoke(r5, new Object[0])).booleanValue();
    }

    public boolean p(Context r3) {
    L8:
        e = move-exception;
        com.yy.base.a.d("hasNotchInOppo", e);
        return false;
    L4:
        if (u.t() == true) goto L6;
        return false;
    L6:
        return r3.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public boolean q(Context r6) {
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (u.w() == true) goto L6;
        return false;
    L6:
        Class<?> r7 = r6.getClassLoader().loadClass("android.util.FtFeature");     // Catch: Exception -> L8
        return ((Boolean) r7.getMethod("isFeatureSupport", new Class[]{Integer.TYPE}).invoke(r7, new Object[]{32})).booleanValue();
    }

    @TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public boolean r(Activity r2) {
        WindowInsets r3 = androidx.core.view.g1.a(r2.getWindow().getDecorView());
        if (r3 == null) goto L12;
        DisplayCutout r4 = p3.a(r3);
        if (r4 == null) goto L13;
        List r5 = androidx.core.view.k.a(r4);
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.size() == 0) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    L12:
        return false;
    }

    public void s(Context r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        DisplayMetrics r0 = r3.getResources().getDisplayMetrics();
        this.a = r0;
        this.b = r0.density;
        this.c = Math.min(r0.widthPixels, r0.heightPixels);
        DisplayMetrics r1 = this.a;
        this.d = Math.max(r1.widthPixels, r1.heightPixels);
        o.a(r3, this.e);
    }

    public void u(int[] r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length != 2) goto L12;
        int r1 = r4[1];
        if (r1 != 0) goto L8;
        int r2 = 0;
    L9:
        r4[1] = r2;
        return;
    L8:
        r2 = r1 - SystemUtils.m(com.yy.base.b.a());
        goto L9
    }

    public void v(Context r3, int r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r4 != 2) goto L9;
        if (this.c <= this.d) goto L9;
        return;
    L9:
        if (r4 == 1) goto L11;
    L13:
        DisplayMetrics r5 = r3.getResources().getDisplayMetrics();
        this.a = r5;
        this.b = r5.density;
        this.c = r5.widthPixels;
        this.d = r5.heightPixels;
        o.a(r3, this.e);
        return;
    L11:
        if (this.c >= this.d) goto L13;
    }
}
