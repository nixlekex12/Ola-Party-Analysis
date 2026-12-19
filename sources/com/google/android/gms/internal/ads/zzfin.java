package com.google.android.gms.internal.ads;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfin {
    private final Deque zza;
    private final Callable zzb;
    private final zzgge zzc;

    public zzfin(Callable r2, zzgge r3) {
        this.zza = new LinkedBlockingDeque();
        this.zzb = r2;
        this.zzc = r3;
    }

    public final synchronized com.google.common.util.concurrent.m zza() {
        monitor-enter(this);
        zzc(1);     // Catch: Throwable -> L7
        com.google.common.util.concurrent.m r0 = (com.google.common.util.concurrent.m) this.zza.poll();     // Catch: Throwable -> L7
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(com.google.common.util.concurrent.m r2) {
        monitor-enter(this);
        this.zza.addFirst(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(int r5) {
        monitor-enter(this);
        int r6 = r5 - this.zza.size();     // Catch: Throwable -> L9
        int r0 = 0;
    L4:
        if (r0 >= r6) goto L7;
        this.zza.add(this.zzc.zzb(this.zzb));     // Catch: Throwable -> L9
        r0 = r0 + 1;
        goto L4
    L7:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
