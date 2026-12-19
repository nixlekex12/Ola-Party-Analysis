package com.applovin.impl;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import com.live.party.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class mg {
    private final com.applovin.impl.sdk.k a;
    private final Context b;
    private String c;

    public mg(com.applovin.impl.sdk.k r1) {
        this.a = r1;
        this.b = com.applovin.impl.sdk.k.k();
    }

    public static /* synthetic */ void a(mg r0) {
        r0.f();
    }

    public static /* synthetic */ void b(mg r0) {
        r0.g();
    }

    private /* synthetic */ void f() {
        if (this.c == null) goto L38;
        return;
    L38:
        BufferedReader r3 = new BufferedReader(new InputStreamReader(this.b.getResources().openRawResource(R.raw.omsdk_v1_4_12)));     // Catch: Throwable -> L25
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L12
    L7:
        String r4 = r3.readLine();     // Catch: Throwable -> L12
        if (r4 == null) goto L10;
        r2.append(r4);     // Catch: Throwable -> L12
        goto L7
    L10:
        this.c = r2.toString();     // Catch: Throwable -> L12
    L36:
        r3.close();     // Catch: IOException -> L16
        return;
    L16:
        e = move-exception;
        Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e);
        return;
    L12:
        th = move-exception;
        Log.e("OpenMeasurementService", "Failed to load JavaScript Open Measurement SDK", th);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r3.close();     // Catch: IOException -> L22
    L24:
        throw th;
    L22:
        e = move-exception;
        Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e);
    L25:
        th = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L42;
        this.a.L().a("OpenMeasurementService", "Failed to retrieve resource omsdk_v1_4_12.js", th);
        return;
    }

    private /* synthetic */ void g() {
        long r0 = System.currentTimeMillis();
        Omid.activate(this.b);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        com.applovin.impl.sdk.t r2 = this.a.L();
        StringBuilder r3 = new StringBuilder();
        r3.append("Init ");
        if (d() == false) goto L7;
        String r4 = "succeeded";
    L8:
        r3.append(r4);
        r3.append(" and took ");
        r3.append(System.currentTimeMillis() - r0);
        r3.append("ms");
        r2.a("OpenMeasurementService", r3.toString());
        goto L9
    L7:
        r4 = "failed";
    L9:
        h();
    }

    private void h() {
        this.a.l0().a(new kn(this.a, "OpenMeasurementService", new yz(this)), sm.b.f);
    }

    public String a() {
        return this.c;
    }

    public String a(String r5) {
    L10:
        th = move-exception;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.a.L().a("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
    L14:
        return r5;
    L3:
        if (e() == false) goto L7;
        String r0 = ng.a(this.a);     // Catch: Throwable -> L10
        if (StringUtils.isValidString(r0) == false) goto L7;
        String r1 = ScriptInjector.injectScriptContentIntoHtml(r0, r5);     // Catch: Throwable -> L10
    L8:
        return ScriptInjector.injectScriptContentIntoHtml(this.c, r1);
    L7:
        r1 = r5;
        goto L8
    }

    public Partner b() {
        return Partner.createPartner((String) this.a.a(oj.f0), AppLovinSdk.VERSION);
    }

    public String c() {
        return Omid.getVersion();
    }

    public boolean d() {
        return Omid.isActive();
    }

    public boolean e() {
        String r0 = this.a.g0().getExtraParameters().get("enable_omsdk_testing");
        if (StringUtils.isValidString(r0) == true) goto L5;
        return false;
    L5:
        return Boolean.parseBoolean(r0);
    }

    public void i() {
        if (((Boolean) this.a.a(oj.e0)).booleanValue() == false) goto L9;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("OpenMeasurementService", "Initializing Open Measurement SDK v" + c() + "...");
    L7:
        AppLovinSdkUtils.runOnUiThread(new xz(this));
        return;
    }
}
