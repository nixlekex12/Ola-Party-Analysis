package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;

/* JADX INFO: loaded from: classes.dex */
public interface MaxInterstitialAdapterListener extends MaxAdapterListener {
    void onInterstitialAdClicked();

    void onInterstitialAdClicked(@Nullable Bundle r1);

    void onInterstitialAdDisplayFailed(MaxAdapterError r1);

    void onInterstitialAdDisplayFailed(MaxAdapterError r1, @Nullable Bundle r2);

    void onInterstitialAdDisplayed();

    void onInterstitialAdDisplayed(@Nullable Bundle r1);

    void onInterstitialAdHidden();

    void onInterstitialAdHidden(@Nullable Bundle r1);

    void onInterstitialAdLoadFailed(MaxAdapterError r1);

    void onInterstitialAdLoaded();

    void onInterstitialAdLoaded(@Nullable Bundle r1);
}
