package com.applovin.mediation.rtb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.a;
import com.google.ads.mediation.applovin.f;
import com.google.ads.mediation.applovin.g;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinRtbRewardedRenderer extends f {
    private AppLovinAd appLovinAd;

    public AppLovinRtbRewardedRenderer(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull a r4, @NonNull g r5) {
        super(r1, r2, r3, r4, r5);
    }

    @Override // com.google.ads.mediation.applovin.f, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(@NonNull AppLovinAd r1) {
        this.appLovinAd = r1;
        super.adReceived(r1);
    }

    @Override // com.google.ads.mediation.applovin.f
    public void loadAd() {
        Context r0 = this.adConfiguration.getContext();
        AppLovinSdk r1 = this.appLovinInitializer.e(this.adConfiguration.getServerParameters(), r0);
        this.appLovinSdk = r1;
        AppLovinIncentivizedInterstitial r2 = this.appLovinAdFactory.b(r1);
        this.incentivizedInterstitial = r2;
        r2.setExtraInfo("google_watermark", this.adConfiguration.getWatermark());
        this.appLovinSdk.getAdService().loadNextAdForAdToken(this.adConfiguration.getBidResponse(), this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r10) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.adConfiguration.getMediationExtras()));
        this.incentivizedInterstitial.show(this.appLovinAd, r10, this, this, this, this);
    }
}
