package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzcqn implements zzgfp {
    final /* synthetic */ zzcqp zza;

    zzcqn(zzcqp r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r9) {
        zzcqp r0 = this.zza;
        String r6 = (String) r9;
        zzfia r10 = zzcqp.zzj(r0);
        List r1 = zzcqp.zzk(r0).zzd(zzcqp.zzi(r0), zzcqp.zzh(r0), false, "", r6, zzcqp.zzh(r0).zzc);
        zzcqp r2 = this.zza;
        int r3 = 1;
        if (true != com.google.android.gms.ads.internal.zzu.zzo().zzA(zzcqp.zzg(r2))) goto L6;
        r3 = 2;
    L6:
        r10.zzc(r1, r3);
    }
}
