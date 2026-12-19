package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
final class zzclu implements zzfdi {
    private final Context zza;
    private final com.google.android.gms.ads.internal.client.zzq zzb;
    private final String zzc;
    private final zzcla zzd;
    private final zzclu zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;
    private final zzhky zzi;
    private final zzhky zzj;
    private final zzhky zzk;

    /* synthetic */ zzclu(zzcla r10, Context r11, String r12, com.google.android.gms.ads.internal.client.zzq r13, zzclt r14) {
        this.zze = this;
        this.zzd = r10;
        this.zza = r11;
        this.zzb = r13;
        this.zzc = r12;
        zzhkp r1 = zzhkq.zza(r11);
        this.zzf = r1;
        zzhkp r3 = zzhkq.zza(r13);
        this.zzg = r3;
        zzhky r5 = zzhko.zzc(new zzepd(zzcla.zzV(r10)));
        this.zzh = r5;
        zzhky r6 = zzhko.zzc(zzepi.zza());
        this.zzi = r6;
        zzhky r8 = zzhko.zzc(zzdej.zza());
        this.zzj = r8;
        this.zzk = zzhko.zzc(new zzfdg(r1, zzcla.zzP(r10), r3, zzcla.zzL(r10), r5, r6, zzfhq.zza(), r8));
    }

    @Override // com.google.android.gms.internal.ads.zzfdi
    public final zzeoi zza() {
        zzfdf r5 = (zzfdf) this.zzk.zzb();
        zzepc r6 = (zzepc) this.zzh.zzb();
        VersionInfoParcel r7 = zzcla.zzE(this.zzd).zze();
        zzhkx.zzb(r7);
        zzdvc r8 = (zzdvc) zzcla.zzV(this.zzd).zzb();
        return new zzeoi(this.zza, this.zzb, this.zzc, r5, r6, r7, r8);
    }
}
