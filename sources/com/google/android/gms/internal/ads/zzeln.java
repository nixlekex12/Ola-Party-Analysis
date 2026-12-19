package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeln implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;
    private final zzhlg zzj;
    private final zzhlg zzk;
    private final zzhlg zzl;
    private final zzhlg zzm;

    public zzeln(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10, zzhlg r11, zzhlg r12, zzhlg r13) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
    }

    public final zzelm zza() {
        Context r2 = ((zzcjj) this.zza).zza();
        zzflt r3 = (zzflt) this.zzb.zzb();
        zzelf r4 = (zzelf) this.zzc.zzb();
        zzczn r5 = (zzczn) this.zzd.zzb();
        zzfoa r6 = (zzfoa) this.zze.zzb();
        zzfoe r7 = (zzfoe) this.zzf.zzb();
        zzcus r8 = (zzcus) this.zzg.zzb();
        zzgge r9 = zzcci.zza;
        zzhkx.zzb(r9);
        return new zzelm(r2, r3, r4, r5, r6, r7, r8, r9, (ScheduledExecutorService) this.zzi.zzb(), (zzehq) this.zzj.zzb(), (zzfmn) this.zzk.zzb(), ((zzekr) this.zzl).zza(), (zzdux) this.zzm.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
