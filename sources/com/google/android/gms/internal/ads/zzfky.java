package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfky implements com.google.common.util.concurrent.m {
    private final Object zza;
    private final String zzb;
    private final com.google.common.util.concurrent.m zzc;

    @VisibleForTesting
    public zzfky(Object r1, String r2, com.google.common.util.concurrent.m r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.common.util.concurrent.m
    public final void addListener(Runnable r2, Executor r3) {
        this.zzc.addListener(r2, r3);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
        return this.zzc.cancel(r2);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        return this.zzc.get();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r2, TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
        return this.zzc.get(r2, r4);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zzc.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.zzc.isDone();
    }

    public final String toString() {
        return this.zzb + "@" + System.identityHashCode(this);
    }

    public final Object zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
