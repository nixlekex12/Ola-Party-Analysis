package com.applovin.mediation;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* JADX INFO: loaded from: classes.dex */
class AppLovinBannerAdListener implements AppLovinAdLoadListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdViewEventListener {
    private final AppLovinAdView adView;
    private final ApplovinAdapter adapter;
    private final MediationBannerListener mediationBannerListener;
    private final String zoneId;

    AppLovinBannerAdListener(String r1, AppLovinAdView r2, ApplovinAdapter r3, MediationBannerListener r4) {
        this.adapter = r3;
        this.mediationBannerListener = r4;
        this.adView = r2;
        this.zoneId = r1;
    }

    static /* synthetic */ ApplovinAdapter access$000(AppLovinBannerAdListener r0) {
        return r0.adapter;
    }

    static /* synthetic */ MediationBannerListener access$100(AppLovinBannerAdListener r0) {
        return r0.mediationBannerListener;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd r2) {
        ApplovinAdapter.log(3, "Banner clicked.");
        this.mediationBannerListener.onAdClicked(this.adapter);
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adClosedFullscreen(AppLovinAd r1, AppLovinAdView r2) {
        ApplovinAdapter.log(3, "Banner closed fullscreen.");
        this.mediationBannerListener.onAdClosed(this.adapter);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd r2) {
        ApplovinAdapter.log(3, "Banner displayed.");
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adFailedToDisplay(AppLovinAd r1, AppLovinAdView r2, AppLovinAdViewDisplayErrorCode r3) {
        ApplovinAdapter.log(5, "Banner failed to display: " + r3);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd r2) {
        ApplovinAdapter.log(3, "Banner dismissed.");
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adLeftApplication(AppLovinAd r1, AppLovinAdView r2) {
        ApplovinAdapter.log(3, "Banner left application.");
        this.mediationBannerListener.onAdLeftApplication(this.adapter);
    }

    @Override // com.applovin.adview.AppLovinAdViewEventListener
    public void adOpenedFullscreen(AppLovinAd r1, AppLovinAdView r2) {
        ApplovinAdapter.log(3, "Banner opened fullscreen.");
        this.mediationBannerListener.onAdOpened(this.adapter);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r4) {
        ApplovinAdapter.log(3, "Banner did load ad: " + r4.getAdIdNumber() + " for zone: " + this.zoneId);
        this.adView.renderAd(r4);
        AppLovinSdkUtils.runOnUiThread(new AnonymousClass1(this));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r4) {
        final AdError r0 = AppLovinUtils.getAdError(r4);
        ApplovinAdapter.log(5, "Failed to load banner ad with error: " + r4);
        AppLovinSdkUtils.runOnUiThread(new AnonymousClass2(this, r0));
    }
}
