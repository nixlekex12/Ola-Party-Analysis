package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfjy {
    private final zzfjc zza;
    private final zzfjw zzb;
    private final zzfiy zzc;
    private final ArrayDeque zzd;
    private zzfke zze;
    private int zzf;

    public zzfjy(zzfjc r2, zzfiy r3, zzfjw r4) {
        this.zzf = 1;
        this.zza = r2;
        this.zzc = r3;
        this.zzb = r4;
        this.zzd = new ArrayDeque();
        r3.zzb(new zzfjt(this));
    }

    static /* bridge */ /* synthetic */ ArrayDeque zzb(zzfjy r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzc(zzfjy r0, zzfke r1) {
        r0.zze = null;
    }

    static /* bridge */ /* synthetic */ void zzd(zzfjy r0) {
        r0.zzh();
    }

    static /* bridge */ /* synthetic */ int zzg(zzfjy r0) {
        return r0.zzf;
    }

    private final synchronized void zzh() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzgy;     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzh().zzh() == true) goto L12;
        this.zzd.clear();     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L12:
        if (zzi() == true) goto L14;
    L24:
        monitor-exit(this);
        return;
    L14:
        if (this.zzd.isEmpty() == true) goto L24;
        zzfjx r1 = (zzfjx) this.zzd.pollFirst();     // Catch: Throwable -> L26
        if (r1 == null) goto L21;
        if (r1.zza() == null) goto L14;
        if (this.zza.zze(r1.zza()) == false) goto L14;
    L21:
        zzfke r3 = new zzfke(this.zza, this.zzb, r1);     // Catch: Throwable -> L26
        this.zze = r3;     // Catch: Throwable -> L26
        r3.zzd(new zzfju(this, r1));     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L26:
        th = move-exception;
        throw th;
    }

    private final synchronized boolean zzi() {
        monitor-enter(this);
        if (this.zze != null) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized com.google.common.util.concurrent.m zza(zzfjx r2) {
        monitor-enter(this);
        this.zzf = 2;     // Catch: Throwable -> L12
        if (zzi() == true) goto L7;
        com.google.common.util.concurrent.m r3 = this.zze.zza(r2);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r3;
    L7:
        monitor-exit(this);
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze(zzfjx r2) {
        monitor-enter(this);
        this.zzd.add(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zzf() {
        monitor-enter(this);
        this.zzf = 1;     // Catch: Throwable -> L7
        zzh();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
