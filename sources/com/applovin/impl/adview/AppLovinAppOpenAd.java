package com.applovin.impl.adview;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAppOpenAd {
    private final AppLovinInterstitialAdDialog a;

    public AppLovinAppOpenAd(@NonNull AppLovinSdk r2) {
        this.a = AppLovinInterstitialAd.create(r2, com.applovin.impl.sdk.k.k());
    }

    public void setAdClickListener(@Nullable AppLovinAdClickListener r2) {
        this.a.setAdClickListener(r2);
    }

    public void setAdDisplayListener(@Nullable AppLovinAdDisplayListener r2) {
        this.a.setAdDisplayListener(r2);
    }

    public void setAdVideoPlaybackListener(@Nullable AppLovinAdVideoPlaybackListener r2) {
        this.a.setAdVideoPlaybackListener(r2);
    }

    public void show(@NonNull AppLovinAd r2) {
        this.a.showAndRender(r2);
    }

    @NonNull
    public String toString() {
        return "AppLovinAppOpenAd{}";
    }
}
