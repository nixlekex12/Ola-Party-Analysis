package com.google.ads.mediation.applovin;

import android.content.Context;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private final AppLovinAdView a;

    private b(AppLovinSdk r2, AppLovinAdSize r3, Context r4) {
        this.a = new AppLovinAdView(r2, r3, r4);
    }

    public static b b(AppLovinSdk r1, AppLovinAdSize r2, Context r3) {
        return new b(r1, r2, r3);
    }

    public AppLovinAdView a() {
        return this.a;
    }

    public void c(AppLovinAd r2) {
        this.a.renderAd(r2);
    }

    public void d(AppLovinAdClickListener r2) {
        this.a.setAdClickListener(r2);
    }

    public void e(AppLovinAdDisplayListener r2) {
        this.a.setAdDisplayListener(r2);
    }

    public void f(AppLovinAdViewEventListener r2) {
        this.a.setAdViewEventListener(r2);
    }
}
