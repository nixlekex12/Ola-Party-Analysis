package com.applovin.mediation.adapter;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxAppOpenAdapter {
    void loadAppOpenAd(@NonNull MaxAdapterResponseParameters r1, @Nullable Activity r2, @NonNull MaxAppOpenAdapterListener r3);

    void showAppOpenAd(@NonNull MaxAdapterResponseParameters r1, @Nullable Activity r2, @NonNull MaxAppOpenAdapterListener r3);
}
