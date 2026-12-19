package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbzz implements zzgfp {
    final /* synthetic */ com.google.common.util.concurrent.m zza;

    zzbzz(zzcaa r1, com.google.common.util.concurrent.m r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        zzcaa.zzc().remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r2) {
        Void r3 = (Void) r2;
        zzcaa.zzc().remove(this.zza);
    }
}
