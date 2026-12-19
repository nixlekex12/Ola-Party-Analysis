package com.applovin.impl;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ig {
    protected final AppLovinAdBase a;
    protected final com.applovin.impl.sdk.k b;
    protected final com.applovin.impl.sdk.t c;
    protected final String d;
    protected boolean e;
    protected AdSession f;
    protected AdEvents g;

    public ig(AppLovinAdBase r4) {
        this.a = r4;
        this.b = r4.getSdk();
        this.c = r4.getSdk().L();
        String r0 = "AdEventTracker:" + r4.getAdIdNumber();
        if (StringUtils.isValidString(r4.getDspName()) == false) goto L5;
        r0 = r0 + ":" + r4.getDspName();
    L5:
        this.d = r0;
    }

    private /* synthetic */ void a(View r6, List r7) {
        this.f.registerAdView(r6);
        this.f.removeAllFriendlyObstructions();
        Iterator r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L14;
        kg r9 = (kg) r8.next();
        if (r9.c() == null) goto L4;
        this.f.addFriendlyObstruction(r9.c(), r9.b(), r9.a());     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L4;
        this.c.a(this.d, "Failed to add friendly obstruction (" + r9 + ")", th);
        goto L4
    }

    public static /* synthetic */ void a(ig r0) {
        r0.d();
    }

    private /* synthetic */ void a(String r3) {
        this.f.error(ErrorType.VIDEO, r3);
    }

    private /* synthetic */ void a(String r5, Runnable r6) {
    L10:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.c.a(this.d, "Failed to run operation: " + r5, th);
        return;
    L17:
        return;
    L3:
        if (this.e == true) goto L6;
        return;
    L6:
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.d, "Running operation: " + r5);     // Catch: Throwable -> L10
    L8:
        r6.run();     // Catch: Throwable -> L10
    }

    private /* synthetic */ void b() {
        this.e = false;
        this.f.finish();
        this.f = null;
        this.g = null;
    }

    private /* synthetic */ void b(WebView r4) {
        if (this.a.isOpenMeasurementEnabled() == true) goto L9;
        if (com.applovin.impl.sdk.t.a() == false) goto L43;
        this.c.d(this.d, "Skip starting session - Open Measurement disabled");
        return;
    L43:
        return;
    L9:
        if (this.f == null) goto L15;
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        this.c.k(this.d, "Attempting to start session again for ad: " + this.a);
        return;
    L44:
        return;
    L15:
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.c.a(this.d, "Starting session");
    L17:
        AdSessionConfiguration r0 = a();
        if (r0 != null) goto L20;
        return;
    L20:
        AdSessionContext r5 = a(r4);
        if (r5 != null) goto L41;
        return;
    L41:
        AdSession r6 = AdSession.createAdSession(r0, r5);     // Catch: Throwable -> L34
        this.f = r6;     // Catch: Throwable -> L34
        this.g = AdEvents.createAdEvents(r6);     // Catch: Throwable -> L29
        a(this.f);
        this.f.start();
        this.e = true;
        if (com.applovin.impl.sdk.t.a() == false) goto L45;
        this.c.a(this.d, "Session started");
        return;
    L45:
        return;
    L29:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L46;
        this.c.a(this.d, "Failed to create ad events", th);
        return;
    L46:
        return;
    L34:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L47;
        this.c.a(this.d, "Failed to create session", th);
        return;
    }

    public static /* synthetic */ void b(ig r0, WebView r1) {
        r0.b(r1);
    }

    private /* synthetic */ void c() {
        this.g.impressionOccurred();
    }

    public static /* synthetic */ void c(ig r0) {
        r0.c();
    }

    private /* synthetic */ void d() {
        this.g.loaded();
    }

    public static /* synthetic */ void d(ig r0, View r1, List r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void e(ig r0) {
        r0.b();
    }

    public static /* synthetic */ void f(ig r0, String r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void g(ig r0, String r1, Runnable r2) {
        r0.a(r1, r2);
    }

    protected abstract AdSessionConfiguration a();

    protected abstract AdSessionContext a(WebView r1);

    public void a(View r2) {
        b(r2, Collections.emptyList());
    }

    protected void a(AdSession r1) {
    }

    public void b(final View r3, final List r4) {
        b("update main view: " + r3, new sy(this, r3, r4));
    }

    public void b(final String r2) {
        b("track error", new ry(this, r2));
    }

    protected void b(final String r2, final Runnable r3) {
        AppLovinSdkUtils.runOnUiThread(new uy(this, r2, r3));
    }

    public void c(final WebView r2) {
        AppLovinSdkUtils.runOnUiThread(new qy(this, r2));
    }

    public void e() {
        c(null);
    }

    public void f() {
        b("stop session", new py(this));
    }

    public void g() {
        b("track impression event", new vy(this));
    }

    public void h() {
        b("track loaded", new ty(this));
    }
}
