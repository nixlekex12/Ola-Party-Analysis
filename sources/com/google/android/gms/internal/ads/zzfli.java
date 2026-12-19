package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfli implements zzgfp {
    final /* synthetic */ zzfky zza;
    final /* synthetic */ zzflk zzb;

    zzfli(zzflk r1, zzfky r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzfll.zzc(this.zzb.zza).zzb(this.zza, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object r2) {
        zzfll.zzc(this.zzb.zza).zzd(this.zza);
    }
}
