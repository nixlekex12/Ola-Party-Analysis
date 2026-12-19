package com.inmobi.media;

import android.location.LocationManager;
import android.os.Build;
import android.os.Process;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class yc {

    @NotNull
    public static final yc a = null;

    @Nullable
    public static c5 b;
    public static boolean c;

    static {
        a = new yc();
    }

    public yc() {
    }

    @NotNull
    public final SignalsConfig.IceConfig a() {
        return ((SignalsConfig) u2.a.a("signals", vc.b(), null)).getIceConfig();
    }

    @NotNull
    public final SignalsConfig.IceConfig a(@Nullable String r4) {
        return ((SignalsConfig) u2.a.a("signals", r4, null)).getIceConfig();
    }

    public final boolean b() {
        String r0 = vc.a.h();
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (a(r0).isLocationEnabled() == true) goto L8;
        return false;
    }

    public final boolean c() {
        String r0 = vc.a.h();
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (a(r0).isVisibleWifiEnabled() == true) goto L8;
        return false;
    }

    public final synchronized void d() {
        monitor-enter(this);
        Intrinsics.checkNotNullExpressionValue("yc", "TAG");     // Catch: Throwable -> L96
        u2.a.a("signals", vc.b(), null);     // Catch: Throwable -> L96
        xc r0 = xc.a;     // Catch: Throwable -> L96
        boolean r1 = a().isSessionEnabled();     // Catch: Throwable -> L96
        r0.getClass();     // Catch: Throwable -> L96
        xc.e = r1;     // Catch: Throwable -> L96
        if (r1 == true) goto L6;
        xc.d = null;     // Catch: Throwable -> L96
    L6:
        boolean r2 = true;
        if (xc.i.getAndSet(true) == false) goto L10;
    L29:
        if (c() == false) goto L72;
        monitor-enter(this);     // Catch: Throwable -> L96
    L68:
        th = move-exception;
        throw th;     // Catch: Throwable -> L96
    L32:
        if (c == false) goto L36;
        Intrinsics.checkNotNullExpressionValue("yc", "TAG");     // Catch: Throwable -> L68
    L34:
        monitor-exit(this);     // Catch: Throwable -> L96
        goto L72
    L36:
        c = true;     // Catch: Throwable -> L68
        if (b != null) goto L39;
        b = new c5();     // Catch: Throwable -> L68
    L39:
        c5 r3 = b;     // Catch: Throwable -> L68
        if (r3 == null) goto L34;
        monitor-enter(r3);     // Catch: Throwable -> L68
    L65:
        th = move-exception;
        throw th;     // Catch: Throwable -> L68
    L44:
        if (vc.q() == false) goto L56;
        String[] r4 = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"};     // Catch: Throwable -> L65
        boolean r5 = cb.a(vc.d(), "android.permission.ACCESS_FINE_LOCATION");     // Catch: Throwable -> L65
        int r6 = 0;
        boolean r7 = true;
    L47:
        if (r6 >= 3) goto L51;
        String r8 = r4[r6];     // Catch: Throwable -> L65
        r6 = r6 + 1;     // Catch: Throwable -> L65
        if (cb.a(vc.d(), r8) == true) goto L47;
        r7 = false;
        goto L47
    L51:
        if (r7 == false) goto L56;
        if (Build.VERSION.SDK_INT < 29) goto L55;
        if (r5 == false) goto L56;
    L55:
        boolean r9 = true;
    L57:
        if (r9 == false) goto L63;
        c5.a r10 = r3.a;     // Catch: Throwable -> L65
        r10.a = false;     // Catch: Throwable -> L65
        if (r10.hasMessages(3) == true) goto L62;
        r3.a.removeMessages(2);     // Catch: Throwable -> L65
        r3.a.sendEmptyMessage(1);     // Catch: Throwable -> L65
        goto L63
    L62:
        Intrinsics.checkNotNullExpressionValue("c5", "TAG");     // Catch: Throwable -> L65
    L63:
        monitor-exit(r3);     // Catch: Throwable -> L68
    L56:
        r9 = false;
    L72:
        if (b() == false) goto L94;
        f7 r11 = f7.a;     // Catch: Throwable -> L96
        monitor-enter(r11);     // Catch: Throwable -> L96
    L86:
        th = move-exception;
        throw th;     // Catch: Throwable -> L96
    L88:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue(f7.e, "TAG");     // Catch: Throwable -> L86
        Intrinsics.o("SDK encountered unexpected error in initializing location collection; ", e.getMessage());     // Catch: Throwable -> L86
    L90:
        monitor-exit(r11);     // Catch: Throwable -> L96
        goto L94
    L76:
        if (r11.d() == false) goto L90;
        if (r11.e() == false) goto L90;
        r11.a();     // Catch: Throwable -> L86 Exception -> L88
        kotlin.jvm.internal.z.b(GoogleApiClient.class).f();     // Catch: NoClassDefFoundError -> L82 Throwable -> L86 Exception -> L88
        kotlin.jvm.internal.z.b(FusedLocationProviderClient.class).f();     // Catch: NoClassDefFoundError -> L82 Throwable -> L86 Exception -> L88
        kotlin.jvm.internal.z.b(LocationServices.class).f();     // Catch: NoClassDefFoundError -> L82 Throwable -> L86 Exception -> L88
        r2 = false;
    L83:
        if (r2 == true) goto L90;
        r11.a(vc.d());     // Catch: Throwable -> L86 Exception -> L88
    L94:
        monitor-exit(this);
        return;
    L10:
        if (a.a().isSessionEnabled() == false) goto L12;
        String r12 = UUID.randomUUID().toString();     // Catch: Throwable -> L96
        Intrinsics.checkNotNullExpressionValue(r12, "randomUUID().toString()");     // Catch: Throwable -> L96
        xc.d = r12;     // Catch: Throwable -> L96
        Intrinsics.checkNotNullExpressionValue(xc.c, "TAG");     // Catch: Throwable -> L96
    L12:
        xc.f = System.currentTimeMillis() - Process.getElapsedCpuTime();     // Catch: Throwable -> L96
        if (r0.a(5) == false) goto L20;
        t6 r13 = xc.j;     // Catch: Throwable -> L96
        if (r13 == null) goto L18;
        r13.b("cnt", Math.min(r13.a("cnt", 0) + 1, Integer.MAX_VALUE));     // Catch: Throwable -> L96
    L18:
        xc.k.a();     // Catch: Throwable -> L96
    L20:
        if (r0.a(6) == false) goto L29;
        t6 r14 = xc.j;     // Catch: Throwable -> L96
        if (r14 != null) goto L25;
    L27:
        xc.m.a();     // Catch: Throwable -> L96
        goto L29
    L25:
        if (r14.a("u-ret") == true) goto L27;
        r14.b("u-ret", System.currentTimeMillis());     // Catch: Throwable -> L96
    L96:
        th = move-exception;
        throw th;
    }

    public final synchronized void e() {
        monitor-enter(this);
        Intrinsics.checkNotNullExpressionValue("yc", "TAG");     // Catch: Throwable -> L22
        if (c == false) goto L9;
        c = false;     // Catch: Throwable -> L22
        c5 r0 = b;     // Catch: Throwable -> L22
        if (r0 == null) goto L9;
        c5.a r1 = r0.a;     // Catch: Throwable -> L22
        r1.a = true;     // Catch: Throwable -> L22
        r1.sendEmptyMessageDelayed(2, a.a().getStopRequestTimeout() * 1000);     // Catch: Throwable -> L22
    L9:
        f7 r2 = f7.a;     // Catch: Throwable -> L22
        if (r2.d() == false) goto L19;
        LocationManager r3 = f7.b;     // Catch: Throwable -> L22
        if (r3 == null) goto L15;
        r3.removeUpdates(r2);     // Catch: Throwable -> L22
    L15:
        GoogleApiClient r4 = f7.d;     // Catch: Throwable -> L22
        if (r4 == null) goto L19;
        r4.disconnect();     // Catch: Throwable -> L22
    L19:
        f7.d = null;     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }
}
