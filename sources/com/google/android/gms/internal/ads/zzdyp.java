package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: loaded from: classes3.dex */
final class zzdyp extends AppOpenAd.AppOpenAdLoadCallback {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzdyx zzc;

    zzdyp(zzdyx r1, String r2, String r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError r3) {
        zzdyx.zzd(this.zzc, zzdyx.zzc(r3), this.zzb);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final /* bridge */ /* synthetic */ void onAdLoaded(AppOpenAd r4) {
        String r0 = this.zzb;
        zzdyx r1 = this.zzc;
        String r2 = this.zza;
        r1.zzg(r2, r4, r0);
    }
}
