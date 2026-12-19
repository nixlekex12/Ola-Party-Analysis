package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeu {
    private final zzer zza;
    private boolean zzb;

    public zzeu() {
        throw null;
    }

    public zzeu(zzer r1) {
        this.zza = r1;
    }

    public final synchronized void zza() throws InterruptedException {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == true) goto L7;
        wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    public final synchronized void zzb() {
        monitor-enter(this);
        boolean r0 = false;
    L18:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == true) goto L9;
        wait();     // Catch: InterruptedException -> L8 Throwable -> L15
    L8:
        r0 = true;
        goto L18
    L9:
        if (r0 == false) goto L13;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L13:
        monitor-exit(this);
    }

    public final synchronized boolean zzc() {
        monitor-enter(this);
        boolean r0 = this.zzb;     // Catch: Throwable -> L6
        this.zzb = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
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

    public final synchronized boolean zze() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        this.zzb = true;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
        monitor-exit(this);
        return true;
    }
}
