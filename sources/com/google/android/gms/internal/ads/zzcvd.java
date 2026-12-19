package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcvd implements zzgfp {
    final /* synthetic */ zzgfp zza;
    final /* synthetic */ zzcve zzb;

    zzcvd(zzcve r1, zzgfp r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        zzcve.zzc(this.zzb);
        this.zza.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r2) {
        zzcve.zzc(this.zzb);
        zzgfp r0 = this.zza;
        r0.zzb((zzcup) r2);
    }
}
