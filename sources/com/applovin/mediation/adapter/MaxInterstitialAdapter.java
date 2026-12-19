package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxInterstitialAdapter {
    void loadInterstitialAd(MaxAdapterResponseParameters r1, Activity r2, MaxInterstitialAdapterListener r3);

    void showInterstitialAd(MaxAdapterResponseParameters r1, Activity r2, MaxInterstitialAdapterListener r3);
}
