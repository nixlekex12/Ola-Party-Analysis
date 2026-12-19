package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbls {
    private boolean zza;
    private boolean zzb;
    private float zzc;
    private final AtomicBoolean zzd;

    public zzbls() {
        this.zzd = new AtomicBoolean(false);
    }

    public final synchronized float zza() {
        monitor-enter(this);
        float r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(boolean r1, float r2) {
        monitor-enter(this);
        this.zzb = r1;     // Catch: Throwable -> L6
        this.zzc = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(boolean r2) {
        monitor-enter(this);
        this.zza = r2;     // Catch: Throwable -> L6
        this.zzd.set(true);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzd() {
        monitor-enter(this);
        boolean r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zze(boolean r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd.get() == false) goto L8;
        boolean r3 = this.zza;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L8:
        monitor-exit(this);
        return r2;
    }
}
