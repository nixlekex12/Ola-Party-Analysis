package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzt extends zzbzg {
    private final RewardedInterstitialAdLoadCallback zza;
    private final zzbzu zzb;

    public zzbzt(RewardedInterstitialAdLoadCallback r1, zzbzu r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zze(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) {
        RewardedInterstitialAdLoadCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdFailedToLoad(r2.zzb());
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg() {
        RewardedInterstitialAdLoadCallback r0 = this.zza;
        if (r0 == null) goto L8;
        zzbzu r1 = this.zzb;
        if (r1 == null) goto L9;
        r0.onAdLoaded(r1);
        return;
    L9:
        return;
    }
}
