package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.mediation.MediationAdRequest;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface CustomEventInterstitial extends CustomEvent {
    void requestInterstitialAd(@NonNull Context r1, @NonNull CustomEventInterstitialListener r2, @Nullable String r3, @NonNull MediationAdRequest r4, @Nullable Bundle r5);

    void showInterstitial();
}
