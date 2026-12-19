package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfbm implements zzexw {
    private final zzcby zza;
    private final boolean zzb;
    private final boolean zzc;
    private final ScheduledExecutorService zzd;
    private final zzgge zze;
    private final String zzf;
    private final zzcbn zzg;

    zzfbm(zzcby r1, boolean r2, boolean r3, zzcbn r4, zzgge r5, String r6, ScheduledExecutorService r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzg = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzd = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 50;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzhq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L10;
        if (this.zzc == false) goto L10;
        return zzgft.zzh(null);
    L10:
        if (this.zzb == false) goto L12;
        com.google.common.util.concurrent.m r1 = zzgft.zzm(zzgft.zzh(null), new zzfbk(), this.zze);
        long r2 = ((Long) zzbgy.zzc.zze()).longValue();
        ScheduledExecutorService r3 = this.zzd;
        return zzgft.zze(zzgft.zzo(r1, r2, TimeUnit.MILLISECONDS, r3), Exception.class, new zzfbl(this), this.zze);
    L12:
        return zzgft.zzh(null);
    }

    final /* synthetic */ zzfbn zzc(Exception r3) {
        this.zza.zzw(r3, "TrustlessTokenSignal");
        return null;
    }
}
