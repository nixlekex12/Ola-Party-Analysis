package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.ho;
import com.applovin.impl.qe;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class d implements AppLovinBroadcastManager.Receiver {
    private ho a;
    private final Object b;
    private final AtomicBoolean c;
    private boolean d;
    private final k f;
    private final WeakReference g;
    private long h;

    public interface a {
        void onAdRefresh();
    }

    public d(k r2, a r3) {
        this.b = new Object();
        this.c = new AtomicBoolean();
        this.g = new WeakReference(r3);
        this.f = r2;
    }

    public static /* synthetic */ void a(d r0) {
        r0.i();
    }

    private void e() {
        if (((Boolean) this.f.a(qe.X6)).booleanValue() == false) goto L6;
        k();
        return;
    }

    private void f() {
        if (((Boolean) this.f.a(qe.X6)).booleanValue() == false) goto L28;
        Object r0 = this.b;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L7:
        if (this.d == false) goto L14;
        this.f.L();     // Catch: Throwable -> L25
        if (t.a() == false) goto L11;
        this.f.L().a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");     // Catch: Throwable -> L25
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L14:
        if (this.f.f0().isApplicationPaused() == false) goto L20;
        this.f.L();     // Catch: Throwable -> L25
        if (t.a() == false) goto L18;
        this.f.L().a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");     // Catch: Throwable -> L25
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L20:
        ho r1 = this.a;     // Catch: Throwable -> L25
        if (r1 == null) goto L23;
        r1.e();     // Catch: Throwable -> L25
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    }

    private /* synthetic */ void i() {
        l();
        a r0 = (a) this.g.get();
        if (r0 == null) goto L6;
        r0.onAdRefresh();
        return;
    }

    private void k() {
        Object r0 = this.b;
        monitor-enter(r0);
        ho r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L7;
        r1.d();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        this.f.L();     // Catch: Throwable -> L13
        if (t.a() == false) goto L10;
        this.f.L().a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");     // Catch: Throwable -> L13
    L10:
        this.c.set(true);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    private void l() {
        Object r0 = this.b;
        monitor-enter(r0);
        this.a = null;     // Catch: Throwable -> L10
        if (((Boolean) this.f.a(qe.Y6)).booleanValue() == true) goto L8;
        AppLovinBroadcastManager.unregisterReceiver(this);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void n() {
        Object r0 = this.b;
        monitor-enter(r0);
        ho r1 = this.a;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        r1.e();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        this.c.set(false);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void a() {
        Object r0 = this.b;
        monitor-enter(r0);
        ho r1 = this.a;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.a();     // Catch: Throwable -> L9
        l();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void a(long r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        a();     // Catch: Throwable -> L24
        this.h = r4;     // Catch: Throwable -> L24
        this.a = ho.a(r4, this.f, new e0(this));     // Catch: Throwable -> L24
        if (((Boolean) this.f.a(qe.Y6)).booleanValue() == true) goto L8;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));     // Catch: Throwable -> L24
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));     // Catch: Throwable -> L24
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));     // Catch: Throwable -> L24
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));     // Catch: Throwable -> L24
    L8:
        if (((Boolean) this.f.a(qe.X6)).booleanValue() == false) goto L15;
        if (this.f.E().c() == false) goto L12;
    L13:
        this.a.d();     // Catch: Throwable -> L24
        goto L15
    L12:
        if (this.f.f0().isApplicationPaused() == true) goto L13;
    L15:
        if (this.c.compareAndSet(true, false) == true) goto L17;
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L17:
        if (((Boolean) this.f.a(qe.Z6)).booleanValue() == false) goto L22;
        this.f.L();     // Catch: Throwable -> L24
        if (t.a() == false) goto L21;
        this.f.L().a("AdRefreshManager", "Pausing refresh for a previous request.");     // Catch: Throwable -> L24
    L21:
        this.a.d();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public long b() {
        Object r0 = this.b;
        monitor-enter(r0);
        ho r1 = this.a;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        long r2 = r1.c();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r2;
    L7:
        r2 = -1;
    L10:
        th = move-exception;
        throw th;
    }

    public void c() {
        if (((Boolean) this.f.a(qe.W6)).booleanValue() == false) goto L6;
        k();
        return;
    }

    public void d() {
        if (((Boolean) this.f.a(qe.W6)).booleanValue() == false) goto L37;
        Object r0 = this.b;
        monitor-enter(r0);
    L34:
        th = move-exception;
        throw th;
    L7:
        if (this.d == false) goto L14;
        this.f.L();     // Catch: Throwable -> L34
        if (t.a() == false) goto L11;
        this.f.L().a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");     // Catch: Throwable -> L34
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L34
        return;
    L14:
        if (this.f.E().c() == false) goto L21;
        this.f.L();     // Catch: Throwable -> L34
        if (t.a() == false) goto L18;
        this.f.L().a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");     // Catch: Throwable -> L34
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L34
        return;
    L21:
        if (this.a == null) goto L28;
        long r1 = this.h - b();     // Catch: Throwable -> L34
        long r3 = ((Long) this.f.a(qe.V6)).longValue();     // Catch: Throwable -> L34
        if (r3 >= 0) goto L25;
    L27:
        this.a.e();     // Catch: Throwable -> L34
        goto L28
    L25:
        if (r1 <= r3) goto L27;
        a();     // Catch: Throwable -> L34
        boolean r2 = true;
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L34
        if (r2 == false) goto L39;
        a r4 = (a) this.g.get();
        if (r4 == null) goto L40;
        r4.onAdRefresh();
        return;
    L40:
        return;
    L39:
        return;
    L28:
        r2 = false;
        goto L29
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        Object r0 = this.b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.a == null) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    public void j() {
        Object r0 = this.b;
        monitor-enter(r0);
        k();     // Catch: Throwable -> L7
        this.d = true;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void m() {
        Object r0 = this.b;
        monitor-enter(r0);
        n();     // Catch: Throwable -> L7
        this.d = false;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        c();
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L9;
        d();
        return;
    L9:
        if ("com.applovin.fullscreen_ad_displayed".equals(r3) == false) goto L12;
        e();
        return;
    L12:
        if ("com.applovin.fullscreen_ad_hidden".equals(r3) == false) goto L18;
        f();
        return;
    }
}
