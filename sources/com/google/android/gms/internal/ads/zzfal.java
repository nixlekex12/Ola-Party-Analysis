package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfal implements zzexw {
    final zzgge zza;
    final String zzb;
    final zzcbm zzc;

    public zzfal(zzcbm r1, zzgge r2, String r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 47;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        final com.google.common.util.concurrent.m r1 = zzgft.zzh(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfX)).booleanValue() == false) goto L5;
        r1 = zzgft.zzh(null);
    L5:
        final com.google.common.util.concurrent.m r0 = zzgft.zzh(null);
        return zzgft.zzc(new com.google.common.util.concurrent.m[]{r1, r0}).zza(new zzfak(r1, r0), zzcci.zza);
    }
}
