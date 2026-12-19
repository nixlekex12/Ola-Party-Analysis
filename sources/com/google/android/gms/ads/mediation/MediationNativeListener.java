package com.google.android.gms.ads.mediation;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.internal.ads.zzbiq;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationNativeListener {
    void onAdClicked(@NonNull MediationNativeAdapter r1);

    void onAdClosed(@NonNull MediationNativeAdapter r1);

    @Deprecated
    void onAdFailedToLoad(@NonNull MediationNativeAdapter r1, int r2);

    void onAdFailedToLoad(@NonNull MediationNativeAdapter r1, @NonNull AdError r2);

    void onAdImpression(@NonNull MediationNativeAdapter r1);

    void onAdLeftApplication(@NonNull MediationNativeAdapter r1);

    void onAdLoaded(@NonNull MediationNativeAdapter r1, @NonNull UnifiedNativeAdMapper r2);

    void onAdOpened(@NonNull MediationNativeAdapter r1);

    void onVideoEnd(@NonNull MediationNativeAdapter r1);

    void zzd(MediationNativeAdapter r1, zzbiq r2);

    void zze(MediationNativeAdapter r1, zzbiq r2, String r3);
}
