package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmw implements zzfgn {
    private final zzcla zza;
    private final zzcmw zzb;
    private final zzhky zzc;
    private final zzhky zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;
    private final zzhky zzi;
    private final zzhky zzj;

    /* synthetic */ zzcmw(zzcla r11, Context r12, String r13, zzcmv r14) {
        this.zzb = this;
        this.zza = r11;
        zzhkp r15 = zzhkq.zza(r12);
        this.zzc = r15;
        zzfen r4 = new zzfen(r15, zzcla.zzac(r11), zzcla.zzai(r11));
        this.zzd = r4;
        zzhky r16 = zzhko.zzc(new zzffx(zzcla.zzac(r11)));
        this.zze = r16;
        zzhky r8 = zzhko.zzc(zzfhl.zza());
        this.zzf = r8;
        zzhky r2 = zzhko.zzc(new zzfgh(r15, zzcla.zzP(r11), zzcla.zzL(r11), r4, r16, zzfhq.zza(), r8));
        this.zzg = r2;
        this.zzh = zzhko.zzc(new zzfgr(r2, r16, r8));
        zzhkp r1 = zzhkq.zzc(r13);
        this.zzi = r1;
        this.zzj = zzhko.zzc(new zzfgl(r1, r2, r15, r16, r8, zzcla.zzaI(r11), zzcla.zzas(r11), zzcla.zzV(r11)));
    }

    @Override // com.google.android.gms.internal.ads.zzfgn
    public final zzfgk zza() {
        return (zzfgk) this.zzj.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzfgn
    public final zzfgq zzb() {
        return (zzfgq) this.zzh.zzb();
    }
}
