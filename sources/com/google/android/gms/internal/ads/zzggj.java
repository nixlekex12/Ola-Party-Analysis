package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzggj extends zzggg implements ScheduledExecutorService {
    final ScheduledExecutorService zza;

    zzggj(ScheduledExecutorService r1) {
        super(r1);
        r1.getClass();
        this.zza = r1;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable r3, long r4, TimeUnit r6) {
        ScheduledExecutorService r0 = this.zza;
        zzggt r5 = zzggt.zze(r3, null);
        return new zzggh(r5, r0.schedule(r5, r4, r6));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable r2, long r3, TimeUnit r5) {
        zzggt r0 = new zzggt(r2);
        return new zzggh(r0, this.zza.schedule(r0, r3, r5));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable r9, long r10, long r12, TimeUnit r14) {
        zzggi r7 = new zzggi(r9);
        return new zzggh(r7, this.zza.scheduleAtFixedRate(r7, r10, r12, r14));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable r9, long r10, long r12, TimeUnit r14) {
        zzggi r7 = new zzggi(r9);
        return new zzggh(r7, this.zza.scheduleWithFixedDelay(r7, r10, r12, r14));
    }
}
