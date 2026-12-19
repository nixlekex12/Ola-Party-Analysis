package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class tr {
    private static WebView a;
    private static String b;
    private static final Object c = null;
    private static final AtomicBoolean d = null;
    private static int e;
    private static String f;
    private static String g;
    private static final AtomicBoolean h = null;

    static {
        c = new Object();
        d = new AtomicBoolean();
        h = new AtomicBoolean();
        if (e() == false) goto L5;
        b = (String) sj.a(qj.K, "", com.applovin.impl.sdk.k.k());
        return;
    L5:
        b = "";
        sj.b(qj.K, null, com.applovin.impl.sdk.k.k());
        sj.b(qj.L, null, com.applovin.impl.sdk.k.k());
    }

    public static String a() {
        Object r0 = c;
        monitor-enter(r0);
        String r1 = b;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(final com.applovin.impl.sdk.k r2) {
        if (e() == false) goto L5;
        return;
    L5:
        if (d.getAndSet(true) == false) goto L8;
        return;
    L8:
        if (x3.d() == false) goto L10;
        Runnable r0 = new u70(r2);
    L11:
        AppLovinSdkUtils.runOnUiThread(r0);
        return;
    L10:
        r0 = new v70(r2);
        goto L11
    }

    public static String b() {
        return g;
    }

    public static void b(com.applovin.impl.sdk.k r2) {
        if (h.getAndSet(true) == false) goto L5;
        return;
    L5:
        PackageInfo r0 = c(r2);
        if (r0 != null) goto L11;
        r2.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        r2.L().b("WebViewDataCollector", "Failed to get WebView package info");
        return;
    L13:
        return;
    L11:
        e = r0.versionCode;
        f = r0.versionName;
        g = r0.packageName;
    }

    private static PackageInfo c(com.applovin.impl.sdk.k r3) {
        PackageManager r0 = com.applovin.impl.sdk.k.k().getPackageManager();
        if (x3.i() == true) goto L5;
        Iterator r4 = r3.c(oj.y4).iterator();
    L8:
        if (r4.hasNext() == false) goto L13;
        return r0.getPackageInfo((String) r4.next(), 0);
    L13:
        return null;
    L5:
        return androidx.webkit.internal.c.a();
    }

    public static String c() {
        return f;
    }

    public static int d() {
        return e;
    }

    private static /* synthetic */ void d(com.applovin.impl.sdk.k r4) {
        Object r0 = c;     // Catch: Throwable -> L10
        monitor-enter(r0);     // Catch: Throwable -> L10
        b = WebSettings.getDefaultUserAgent(com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        sj.b(qj.K, b, com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        sj.b(qj.L, Build.VERSION.RELEASE, com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
    L20:
        return;
    L7:
        th = move-exception;
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        r4.L().a("WebViewDataCollector", "Failed to collect user agent", th);
    L14:
        r4.B().a("WebViewDataCollector", "collectUserAgent", th);
    }

    private static /* synthetic */ void e(com.applovin.impl.sdk.k r4) {
        f(r4);     // Catch: Throwable -> L10
        Object r0 = c;     // Catch: Throwable -> L10
        monitor-enter(r0);     // Catch: Throwable -> L10
        b = a.getSettings().getUserAgentString();     // Catch: Throwable -> L7
        sj.b(qj.K, b, com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        sj.b(qj.L, Build.VERSION.RELEASE, com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
    L20:
        return;
    L7:
        th = move-exception;
        throw th;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        r4.L().a("WebViewDataCollector", "Failed to collect user agent", th);
    L14:
        r4.B().a("WebViewDataCollector", "collectUserAgent", th);
    }

    public static boolean e() {
        Object r0 = c;
        monitor-enter(r0);
        String r1 = (String) sj.a(qj.L, "", com.applovin.impl.sdk.k.k());     // Catch: Throwable -> L7
        boolean r2 = Build.VERSION.RELEASE.equals(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    public static void f(com.applovin.impl.sdk.k r0) {
    }

    public static /* synthetic */ void g(com.applovin.impl.sdk.k r0) {
        e(r0);
    }

    public static /* synthetic */ void h(com.applovin.impl.sdk.k r0) {
        d(r0);
    }
}
