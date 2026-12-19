package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class je implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.InterfaceC0128a {
    private final com.applovin.impl.mediation.ads.a.InterfaceC0128a a;

    public je(com.applovin.impl.mediation.ads.a.InterfaceC0128a r1) {
        this.a = r1;
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdClicked(MaxAd r2) {
        bc.a(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdCollapsed(MaxAd r2) {
        bc.b(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayFailed(MaxAd r2, MaxError r3) {
        bc.a(this.a, r2, r3);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdDisplayed(MaxAd r2) {
        bc.c(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdViewAdListener
    public void onAdExpanded(MaxAd r2) {
        bc.d(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdListener
    public void onAdHidden(MaxAd r2) {
        bc.e(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdRequestListener
    public void onAdRequestStarted(String r2) {
        bc.a(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd r2) {
        bc.a(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoCompleted(MaxAd r2) {
        bc.g(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onRewardedVideoStarted(MaxAd r2) {
        bc.h(this.a, r2);
    }

    @Override // com.applovin.mediation.MaxRewardedAdListener
    public void onUserRewarded(MaxAd r2, MaxReward r3) {
        bc.a(this.a, r2, r3);
    }
}
