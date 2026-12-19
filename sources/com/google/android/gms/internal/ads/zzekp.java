package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzekp {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final zzcus zzc;
    private final zzelf zzd;
    private final zzfoa zze;
    private final zzggm zzf;
    private final AtomicBoolean zzg;
    private zzekq zzh;
    private zzfhf zzi;

    zzekp(Executor r2, ScheduledExecutorService r3, zzcus r4, zzelf r5, zzfoa r6) {
        this.zzf = zzggm.zze();
        this.zzg = new AtomicBoolean();
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    static /* bridge */ /* synthetic */ zzekq zza(zzekp r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ void zzc(zzekp r0, zzfgt r1) {
        r0.zze(r1);
    }

    private final synchronized com.google.common.util.concurrent.m zzd(zzfgt r5) {
        monitor-enter(this);
        Iterator r0 = r5.zza.iterator();     // Catch: Throwable -> L16
    L5:
        if (r0.hasNext() == false) goto L13;
        zzehl r1 = this.zzc.zza(r5.zzb, (String) r0.next());     // Catch: Throwable -> L16
        if (r1 == null) goto L5;
        if (r1.zzb(this.zzi, r5) == false) goto L5;
        com.google.common.util.concurrent.m r6 = zzgft.zzo(r1.zza(this.zzi, r5), r5.zzS, TimeUnit.MILLISECONDS, this.zzb);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r6;
    L13:
        com.google.common.util.concurrent.m r7 = zzgft.zzg(new zzdzd(3));     // Catch: Throwable -> L16
        monitor-exit(this);
        return r7;
    L16:
        th = move-exception;
        throw th;
    }

    private final void zze(@Nullable zzfgt r5) {
        com.google.common.util.concurrent.m r0 = zzd(r5);
        zzfoa r1 = this.zze;
        this.zzd.zzf(this.zzi, r5, r0, r1);
        zzgft.zzr(r0, new zzeko(this, r5), this.zza);
    }

    public final synchronized com.google.common.util.concurrent.m zzb(zzfhf r4) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.zzg.getAndSet(true) == false) goto L6;
    L12:
        zzggm r5 = this.zzf;     // Catch: Throwable -> L15
        monitor-exit(this);
        return r5;
    L6:
        if (r4.zzb.zza.isEmpty() == false) goto L8;
        this.zzf.zzd(new zzelj(3, zzelm.zzc(r4)));     // Catch: Throwable -> L15
        goto L12
    L8:
        this.zzi = r4;     // Catch: Throwable -> L15
        this.zzh = new zzekq(r4, this.zzd, this.zzf);     // Catch: Throwable -> L15
        this.zzd.zzk(r4.zzb.zza);     // Catch: Throwable -> L15
        zzekq r6 = this.zzh;     // Catch: Throwable -> L15
    L9:
        zzfgt r7 = r6.zza();     // Catch: Throwable -> L15
        if (r7 == null) goto L12;
        zze(r7);     // Catch: Throwable -> L15
        r6 = this.zzh;     // Catch: Throwable -> L15
        goto L9
    }
}
