package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: classes2.dex */
final class zzdz extends zzaz {
    final /* synthetic */ zzea zza;

    zzdz(zzea r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzaz, com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError r3) {
        zzea r0 = this.zza;
        zzea.zze(r0).zzb(r0.zzi());
        super.onAdFailedToLoad(r3);
    }

    @Override // com.google.android.gms.ads.internal.client.zzaz, com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        zzea r0 = this.zza;
        zzea.zze(r0).zzb(r0.zzi());
        super.onAdLoaded();
    }
}
