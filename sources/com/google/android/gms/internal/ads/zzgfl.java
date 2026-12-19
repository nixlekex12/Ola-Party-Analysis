package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfl extends zzgfk {
    private final com.google.common.util.concurrent.m zza;

    zzgfl(com.google.common.util.concurrent.m r1) {
        r1.getClass();
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, com.google.common.util.concurrent.m
    public final void addListener(Runnable r2, Executor r3) {
        this.zza.addListener(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
        return this.zza.cancel(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        return this.zza.get();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, java.util.concurrent.Future
    public final Object get(long r2, TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
        return this.zza.get(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh, java.util.concurrent.Future
    public final boolean isDone() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    public final String toString() {
        return this.zza.toString();
    }
}
