package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.MaxAdapterError;

/* JADX INFO: loaded from: classes.dex */
public interface MaxAdViewAdapterListener extends MaxAdapterListener {
    void onAdViewAdClicked();

    void onAdViewAdClicked(@Nullable Bundle r1);

    void onAdViewAdCollapsed();

    void onAdViewAdCollapsed(@Nullable Bundle r1);

    void onAdViewAdDisplayFailed(MaxAdapterError r1);

    void onAdViewAdDisplayFailed(MaxAdapterError r1, @Nullable Bundle r2);

    void onAdViewAdDisplayed();

    void onAdViewAdDisplayed(@Nullable Bundle r1);

    void onAdViewAdExpanded();

    void onAdViewAdExpanded(@Nullable Bundle r1);

    void onAdViewAdHidden();

    void onAdViewAdHidden(@Nullable Bundle r1);

    void onAdViewAdLoadFailed(MaxAdapterError r1);

    void onAdViewAdLoaded(View r1);

    void onAdViewAdLoaded(View r1, @Nullable Bundle r2);
}
