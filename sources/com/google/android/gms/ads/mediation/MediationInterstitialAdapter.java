package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationInterstitialAdapter extends MediationAdapter {
    void requestInterstitialAd(@NonNull Context r1, @NonNull MediationInterstitialListener r2, @NonNull Bundle r3, @NonNull MediationAdRequest r4, @Nullable Bundle r5);

    void showInterstitial();
}
