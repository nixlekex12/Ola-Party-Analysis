package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: classes3.dex */
final class zzdyu extends AdListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdyx zzb;

    zzdyu(zzdyx r1, String r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError r3) {
        zzdyx.zzd(this.zzb, zzdyx.zzc(r3), this.zza);
    }
}
