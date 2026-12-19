package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.SystemClock;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiidostatis.api.StatisContent;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private com.yy.hiidostatis.defs.interf.d a;
    private int b;
    private volatile boolean c;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ long b;
        final /* synthetic */ e c;

        a(e r1, Context r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.g(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ long b;
        final /* synthetic */ e c;

        b(e r1, Context r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.a(this.c) == false) goto L6;
            e.b(this.c, false);
            e.c(this.c, this.a, this.b);
            return;
        }
    }

    public e(com.yy.hiidostatis.defs.interf.d r2, Context r3) {
        this.b = -1;
        this.a = r2;
        this.b = com.yy.hiidostatis.inner.util.a.M(r3, 1);
    }

    static /* synthetic */ boolean a(e r0) {
        return r0.c;
    }

    static /* synthetic */ boolean b(e r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void c(e r0, Context r1, long r2) {
        r0.d(r1, r2);
    }

    private void d(Context r10, long r11) {
        StatisContent r2 = new StatisContent();     // Catch: Throwable -> L49
        WifiInfo r3 = com.yy.hiidostatis.inner.util.a.N(r10);     // Catch: Throwable -> L49
        if (r3 == null) goto L6;
        r2.h("bssid", r3.getBSSID());     // Catch: Throwable -> L49
        r2.h("ssid", r3.getSSID());     // Catch: Throwable -> L49
        r2.f("rssi", r3.getRssi());     // Catch: Throwable -> L49
    L6:
        r2.g("sysuptm", SystemClock.elapsedRealtime() / 1000);     // Catch: Throwable -> L49
        r2.f("srbr", com.yy.hiidostatis.inner.util.a.y(r10));     // Catch: Throwable -> L49
        if (com.yy.hiidostatis.inner.util.a.O(r10) == false) goto L9;
        int r4 = 1;
    L10:
        r2.f("debug", r4);     // Catch: Throwable -> L49
        Intent r5 = r10.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Throwable -> L49
        int r6 = r5.getIntExtra("status", -1);     // Catch: Throwable -> L49
        if (r6 != 2) goto L13;
    L16:
        boolean r7 = true;
    L17:
        float r8 = (r5.getIntExtra("level", -1) * 100) / r5.getIntExtra("scale", -1);     // Catch: Throwable -> L49
        int r9 = r5.getIntExtra("plugged", -1);     // Catch: Throwable -> L49
        if (r9 != 2) goto L20;
        boolean r12 = true;
    L21:
        if (r9 != 1) goto L23;
        boolean r13 = true;
    L25:
        if (r12 == true) goto L29;
        if (r13 == true) goto L29;
        int r14 = 0;
    L30:
        r2.f("plug", r14);     // Catch: Throwable -> L49
        if (r7 == false) goto L33;
        int r15 = 1;
    L34:
        r2.f("charging", r15);     // Catch: Throwable -> L49
        r2.h("batlv", String.format("%.2f", new Object[]{Float.valueOf(r8)}));     // Catch: Throwable -> L49
        r2.f("cpunuma", com.yy.hiidostatis.inner.util.a.e());     // Catch: Throwable -> L49
        r2.h("cpuarc", com.yy.hiidostatis.inner.util.a.g());     // Catch: Throwable -> L49
        if (com.yy.hiidostatis.inner.util.a.P(r10) == false) goto L37;
        int r16 = 1;
    L38:
        r2.f("headph", r16);     // Catch: Throwable -> L49
        r2.f("devori", com.yy.hiidostatis.inner.util.a.k(r10));     // Catch: Throwable -> L49
        r2.h("tz", com.yy.hiidostatis.inner.util.a.C());     // Catch: Throwable -> L49
        r2.h("cip", com.yy.hiidostatis.inner.util.a.f());     // Catch: Throwable -> L49
        String[] r17 = e(r10);     // Catch: Throwable -> L49
        if (r17 != null) goto L41;
    L43:
        r2.g("fmem", com.yy.hiidostatis.inner.util.a.d(r10));     // Catch: Throwable -> L49
        r2.g("tdisk", com.yy.hiidostatis.inner.util.a.D());     // Catch: Throwable -> L49
        r2.g("fdisk", com.yy.hiidostatis.inner.util.a.c());     // Catch: Throwable -> L49
        r2.f("sysvol", this.b);     // Catch: Throwable -> L49
        r2.h("bundleid", com.yy.hiidostatis.inner.util.a.w(r10));     // Catch: Throwable -> L49
        r2.h(UserInfoKS.kvo_scene, com.yy.hiidostatis.inner.util.a.x(r10));     // Catch: Throwable -> L49
        r2.g("manutime", Build.TIME);     // Catch: Throwable -> L49
        r2.h("manuid", Build.ID);     // Catch: Throwable -> L49
        if (com.yy.hiidostatis.inner.util.e.l(r10) == false) goto L46;
        int r18 = 1;
    L47:
        r2.f("emu", r18);     // Catch: Throwable -> L49
        r2.f("emurs", com.yy.hiidostatis.inner.util.e.a(r10));     // Catch: Throwable -> L49
        this.a.l(r11, r2);     // Catch: Throwable -> L49
        return;
    L46:
        r18 = 0;
        goto L47
    L41:
        if (r17.length != 3) goto L43;
        r2.h("wip", r17[0]);     // Catch: Throwable -> L49
        r2.h("wmac", r17[1]);     // Catch: Throwable -> L49
        r2.h("wmask", r17[2]);     // Catch: Throwable -> L49
        goto L43
    L37:
        r16 = 0;
        goto L38
    L33:
        r15 = 0;
    L29:
        r14 = 1;
        goto L30
    L23:
        r13 = false;
        goto L25
    L20:
        r12 = false;
        goto L21
    L13:
        if (r6 == 5) goto L16;
        r7 = false;
        goto L17
    L9:
        r4 = 0;
    L49:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "reportDeviceOnLaunch exception =%s", new Object[]{th});
    }

    private static String[] e(Context r0) {
        return null;
    }

    public void f(Context r3, long r4) {
        if (r3 != null) goto L5;
        com.yy.hiidostatis.inner.util.log.c.c(e.class, "Null context when reporting to hiido, cancelled.", new Object[0]);
        return;
    L5:
        this.c = true;
        com.yy.hiidostatis.inner.util.l.d().b(new a(this, r3, r4), 14000);
    }

    public void g(Context r3, long r4) {
        if (r3 != null) goto L5;
        com.yy.hiidostatis.inner.util.log.c.c(e.class, "Null context when reporting to hiido, cancelled.", new Object[0]);
        return;
    L5:
        com.yy.hiidostatis.inner.util.l.d().a(new b(this, r3, r4));
    }
}
