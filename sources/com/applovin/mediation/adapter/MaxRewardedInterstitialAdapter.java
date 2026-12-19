package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxRewardedInterstitialAdapter {
    void loadRewardedInterstitialAd(MaxAdapterResponseParameters r1, Activity r2, MaxRewardedInterstitialAdapterListener r3);

    void showRewardedInterstitialAd(MaxAdapterResponseParameters r1, Activity r2, MaxRewardedInterstitialAdapterListener r3);
}
