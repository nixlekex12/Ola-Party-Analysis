package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzcvc implements zzgfp {
    final /* synthetic */ zzgfp zza;
    final /* synthetic */ zzcve zzb;

    zzcvc(zzcve r1, zzgfp r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        this.zza.zza(r2);
        zzcve.zzc(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        List r4 = ((zzcux) r3).zza;
        zzgfp r0 = this.zza;
        zzcve.zzb(this.zzb, r4, r0);
    }
}
