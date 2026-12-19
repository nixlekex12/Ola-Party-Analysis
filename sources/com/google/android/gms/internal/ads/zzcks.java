package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
final class zzcks extends zzezk {
    private final zzfar zza;
    private final zzcla zzb;
    private final zzcks zzc;
    private final zzhky zzd;
    private final zzhky zze;
    private final zzhky zzf;
    private final zzhky zzg;
    private final zzhky zzh;
    private final zzhky zzi;
    private final zzhky zzj;
    private final zzhky zzk;
    private final zzhky zzl;
    private final zzhky zzm;
    private final zzhky zzn;

    /* synthetic */ zzcks(zzcla r6, zzfar r7, zzckr r8) {
        this.zzc = this;
        this.zzb = r6;
        this.zza = r7;
        zzfat r9 = new zzfat(r7);
        this.zzd = r9;
        zzhky r10 = zzhko.zzc(zzdtx.zza());
        this.zze = r10;
        zzhky r0 = zzhko.zzc(zzdtv.zza());
        this.zzf = r0;
        zzhky r1 = zzhko.zzc(zzdtz.zza());
        this.zzg = r1;
        zzhky r2 = zzhko.zzc(zzdub.zza());
        this.zzh = r2;
        zzhks r3 = zzhkt.zzc(4);
        r3.zzb(zzfln.zze, r10);
        r3.zzb(zzfln.zzg, r0);
        r3.zzb(zzfln.zzi, r1);
        r3.zzb(zzfln.zzk, r2);
        zzhkt r11 = r3.zzc();
        this.zzi = r11;
        zzhky r12 = zzhko.zzc(new zzduc(r9, zzcla.zzao(r6), zzfko.zza(), r11));
        this.zzj = r12;
        zzhlc r13 = zzhld.zza(0, 1);
        r13.zza(r12);
        zzhld r14 = r13.zzc();
        this.zzk = r14;
        zzflw r15 = new zzflw(r14);
        this.zzl = r15;
        this.zzm = zzhko.zzc(new zzflv(zzfko.zza(), zzcla.zzaD(r6), r15));
        this.zzn = zzhko.zzc(new zzfmo(zzcla.zzap(r6)));
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final zzexz zza() {
        Context r2 = zzcla.zzE(this.zzb).zzb();
        zzhkx.zzb(r2);
        zzcbm r1 = new zzcbm();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        zzfal r0 = new zzfal(r1, r3, zzfas.zza(this.zza));
        zzhkx.zzb(r3);
        ScheduledExecutorService r4 = (ScheduledExecutorService) zzcla.zzaD(this.zzb).zzb();
        zzfmn r5 = (zzfmn) this.zzn.zzb();
        zzdvc r6 = (zzdvc) zzcla.zzV(this.zzb).zzb();
        HashSet r7 = new HashSet();
        r7.add(new zzewe(r0, 0, r4));
        return new zzexz(r2, r3, r7, r5, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzezk
    public final zzflt zzb() {
        return (zzflt) this.zzm.zzb();
    }
}
