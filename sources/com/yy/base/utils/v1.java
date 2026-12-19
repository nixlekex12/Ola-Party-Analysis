package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 {

    @NotNull
    public static final v1 a = null;

    @Nullable
    private static PackageInfo b;

    static {
        a = new v1();
    }

    private v1() {
    }

    @SuppressLint({"PrivateApi"})
    private final PackageInfo c() throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Object r0 = Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
        if ((r0 instanceof PackageInfo) == true) goto L5;
        return null;
    L5:
        return (PackageInfo) r0;
    }

    @SuppressLint({"PrivateApi"})
    private final PackageInfo d(Context r6) {
        if (Build.VERSION.SDK_INT > 23) goto L7;
        Object r1 = Class.forName("android.webkit.WebViewFactory").getMethod("getWebViewPackageName", new Class[0]).invoke(null, new Object[0]);     // Catch: Throwable -> L13
    L6:
        String r2 = (String) r1;     // Catch: Throwable -> L13
        if (r2 != null) goto L12;
        return null;
    L12:
        return r6.getPackageManager().getPackageInfo(r2, 0);
    L7:
        r1 = Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", new Class[0]).invoke(null, new Object[0]);     // Catch: Throwable -> L13
    L16:
        return null;
    }

    @Nullable
    public final PackageInfo a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        int r0 = Build.VERSION.SDK_INT;
        PackageInfo r1 = b;
        if (r1 == null) goto L6;
        return r1;
    L6:
        if (r0 < 26) goto L22;
        PackageInfo r5 = androidx.webkit.internal.c.a();
        if (e(r5) == false) goto L10;
        b = r5;
    L10:
        return r5;
    L22:
        PackageInfo r2 = c();     // Catch: Throwable -> L21
        if (e(r2) == false) goto L15;
        b = r2;     // Catch: Throwable -> L21
    L15:
        if (r2 == null) goto L17;
        return r2;
    L17:
        PackageInfo r6 = d(r4);
        if (e(r6) == false) goto L20;
        b = r6;
    L20:
        return r6;
    L21:
        return null;
    }

    @Nullable
    public final String b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        PackageInfo r3 = a(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.versionName;
    }

    public final boolean e(@Nullable PackageInfo r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (p1.G(r2.packageName) == false) goto L6;
        return true;
    L6:
        if (p1.G(r2.versionName) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
