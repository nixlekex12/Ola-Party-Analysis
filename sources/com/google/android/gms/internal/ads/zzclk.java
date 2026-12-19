package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzclk implements zzfbu {
    private final zzcla zza;
    private final zzclk zzb;
    private final zzhky zzc;
    private final zzhky zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;

    /* synthetic */ zzclk(zzcla r10, Context r11, String r12, zzclj r13) {
        this.zzb = this;
        this.zza = r10;
        zzhkp r14 = zzhkq.zza(r11);
        this.zzc = r14;
        zzhkp r15 = zzhkq.zza(r12);
        this.zzd = r15;
        zzfem r4 = new zzfem(r14, zzcla.zzac(r10), zzcla.zzai(r10));
        this.zze = r4;
        zzhky r16 = zzhko.zzc(new zzfcs(zzcla.zzac(r10)));
        this.zzf = r16;
        zzhky r5 = zzhko.zzc(new zzfcu(r14, zzcla.zzP(r10), zzcla.zzL(r10), r4, r16, zzfhq.zza(), zzcla.zzaI(r10)));
        this.zzg = r5;
        this.zzh = zzhko.zzc(new zzfda(zzcla.zzL(r10), r14, r15, r5, r16, zzcla.zzaI(r10), zzcla.zzV(r10)));
    }

    @Override // com.google.android.gms.internal.ads.zzfbu
    public final zzfcz zza() {
        return (zzfcz) this.zzh.zzb();
    }
}
