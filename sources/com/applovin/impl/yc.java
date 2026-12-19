package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.hybridAds.MaxHybridMRecAdActivity;
import com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity;

/* JADX INFO: loaded from: classes.dex */
public class yc {
    private final com.applovin.impl.sdk.k a;

    private static class a extends p {
        private final de a;
        private final com.applovin.impl.sdk.k b;
        private final MaxAdapterListener c;

        public a(de r1, com.applovin.impl.sdk.k r2, MaxAdapterListener r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r4, Bundle r5) {
            if ((r4 instanceof MaxHybridMRecAdActivity) == false) goto L6;
            ((MaxHybridMRecAdActivity) r4).a(this.a.G(), this.a.x(), this.b, this.c);
            return;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if ((r2 instanceof MaxHybridMRecAdActivity) == true) goto L5;
            return;
        L5:
            if (r2.isChangingConfigurations() == false) goto L7;
            return;
        L7:
            if (this.a.v().get() == false) goto L12;
            this.b.e().b(this);
            return;
        }
    }

    private static class b extends p {
        private final de a;
        private final com.applovin.impl.sdk.k b;
        private final MaxAdapterListener c;

        public b(de r1, com.applovin.impl.sdk.k r2, MaxAdapterListener r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r4, Bundle r5) {
            if ((r4 instanceof MaxHybridNativeAdActivity) == false) goto L6;
            ((MaxHybridNativeAdActivity) r4).a(this.a.G(), this.a.getNativeAd(), this.b, this.c);
            return;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if ((r2 instanceof MaxHybridNativeAdActivity) == true) goto L5;
            return;
        L5:
            if (r2.isChangingConfigurations() == false) goto L7;
            return;
        L7:
            if (this.a.v().get() == false) goto L12;
            this.b.e().b(this);
            return;
        }
    }

    public yc(com.applovin.impl.sdk.k r1) {
        this.a = r1;
    }

    public void a(de r4, Activity r5, MaxAdapterListener r6) {
        zp.b();
        if (r5 != null) goto L7;
        r5 = this.a.e().b();
    L7:
        if (r4.getNativeAd() == null) goto L14;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.L().a("MaxHybridAdService", "Showing fullscreen native ad...");
    L11:
        b r0 = new b(r4, this.a, r6);
        this.a.e().a(r0);
        Intent r7 = new Intent(r5, MaxHybridNativeAdActivity.class);
    L12:
        r5.startActivity(r7);
        return;
    L14:
        if (r4.x() == null) goto L20;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.a.L().a("MaxHybridAdService", "Showing fullscreen MREC ad...");
    L18:
        a r1 = new a(r4, this.a, r6);
        this.a.e().a(r1);
        r7 = new Intent(r5, MaxHybridMRecAdActivity.class);
        goto L12
    L20:
        if ((r6 instanceof MaxInterstitialAdapterListener) == false) goto L23;
        ((MaxInterstitialAdapterListener) r6).onInterstitialAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
        return;
    L23:
        if ((r6 instanceof MaxAppOpenAdapterListener) == false) goto L27;
        ((MaxAppOpenAdapterListener) r6).onAppOpenAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
        return;
    L27:
        throw new IllegalStateException("Failed to display hybrid ad: neither native nor adview ad");
    }
}
