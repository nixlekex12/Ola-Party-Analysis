package com.google.android.gms.ads.mediation;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationBannerListener {
    void onAdClicked(@NonNull MediationBannerAdapter r1);

    void onAdClosed(@NonNull MediationBannerAdapter r1);

    @Deprecated
    void onAdFailedToLoad(@NonNull MediationBannerAdapter r1, int r2);

    void onAdFailedToLoad(@NonNull MediationBannerAdapter r1, @NonNull AdError r2);

    void onAdLeftApplication(@NonNull MediationBannerAdapter r1);

    void onAdLoaded(@NonNull MediationBannerAdapter r1);

    void onAdOpened(@NonNull MediationBannerAdapter r1);

    void zzb(@NonNull MediationBannerAdapter r1, @NonNull String r2, @NonNull String r3);
}
