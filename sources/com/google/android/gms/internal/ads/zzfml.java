package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfml implements zzgfp {
    final /* synthetic */ zzfmn zza;
    final /* synthetic */ zzfmc zzb;

    zzfml(zzfmn r1, zzfmc r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        zzfmc r0 = this.zzb;
        r0.zzi(r2);
        r0.zzh(false);
        this.zza.zza(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zzb(Object r1) {
    }
}
