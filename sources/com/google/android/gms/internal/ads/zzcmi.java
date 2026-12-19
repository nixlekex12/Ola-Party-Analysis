package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmi implements zzdwm {
    private final Context zza;
    private final zzbmo zzb;
    private final zzcla zzc;
    private final zzcmi zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;

    /* synthetic */ zzcmi(zzcla r1, Context r2, zzbmo r3, zzcmh r4) {
        this.zzd = this;
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
        zzhkp r5 = zzhkq.zza(this);
        this.zze = r5;
        zzhkp r6 = zzhkq.zza(r3);
        this.zzf = r6;
        zzdwi r7 = new zzdwi(r6);
        this.zzg = r7;
        this.zzh = zzhko.zzc(new zzdwk(r5, r7));
    }

    static /* bridge */ /* synthetic */ Context zza(zzcmi r0) {
        return r0.zza;
    }

    static /* synthetic */ zzdwh zzc(zzcmi r0) {
        return zzdwi.zzc(r0.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzdwm
    public final zzdwd zzb() {
        return new zzcmc(this.zzc, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.ads.zzdwm
    public final zzdwj zzd() {
        return (zzdwj) this.zzh.zzb();
    }
}
