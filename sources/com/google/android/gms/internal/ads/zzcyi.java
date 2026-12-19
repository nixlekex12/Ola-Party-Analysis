package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyi implements zzczl, zzdgn, zzded, zzdab, zzban {
    private final zzdad zza;
    private final zzfgt zzb;
    private final ScheduledExecutorService zzc;
    private final Executor zzd;
    private final zzggm zze;
    private ScheduledFuture zzf;
    private final AtomicBoolean zzg;

    @Nullable
    private final String zzh;

    zzcyi(zzdad r2, zzfgt r3, ScheduledExecutorService r4, Executor r5, @Nullable String r6) {
        this.zze = zzggm.zze();
        this.zzg = new AtomicBoolean();
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zzh = r6;
    }

    static /* bridge */ /* synthetic */ zzdad zzg(zzcyi r0) {
        return r0.zza;
    }

    private final boolean zzm() {
        if (this.zzh.equals("com.google.ads.mediation.admob.AdMobAdapter") == false) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
        zzfgt r0 = this.zzb;
        if (r0.zzf == 3) goto L18;
        int r1 = r0.zzZ;
        if (r1 != 0) goto L8;
    L9:
        zzbeg r2 = zzbep.zzlw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L12;
    L15:
        this.zza.zza();
        return;
    L12:
        if (zzm() == false) goto L15;
        return;
    L8:
        if (r1 == 1) goto L9;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r3) {
        zzbeg r0 = zzbep.zzlw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (zzm() == true) goto L7;
        return;
    L7:
        if (r3.zzj == true) goto L9;
        return;
    L9:
        if (this.zzg.compareAndSet(false, true) == true) goto L11;
        return;
    L11:
        if (this.zzb.zzf == 3) goto L18;
        com.google.android.gms.ads.internal.util.zze.zza("Full screen 1px impression occurred");
        this.zza.zza();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(zzbyh r1, String r2, String r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
    }

    final /* synthetic */ void zzh() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zze.isDone() == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L7:
        this.zze.zzc(Boolean.TRUE);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final void zzi() {
    }

    @Override // com.google.android.gms.internal.ads.zzded
    public final synchronized void zzj() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zze.isDone() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        ScheduledFuture r0 = this.zzf;     // Catch: Throwable -> L13
        if (r0 == null) goto L10;
        r0.cancel(true);     // Catch: Throwable -> L13
    L10:
        this.zze.zzc(Boolean.TRUE);     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzk() {
        if (this.zzb.zzf != 3) goto L6;
        return;
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbx)).booleanValue() == false) goto L15;
        zzfgt r0 = this.zzb;
        if (r0.zzZ == 2) goto L10;
        return;
    L10:
        if (r0.zzr != 0) goto L13;
        this.zza.zza();
        return;
    L13:
        zzgft.zzr(this.zze, new zzcyh(this), this.zzd);
        this.zzf = this.zzc.schedule(new zzcyg(this), this.zzb.zzr, TimeUnit.MILLISECONDS);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final void zzl() {
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final synchronized void zzq(com.google.android.gms.ads.internal.client.zze r2) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zze.isDone() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        ScheduledFuture r3 = this.zzf;     // Catch: Throwable -> L13
        if (r3 == null) goto L10;
        r3.cancel(true);     // Catch: Throwable -> L13
    L10:
        this.zze.zzd(new Exception());     // Catch: Throwable -> L13
        monitor-exit(this);
    }
}
