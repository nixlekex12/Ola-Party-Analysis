package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.br;
import com.applovin.impl.cr;
import com.applovin.impl.ee;
import com.applovin.impl.sdk.t;

/* JADX INFO: loaded from: classes.dex */
public class b implements cr.a {
    private final com.applovin.impl.sdk.k a;
    private final ee b;
    private final cr c;
    private final br d;
    private final a.InterfaceC0128a e;

    public b(ee r1, ViewGroup r2, a.InterfaceC0128a r3, com.applovin.impl.sdk.k r4) {
        this.a = r4;
        this.b = r1;
        this.e = r3;
        this.d = new br(r2, r4);
        cr r5 = new cr(r2, r4, this);
        this.c = r5;
        r5.a(r1);
        r4.L();
        if (t.a() == false) goto L6;
        r4.L().a("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        return;
    }

    private void a(long r4) {
        if (this.b.p0().compareAndSet(false, true) == false) goto L9;
        this.a.L();
        if (t.a() == false) goto L7;
        this.a.L().a("MaxNativeAdView", "Scheduling viewability impression for ad...");
    L7:
        this.a.S().processViewabilityAdImpressionPostback(this.b, r4, this.e);
        return;
    }

    public void a() {
        this.c.b();
    }

    public ee b() {
        return this.b;
    }

    public void c() {
        this.a.L();
        if (t.a() == false) goto L6;
        this.a.L().a("MaxNativeAdView", "Handling view attached to window");
    L6:
        if (this.b.n0().compareAndSet(false, true) == false) goto L16;
        this.a.L();
        if (t.a() == false) goto L11;
        this.a.L().a("MaxNativeAdView", "Scheduling impression for ad manually...");
    L11:
        if (this.b.getNativeAd().isExpired() == false) goto L13;
        t.h("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
    L14:
        this.a.S().processRawAdImpression(this.b, this.e);
        return;
    L13:
        this.a.f().a(this.b);
        goto L14
    }

    @Override // com.applovin.impl.cr.a
    public void onLogVisibilityImpression() {
        a(this.d.a(this.b));
    }
}
