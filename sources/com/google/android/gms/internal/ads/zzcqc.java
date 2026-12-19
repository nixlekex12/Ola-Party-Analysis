package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcqc implements zzgfp {
    final /* synthetic */ zzfoe zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcqd zzc;

    zzcqc(zzcqd r1, zzfoe r2, String r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(final Throwable r5) {
        zzgge r0 = zzcqd.zzf(this.zzc);
        final zzfoe r2 = this.zza;
        final String r3 = this.zzb;
        r0.zza(new zzcqa(this, r5, r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzcqd r0 = this.zzc;
        final zzfoe r1 = this.zza;
        final String r5 = (String) r4;
        zzcqd.zzf(r0).zza(new zzcqb(r1, r5));
    }
}
