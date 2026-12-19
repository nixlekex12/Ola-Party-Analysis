package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzn extends zzbzg {
    private final RewardedAdLoadCallback zza;
    private final RewardedAd zzb;

    public zzbzn(RewardedAdLoadCallback r1, RewardedAd r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zze(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) {
        if (this.zza == null) goto L6;
        LoadAdError r3 = r2.zzb();
        this.zza.onAdFailedToLoad(r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg() {
        RewardedAdLoadCallback r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdLoaded(this.zzb);
        return;
    }
}
