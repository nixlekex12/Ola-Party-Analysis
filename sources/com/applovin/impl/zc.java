package com.applovin.impl;

import android.content.Context;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class zc extends MaxNativeAdListener implements MaxAdRevenueListener {
    private final int a;
    private final MaxNativeAdLoader b;
    private final Queue c;
    private boolean d;
    private final Object f;
    private a g;

    public interface a {
        void onAdRevenuePaid(MaxAd r1);

        void onNativeAdClicked(MaxAd r1);

        void onNativeAdLoadFailed(String r1, MaxError r2);

        void onNativeAdLoaded();
    }

    public zc(MaxAdPlacerSettings r2, Context r3, a r4) {
        this.c = new LinkedList();
        this.d = false;
        this.f = new Object();
        this.a = r2.getMaxPreloadedAdCount();
        this.g = r4;
        MaxNativeAdLoader r5 = new MaxNativeAdLoader(r2.getAdUnitId(), r3);
        this.b = r5;
        r5.setNativeAdListener(this);
        r5.setRevenueListener(this);
        r5.setPlacement(r2.getPlacement());
        r5.setLocalExtraParameter("ad_request_type", com.applovin.impl.mediation.d.b.h);
    }

    public void a() {
        Object r0 = this.f;
        monitor-enter(r0);
        Iterator r1 = this.c.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        a((MaxAd) r1.next());     // Catch: Throwable -> L11
        goto L6
    L8:
        this.c.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void a(MaxAd r2) {
        this.b.destroy(r2);
    }

    public boolean a(MaxNativeAdView r2, MaxAd r3) {
        return this.b.render(r2, r3);
    }

    public MaxAd b() {
        Object r0 = this.f;
        monitor-enter(r0);
        MaxAd r1 = null;
    L17:
    L14:
        th = move-exception;
        throw th;
    L6:
        if (this.c.isEmpty() == true) goto L11;
        if (r1 == null) goto L10;
        if (r1.getNativeAd().isExpired() == false) goto L11;
    L10:
        r1 = (MaxAd) this.c.remove();     // Catch: Throwable -> L14
    L11:
        e();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r1;
    }

    public void c() {
        this.g = null;
        a();
        this.b.destroy();
    }

    public boolean d() {
        Object r0 = this.f;
        monitor-enter(r0);
        boolean r1 = !this.c.isEmpty();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void e() {
        Object r0 = this.f;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.d == false) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.c.size() >= this.a) goto L9;
        this.d = true;     // Catch: Throwable -> L11
        this.b.loadAd();     // Catch: Throwable -> L11
        goto L9
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd r2) {
        a r0 = this.g;
        if (r0 == null) goto L6;
        r0.onAdRevenuePaid(r2);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdClicked(MaxAd r2) {
        a r0 = this.g;
        if (r0 == null) goto L6;
        r0.onNativeAdClicked(r2);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoadFailed(String r2, MaxError r3) {
        a r0 = this.g;
        if (r0 == null) goto L6;
        r0.onNativeAdLoadFailed(r2, r3);
        return;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoaded(MaxNativeAdView r2, MaxAd r3) {
        Object r4 = this.f;
        monitor-enter(r4);
        this.c.add(r3);     // Catch: Throwable -> L10
        this.d = false;     // Catch: Throwable -> L10
        e();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        a r5 = this.g;
        if (r5 == null) goto L15;
        r5.onNativeAdLoaded();
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
