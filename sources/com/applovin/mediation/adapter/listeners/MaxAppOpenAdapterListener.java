package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;

/* JADX INFO: loaded from: classes.dex */
public interface MaxAppOpenAdapterListener extends MaxAdapterListener {
    void onAppOpenAdClicked();

    void onAppOpenAdClicked(@Nullable Bundle r1);

    void onAppOpenAdDisplayFailed(MaxAdapterError r1);

    void onAppOpenAdDisplayFailed(MaxAdapterError r1, @Nullable Bundle r2);

    void onAppOpenAdDisplayed();

    void onAppOpenAdDisplayed(@Nullable Bundle r1);

    void onAppOpenAdHidden();

    void onAppOpenAdHidden(@Nullable Bundle r1);

    void onAppOpenAdLoadFailed(MaxAdapterError r1);

    void onAppOpenAdLoaded();

    void onAppOpenAdLoaded(@Nullable Bundle r1);
}
