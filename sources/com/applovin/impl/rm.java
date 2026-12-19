package com.applovin.impl;

import android.app.Activity;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class rm extends xl {
    private final com.applovin.impl.sdk.k h;

    public rm(com.applovin.impl.sdk.k r3) {
        super("TaskInitializeSdk", r3, true);
        this.h = r3;
    }

    private /* synthetic */ void e() {
        this.h.N().a(this.h.e().b());
    }

    public static /* synthetic */ void e(rm r0) {
        r0.f();
    }

    private /* synthetic */ void f() {
        tr.f(this.h);
    }

    public static /* synthetic */ void f(rm r0) {
        r0.e();
    }

    private void g() {
        if (this.h.N().c() == false) goto L5;
        return;
    L5:
        Activity r0 = this.h.p0();
        if (r0 == null) goto L8;
        this.h.N().a(r0);
        return;
    L8:
        this.h.l0().a(new kn(this.h, true, "initializeAdapters", new h60(this)), sm.b.a, TimeUnit.SECONDS.toMillis(1));
    }

    private void h() {
        boolean r0 = this.h.h0().c();
        String r4 = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        String r5 = "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (this.h.y() == null) goto L9;
        Map r1 = this.h.y().d();
        Map r6 = this.h.y().j();
        if (r0 == false) goto L7;
        r5 = this.h.z().d().a();
    L7:
        if (r0 == false) goto L15;
        StringBuilder r7 = new StringBuilder();
    L14:
        r7.append(r1.get("idfv"));
        r7.append(" (use this for test devices)");
        r4 = r7.toString();
    L15:
        lc r2 = new lc();
        r2.a().a("=====AppLovin SDK=====");
        r2.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.h.a(oj.U3)).a("Ad Review Version", v.b()).a("OM SDK Version", this.h.Y().c());
        r2.a("===Device Info===").a("OS", zp.d()).a("GAID", r5).a("App Set ID", r4).a("Model", r1.get("model")).a("Locale", r1.get("locale")).a("Emulator", r1.get("sim")).a("Tablet", r1.get("is_tablet"));
        r2.a("===App Info===").a("Application ID", r6.get("package_name")).a("Target SDK", r6.get("target_sdk")).a("ExoPlayer Version", Integer.valueOf(zp.f()));
        r2.a("===SDK Settings===").a("SDK Key", this.h.d0()).a("Mediation Provider", this.h.Q()).a("TG", xp.a(this.h)).a("AEI", this.h.a(oj.z)).a("MEI", this.h.a(oj.A)).a("MD", this.h.a(oj.B)).a("Test Mode On", Boolean.valueOf(this.h.n0().c())).a("Verbose Logging On", Boolean.valueOf(r0));
        r2.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(y3.a(a()));
        r2.a("===MAX Terms Flow===");
        f4 r3 = this.h.t();
        boolean r8 = r3.k();
        r2.a("Enabled", Boolean.valueOf(r8));
        if (r8 == true) goto L18;
    L42:
        r2.a("Privacy Policy URI", r3.h()).a("Terms of Service URI", r3.i());
        this.h.m0();
        r2.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.h.m0().j());
        r2.a();
        com.applovin.impl.sdk.t.g("AppLovinSdk", r2.toString());
        return;
    L18:
        if (r3.e() != g4.a.c) goto L20;
        boolean r9 = true;
    L21:
        if (r9 == false) goto L23;
        String r10 = "MAX Terms and Privacy Policy Flow";
    L24:
        r2.a("Flow Type", r10);
        if (r9 == false) goto L42;
        AppLovinSdkConfiguration.ConsentFlowUserGeography r11 = this.h.q().getConsentFlowUserGeography();
        AppLovinSdkConfiguration.ConsentFlowUserGeography r12 = r3.f();
        AppLovinSdkConfiguration.ConsentFlowUserGeography r13 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        String r14 = "Other";
        if (r11 != r13) goto L30;
        String r15 = "GDPR";
    L33:
        r2.a("Consent Flow Geography", r15);
        if (zp.c(this.h) == false) goto L42;
        if (r12 != r13) goto L38;
        r14 = "GDPR";
    L41:
        r2.a("Debug User Geography", r14);
        goto L42
    L38:
        if (r11 == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) goto L41;
        r14 = "None";
        goto L41
    L30:
        if (r11 != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) goto L32;
        r15 = "Other";
        goto L33
    L32:
        r15 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L33
    L23:
        r10 = "MAX Terms Flow";
        goto L24
    L20:
        r9 = false;
        goto L21
    L9:
        r1 = this.h.x().l();
        r6 = this.h.x().F();
        if (r0 == false) goto L12;
        r5 = this.h.x().f().a();
    L12:
        if (r0 == false) goto L15;
        r7 = new StringBuilder();
        goto L14
    }

    @Override // java.lang.Runnable
    public void run() {
        String r2 = "succeeded";
        long r6 = System.currentTimeMillis();
        if (com.applovin.impl.sdk.t.a() == false) goto L71;
        this.c.a(this.b, "Initializing AppLovin SDK v" + AppLovinSdk.VERSION + "...");
    L71:
        this.h.F().e();     // Catch: Throwable -> L35
        this.h.F().a(aa.h);     // Catch: Throwable -> L35
        this.h.F().a(aa.i);     // Catch: Throwable -> L35
        this.h.D().b(a());     // Catch: Throwable -> L35
        this.h.D().e(a());     // Catch: Throwable -> L35
        this.h.l0().a(new yl(this.h), sm.b.f);     // Catch: Throwable -> L35
        if (this.h.y() == null) goto L8;
        this.h.y().l();     // Catch: Throwable -> L35
    L9:
        this.h.e0().c();     // Catch: Throwable -> L35
        this.h.v().l();     // Catch: Throwable -> L35
        if (zp.c(this.h) == false) goto L12;
        this.h.a();     // Catch: Throwable -> L35
    L12:
        this.h.l().collectAppHubData();     // Catch: Throwable -> L35
        h();     // Catch: Throwable -> L35
        if (((Boolean) this.h.a(oj.q4)).booleanValue() == false) goto L15;
        AppLovinSdkUtils.runOnUiThread(new i60(this));     // Catch: Throwable -> L35
    L15:
        g();     // Catch: Throwable -> L35
        this.h.a(true);     // Catch: Throwable -> L35
        this.h.Z().b();     // Catch: Throwable -> L35
        this.h.i().maybeFireAppKilledWhilePlayingAdPostback();     // Catch: Throwable -> L35
        this.h.C().maybeTrackAppOpenEvent();     // Catch: Throwable -> L35
        if (this.h.P().g() == false) goto L18;
    L23:
        this.h.P().e();     // Catch: Throwable -> L35
    L25:
        if (this.h.b0() == null) goto L27;
        this.h.b0().b((String) this.h.a(oj.f826J));
    L27:
        this.h.Y().i();
        if (((Boolean) this.h.a(oj.n0)).booleanValue() == false) goto L31;
        this.h.a(((Long) this.h.a(oj.o0)).longValue());
    L31:
        if (com.applovin.impl.sdk.t.a() == false) goto L75;
        com.applovin.impl.sdk.t r8 = this.c;
        String r9 = this.b;
        StringBuilder r10 = new StringBuilder();
        r10.append("AppLovin SDK ");
        r10.append(AppLovinSdk.VERSION);
        r10.append(" initialization ");
        if (this.h.y0() == true) goto L54;
    L53:
        r2 = "failed";
    L54:
        r10.append(r2);
        r10.append(" in ");
        r10.append(System.currentTimeMillis() - r6);
        r10.append("ms");
        r8.a(r9, r10.toString());
        return;
    L75:
        return;
    L18:
        if (((Boolean) this.h.a(qe.N6)).booleanValue() == false) goto L25;
        if (zp.c(this.h) == false) goto L25;
        if (this.h.D0() == false) goto L25;
    L8:
        this.h.x().P();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        com.applovin.impl.sdk.t.c("AppLovinSdk", "Failed to initialize SDK!", th);     // Catch: Throwable -> L56
        this.h.a(false);     // Catch: Throwable -> L56
        a(th);     // Catch: Throwable -> L56
        if (((Boolean) this.h.a(oj.j)).booleanValue() == false) goto L40;
        this.h.Z().a();     // Catch: Throwable -> L56
    L40:
        if (((Boolean) this.h.a(oj.i)).booleanValue() == false) goto L43;
        this.h.U0();     // Catch: Throwable -> L56
    L43:
        if (this.h.b0() == null) goto L45;
        this.h.b0().b((String) this.h.a(oj.f826J));
    L45:
        this.h.Y().i();
        if (((Boolean) this.h.a(oj.n0)).booleanValue() == false) goto L49;
        this.h.a(((Long) this.h.a(oj.o0)).longValue());
    L49:
        if (com.applovin.impl.sdk.t.a() == false) goto L76;
        r8 = this.c;
        r9 = this.b;
        r10 = new StringBuilder();
        r10.append("AppLovin SDK ");
        r10.append(AppLovinSdk.VERSION);
        r10.append(" initialization ");
        if (this.h.y0() == false) goto L53;
    L76:
        return;
    L56:
        th = move-exception;
        if (this.h.b0() == null) goto L60;
        this.h.b0().b((String) this.h.a(oj.f826J));
    L60:
        this.h.Y().i();
        if (((Boolean) this.h.a(oj.n0)).booleanValue() == false) goto L64;
        this.h.a(((Long) this.h.a(oj.o0)).longValue());
    L64:
        if (com.applovin.impl.sdk.t.a() == false) goto L70;
        com.applovin.impl.sdk.t r11 = this.c;
        String r12 = this.b;
        StringBuilder r13 = new StringBuilder();
        r13.append("AppLovin SDK ");
        r13.append(AppLovinSdk.VERSION);
        r13.append(" initialization ");
        if (this.h.y0() == true) goto L69;
        r2 = "failed";
    L69:
        r13.append(r2);
        r13.append(" in ");
        r13.append(System.currentTimeMillis() - r6);
        r13.append("ms");
        r11.a(r12, r13.toString());
    L70:
        throw th;
    }
}
