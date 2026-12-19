package com.yy.base.utils;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.activity.ActivityLifecycleImpl;

/* JADX INFO: loaded from: classes5.dex */
public class x0 {
    private static Context a;
    private static a b;

    public interface a {
        void a(int r1);
    }

    private static Resources a() {
        Activity r0 = ActivityLifecycleImpl.i().d();
        if (r0 == null) goto L7;
        com.yy.base.a.b("ResourceUtils", "getActivityResources from currentActivity", new Object[0]);
    L6:
        return r0.getResources();
    L7:
        com.yy.base.a.b("ResourceUtils", "getActivityResources from mainActivity", new Object[0]);
        r0 = ActivityLifecycleImpl.i().j();
        goto L6
    }

    public static int b(@ColorRes int r5) {
        return i().getColor(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getColor error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getColor(r5);
    L10:
        return a().getColor(r5);
    }

    public static Context c() {
        Context r0 = a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return com.yy.base.b.a();
    }

    public static int d(int r5) {
        return i().getDimensionPixelSize(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getDimen error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getDimensionPixelSize(r5);
    L10:
        return a().getDimensionPixelSize(r5);
    }

    public static Drawable e(int r5) {
        return i().getDrawable(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getDrawable error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getDrawable(r5);
    L10:
        return a().getDrawable(r5);
    }

    public static Drawable f(@DrawableRes int r5, @Nullable Resources.Theme r6) {
        return i().getDrawable(r5, r6);
    L4:
        com.yy.base.a.c("ResourceUtils", "getDrawable error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getDrawable(r5, r6);
    L10:
        return a().getDrawable(r5, r6);
    }

    public static int[] g(int r5) {
        return i().getIntArray(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getIntArray error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getIntArray(r5);
    L10:
        return a().getIntArray(r5);
    }

    private static Resources h() throws PackageManager.NameNotFoundException {
        if (a != null) goto L5;
        a = com.yy.base.b.a().createPackageContext(com.yy.base.b.a().getPackageName(), 0);
    L5:
        com.yy.base.a.b("ResourceUtils", "getNewResources from createPackageContext", new Object[0]);
        return a.getResources();
    }

    private static Resources i() {
        return c().getResources();
    }

    @RequiresApi
    public static StateListAnimator j(int r1) {
        return AnimatorInflater.loadStateListAnimator(c(), r1);
    }

    public static String k(int r5) {
        return i().getString(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getString error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getString(r5);
    L10:
        return a().getString(r5);
    }

    public static String l(int r5, Object... r6) {
    L8:
        com.yy.base.a.c("ResourceUtils", "getString error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L13
        a r0 = b;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.a(r5);     // Catch: Throwable -> L13
    L11:
        return h().getString(r5, r6);
    L3:
        if (p1.a == false) goto L7;
        return p1.o(k(r5), r6);
    L7:
        return i().getString(r5, r6);
    L14:
        return a().getString(r5, r6);
    }

    public static String[] m(int r5) {
        return i().getStringArray(r5);
    L4:
        com.yy.base.a.c("ResourceUtils", "getStringArray error, try to update split install %s", new Object[]{Integer.valueOf(r5)});     // Catch: Throwable -> L9
        a r0 = b;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a(r5);     // Catch: Throwable -> L9
    L7:
        return h().getStringArray(r5);
    L10:
        return a().getStringArray(r5);
    }
}
