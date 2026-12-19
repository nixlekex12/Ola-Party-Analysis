package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final String[] b = null;

    static {
        a = new e();
        b = new String[]{"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};
    }

    private e() {
    }

    @JvmStatic
    @Nullable
    public static final String a() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L18;
        return null;
    L18:
        Context r1 = com.facebook.w.l();     // Catch: Throwable -> L15
        Intent r3 = new Intent("android.support.customtabs.action.CustomTabsService");     // Catch: Throwable -> L15
        List<ResolveInfo> r2 = r1.getPackageManager().queryIntentServices(r3, 0);     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r2, "context.packageManager.queryIntentServices(serviceIntent, 0)");     // Catch: Throwable -> L15
        HashSet r4 = kotlin.collections.j.d0(b);     // Catch: Throwable -> L15
        Iterator<ResolveInfo> r5 = r2.iterator();     // Catch: Throwable -> L15
    L7:
        if (r5.hasNext() == false) goto L14;
        ServiceInfo r6 = r5.next().serviceInfo;     // Catch: Throwable -> L15
        if (r6 == null) goto L7;
        if (r4.contains(r6.packageName) == false) goto L7;
        return r6.packageName;
    L14:
        return null;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L10;
        return null;
    L10:
        return Intrinsics.o("fbconnect://cct.", com.facebook.w.l().getPackageName());
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(e.class) == false) goto L17;
        return null;
    L17:
        Intrinsics.checkNotNullParameter(r3, "developerDefinedRedirectURI");     // Catch: Throwable -> L14
        a1 r1 = a1.a;     // Catch: Throwable -> L14
        if (a1.e(com.facebook.w.l(), r3) == false) goto L9;
        return r3;
    L9:
        if (a1.e(com.facebook.w.l(), b()) == false) goto L12;
        return b();
    L12:
        return "";
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, e.class);
        return null;
    }
}
