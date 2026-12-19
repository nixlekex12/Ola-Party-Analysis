package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzcqo implements zzgfp {
    final /* synthetic */ String zza;
    final /* synthetic */ zzcqp zzb;

    zzcqo(zzcqp r1, String r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r9) {
        zzcqp r10 = this.zzb;
        zzfia r0 = zzcqp.zzj(r10);
        zzfoa r1 = zzcqp.zzk(r10);
        zzfhf r2 = zzcqp.zzi(r10);
        zzfgt r3 = zzcqp.zzh(r10);
        List r7 = zzcqp.zzl(r10);
        r0.zza(r1.zzd(r2, r3, false, this.zza, null, r7));
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r9) {
        zzcqp r0 = this.zzb;
        String r5 = this.zza;
        String r6 = (String) r9;
        zzcqp.zzj(r0).zza(zzcqp.zzk(r0).zzd(zzcqp.zzi(r0), zzcqp.zzh(r0), false, r5, r6, zzcqp.zzl(r0)));
    }
}
