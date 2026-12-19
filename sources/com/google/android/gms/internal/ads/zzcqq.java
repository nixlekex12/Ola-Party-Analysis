package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqq implements zzhkp {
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
    private final zzhlg zzn;
    private final zzhlg zzo;

    public zzcqq(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10, zzhlg r11, zzhlg r12, zzhlg r13, zzhlg r14, zzhlg r15) {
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
        this.zzn = r14;
        this.zzo = r15;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* synthetic */ Object zzb() {
        Context r3 = ((zzcjj) this.zza).zza();
        zzgge r4 = zzcci.zza;
        zzhkx.zzb(r4);
        return new zzcqp(r3, r4, (Executor) this.zzc.zzb(), (ScheduledExecutorService) this.zzd.zzb(), ((zzcvj) this.zze).zza(), ((zzcvg) this.zzf).zza(), (zzfoa) this.zzg.zzb(), (zzfia) this.zzh.zzb(), (View) this.zzi.zzb(), (zzchd) this.zzj.zzb(), (zzaxd) this.zzk.zzb(), (zzbfs) this.zzl.zzb(), new zzbfu(), (zzfmn) this.zzn.zzb(), ((zzcyz) this.zzo).zza());
    }
}
