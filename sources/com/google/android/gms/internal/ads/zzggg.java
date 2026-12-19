package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class zzggg extends zzgem {
    private final ExecutorService zza;

    zzggg(ExecutorService r1) {
        r1.getClass();
        this.zza = r1;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r2, TimeUnit r4) throws InterruptedException {
        return this.zza.awaitTermination(r2, r4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r2) {
        this.zza.execute(r2);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.zza.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.zza.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.zza.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.zza.shutdownNow();
    }

    public final String toString() {
        ExecutorService r0 = this.zza;
        return super.toString() + "[" + String.valueOf(r0) + "]";
    }
}
