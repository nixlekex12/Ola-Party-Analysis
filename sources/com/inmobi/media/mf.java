package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Handler;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"StaticFieldLeak"})
public final class mf {

    @NotNull
    public static final mf a = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static Context b;

    @Nullable
    public static Handler c;
    public static boolean d;

    @NotNull
    public static final IntentFilter e = null;

    @Nullable
    public static List<kf> f;

    @NotNull
    public static final Runnable g = null;

    @SuppressLint({"WifiManagerPotentialLeak", "MissingPermission"})
    @NotNull
    public static final BroadcastReceiver h = null;

    public static final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r7, @NotNull Intent r8) {
            Intrinsics.checkNotNullParameter(r7, "context");
            Intrinsics.checkNotNullParameter(r8, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            Context r9 = mf.b;
            if (r9 != null) goto L5;
            Object r10 = null;
        L6:
            if (r10 == null) goto L19;
            mf.a.a();
            lf r11 = lf.a;
            List<ScanResult> r12 = ((WifiManager) r10).getScanResults();
            boolean r0 = r11.a(yc.a.a().getWifiFlag());
            ArrayList r1 = new ArrayList();
            if (r12 == null) goto L16;
            Iterator<ScanResult> r13 = r12.iterator();
        L11:
            if (r13.hasNext() == false) goto L16;
            ScanResult r2 = r13.next();
            if (r11.a(r0, r2.SSID) == true) goto L11;
            kf r3 = new kf();
            String r4 = r2.BSSID;
            Intrinsics.checkNotNullExpressionValue(r4, "result.BSSID");
            r3.a = r11.a(r4);
            r1.add(r3);
        L16:
            mf.f = r1;
            return;
        L19:
            throw new NullPointerException("null cannot be cast to non-null type android.net.wifi.WifiManager");
        L5:
            r10 = r9.getSystemService("wifi");
            goto L6
        }
    }

    static {
        a = new mf();
        e = new IntentFilter("android.net.wifi.SCAN_RESULTS");
        g = new bi();
        h = new a();
    }

    public mf() {
    }

    public static final void b() {
        a.a();
    }

    public final synchronized void a() {
        monitor-enter(this);
        Handler r0 = c;     // Catch: Throwable -> L20
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        r0.removeCallbacks(g);     // Catch: Throwable -> L20
        if (d == false) goto L17;
        d = false;     // Catch: Throwable -> L20
        Context r1 = b;     // Catch: IllegalArgumentException -> L16 Throwable -> L20
        if (r1 == null) goto L17;
        r1.unregisterReceiver(h);     // Catch: IllegalArgumentException -> L16 Throwable -> L20
    L16:
        Intrinsics.checkNotNullExpressionValue("mf", "TAG");     // Catch: Throwable -> L20
    L17:
        c = null;     // Catch: Throwable -> L20
        b = null;     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
