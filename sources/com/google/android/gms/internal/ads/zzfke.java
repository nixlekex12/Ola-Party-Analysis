package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfke {
    private final zzfjx zza;
    private final com.google.common.util.concurrent.m zzb;
    private boolean zzc;
    private boolean zzd;

    public zzfke(final zzfjc r3, final zzfjw r4, final zzfjx r5) {
        this.zza = r5;
        this.zzb = zzgft.zzf(zzgft.zzn(r4.zza(r5), new zzfkc(this, r4, r3, r5), r5.zzb()), Exception.class, new zzfkd(this, r4), r5.zzb());
    }

    public final synchronized com.google.common.util.concurrent.m zza(zzfjx r2) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == true) goto L18;
        if (this.zzc == true) goto L18;
        if (this.zza.zza() == null) goto L18;
        if (r2.zza() == null) goto L18;
        if (this.zza.zza().equals(r2.zza()) == false) goto L18;
        this.zzc = true;     // Catch: Throwable -> L20
        com.google.common.util.concurrent.m r3 = this.zzb;     // Catch: Throwable -> L20
        monitor-exit(this);
        return r3;
    L18:
        monitor-exit(this);
        return null;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(zzfjw r2, zzfjc r3, zzfjx r4, zzfjl r5) throws Exception {
        monitor-enter(this);
        this.zzd = true;     // Catch: Throwable -> L12
        r2.zzb(r5);     // Catch: Throwable -> L12
        if (this.zzc == true) goto L9;
        r3.zzd(r4.zza(), r5);     // Catch: Throwable -> L12
        com.google.common.util.concurrent.m r6 = zzgft.zzh(null);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r6;
    L9:
        com.google.common.util.concurrent.m r7 = zzgft.zzh(new zzfjv(r5, r4));     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r7;
    L12:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(zzfjw r1, Exception r2) throws Exception {
        monitor-enter(this);
        this.zzd = true;     // Catch: Throwable -> L6
        throw r2;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(zzgfp r4) {
        monitor-enter(this);
        zzgfa r0 = new zzfkb();     // Catch: Throwable -> L6
        Executor r1 = this.zza.zzb();     // Catch: Throwable -> L6
        zzgft.zzr(zzgft.zzn(this.zzb, r0, r1), r4, this.zza.zzb());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
