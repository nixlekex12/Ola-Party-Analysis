package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class de extends be implements h8 {
    private boolean A;
    private final Bundle v;
    private final AtomicReference w;
    private final AtomicBoolean x;
    private final AtomicBoolean y;
    private boolean z;

    public de(int r8, Map r9, JSONObject r10, JSONObject r11, com.applovin.impl.sdk.k r12) {
        super(r8, r9, r10, r11, null, r12);
        this.v = new Bundle();
        this.y = new AtomicBoolean();
        this.w = new AtomicReference();
        this.x = new AtomicBoolean();
    }

    private de(de r8, com.applovin.impl.mediation.g r9) {
        super(r8.I(), r8.i(), r8.a(), r8.g(), r9, r8.a);
        this.v = new Bundle();
        this.y = new AtomicBoolean();
        this.w = r8.w;
        this.x = r8.x;
    }

    private long d0() {
        long r1 = a("ad_expiration_ms", -1);
        if (r1 < 0) goto L5;
        return r1;
    L5:
        return b("ad_expiration_ms", ((Long) this.a.a(qe.k7)).longValue());
    }

    @Override // com.applovin.impl.be
    public be a(com.applovin.impl.mediation.g r2) {
        return new de(this, r2);
    }

    @Override // com.applovin.impl.be
    public void a(Bundle r3) {
        super.a(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        Bundle r4 = r3.getBundle("applovin_ad_view_info");
        if (r4 == null) goto L9;
        this.v.putBundle("applovin_ad_view_info", r4);
        return;
    }

    public void a(ch r2) {
        this.w.set(r2);
    }

    public void a(boolean r1) {
        this.z = r1;
    }

    public void c0() {
        this.x.set(true);
    }

    public long e0() {
        return a("ahdm", ((Long) this.a.a(qe.d7)).longValue());
    }

    public long f0() {
        long r1 = a("ad_hidden_on_ad_dismiss_callback_delay_ms", -1);
        if (r1 < 0) goto L6;
        return r1;
    L6:
        return b("ad_hidden_on_ad_dismiss_callback_delay_ms", ((Long) this.a.a(qe.s7)).longValue());
    }

    public long g0() {
        long r1 = a("ad_hidden_timeout_ms", -1);
        if (r1 < 0) goto L6;
        return r1;
    L6:
        return b("ad_hidden_timeout_ms", ((Long) this.a.a(qe.p7)).longValue());
    }

    @Override // com.applovin.impl.h8
    public long getTimeToLiveMillis() {
        long r0 = SystemClock.elapsedRealtime() - J();
        return d0() - r0;
    }

    public ch h0() {
        return (ch) this.w.getAndSet(null);
    }

    public long i0() {
        if (J() > 0) goto L5;
        return -1;
    L5:
        return SystemClock.elapsedRealtime() - J();
    }

    public Bundle j0() {
        return this.v;
    }

    public long k0() {
        long r0 = a("fullscreen_display_delay_ms", -1);
        if (r0 < 0) goto L6;
        return r0;
    L6:
        return ((Long) this.a.a(qe.b7)).longValue();
    }

    public String l0() {
        return b("mcode", "");
    }

    public AtomicBoolean m0() {
        return this.y;
    }

    public boolean n0() {
        return this.z;
    }

    public boolean o0() {
        return this.x.get();
    }

    public boolean p0() {
        if (a("schedule_ad_hidden_on_ad_dismiss", Boolean.FALSE).booleanValue() == false) goto L7;
        return true;
    L7:
        return b("schedule_ad_hidden_on_ad_dismiss", (Boolean) this.a.a(qe.q7)).booleanValue();
    }

    public boolean q0() {
        if (a("schedule_ad_hidden_on_single_task_app_relaunch", Boolean.FALSE).booleanValue() == false) goto L7;
        return true;
    L7:
        return b("schedule_ad_hidden_on_single_task_app_relaunch", (Boolean) this.a.a(qe.r7)).booleanValue();
    }

    public boolean r0() {
        return a("susaode", (Boolean) this.a.a(qe.c7)).booleanValue();
    }

    @Override // com.applovin.impl.h8
    public void setExpired() {
        this.A = true;
    }
}
