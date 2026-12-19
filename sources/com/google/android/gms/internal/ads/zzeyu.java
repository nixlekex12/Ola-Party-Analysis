package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyu implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;

    public zzeyu(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    public static zzeys zza(zzcbp r9, Context r10, ScheduledExecutorService r11, Executor r12, int r13, boolean r14, boolean r15) {
        return new zzeys(r9, r10, r11, r12, r13, r14, r15);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcbp r1 = new zzcbp();
        Context r2 = ((zzcjj) this.zzb).zza();
        ScheduledExecutorService r3 = (ScheduledExecutorService) this.zzc.zzb();
        zzgge r4 = zzcci.zza;
        zzhkx.zzb(r4);
        return new zzeys(r1, r2, r3, r4, ((zzfba) this.zze).zza().intValue(), ((zzfbb) this.zzf).zza().booleanValue(), ((zzfbd) this.zzg).zza().booleanValue());
    }
}
