package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxRewardedAdapter {
    void loadRewardedAd(MaxAdapterResponseParameters r1, Activity r2, MaxRewardedAdapterListener r3);

    void showRewardedAd(MaxAdapterResponseParameters r1, Activity r2, MaxRewardedAdapterListener r3);
}
