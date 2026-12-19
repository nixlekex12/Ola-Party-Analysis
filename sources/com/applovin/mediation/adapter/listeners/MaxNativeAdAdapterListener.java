package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.nativeAds.MaxNativeAd;

/* JADX INFO: loaded from: classes.dex */
public interface MaxNativeAdAdapterListener extends MaxAdapterListener {
    void onNativeAdClicked();

    void onNativeAdClicked(@Nullable Bundle r1);

    void onNativeAdDisplayed(@Nullable Bundle r1);

    void onNativeAdLoadFailed(MaxAdapterError r1);

    void onNativeAdLoaded(MaxNativeAd r1, @Nullable Bundle r2);
}
