package com.google.android.gms.internal.ads;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
final class zzggd {
    private final String zza;
    private volatile Logger zzb;

    zzggd(Class r1) {
        this.zza = r1.getName();
    }

    final Logger zza() {
        Logger r0 = this.zzb;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        Logger r1 = this.zzb;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L13
        return r1;
    L10:
        Logger r2 = Logger.getLogger(this.zza);     // Catch: Throwable -> L13
        this.zzb = r2;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r2;
    L13:
        th = move-exception;
        throw th;
    }
}
