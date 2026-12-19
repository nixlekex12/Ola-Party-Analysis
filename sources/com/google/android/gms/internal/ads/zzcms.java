package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcms implements zzfez {
    private final zzcla zza;
    private final zzcms zzb;
    private final zzhky zzc;
    private final zzhky zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;
    private final zzhky zzi;

    /* synthetic */ zzcms(zzcla r18, Context r19, String r20, com.google.android.gms.ads.internal.client.zzq r21, zzcmr r22) {
        this.zzb = this;
        this.zza = r18;
        zzhkp r9 = zzhkq.zza(r19);
        this.zzc = r9;
        zzhkp r10 = zzhkq.zza(r21);
        this.zzd = r10;
        zzhkp r11 = zzhkq.zza(r20);
        this.zze = r11;
        zzhky r12 = zzhko.zzc(new zzepd(zzcla.zzV(r18)));
        this.zzf = r12;
        zzhky r13 = zzhko.zzc(new zzffx(zzcla.zzac(r18)));
        this.zzg = r13;
        zzhky r5 = zzhko.zzc(new zzfex(r9, zzcla.zzP(r18), zzcla.zzL(r18), r12, r13, zzfhq.zza()));
        this.zzh = r5;
        this.zzi = zzhko.zzc(new zzepl(r9, r10, r11, r5, r12, r13, zzcla.zzaI(r18), zzcla.zzas(r18), zzcla.zzV(r18)));
    }

    @Override // com.google.android.gms.internal.ads.zzfez
    public final zzepk zza() {
        return (zzepk) this.zzi.zzb();
    }
}
