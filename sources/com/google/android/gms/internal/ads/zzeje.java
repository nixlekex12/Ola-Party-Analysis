package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzeje implements zzgfp {
    final /* synthetic */ zzejf zza;

    zzeje(zzejf r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        com.google.android.gms.ads.internal.client.zze r0 = zzejf.zzd(this.zza).zzd().zza(r3);
        zzejf.zze(this.zza).zzdB(r0);
        zzfil.zzb(r0.zza, r3, "DelayedBannerAd.onFailure");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* synthetic */ void zzb(Object r1) {
        ((zzcsf) r1).zzj();
    }
}
