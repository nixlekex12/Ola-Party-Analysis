package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public class zzccn implements com.google.common.util.concurrent.m {
    private final zzggm zza;

    public zzccn() {
        this.zza = zzggm.zze();
    }

    private static final boolean zza(boolean r3) {
        if (r3 == true) goto L4;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
    L4:
        return r3;
    }

    @Override // com.google.common.util.concurrent.m
    public final void addListener(Runnable r2, Executor r3) {
        this.zza.addListener(r2, r3);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean r2) {
        return this.zza.cancel(r2);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.zza.get();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r2, TimeUnit r4) throws ExecutionException, InterruptedException, TimeoutException {
        return this.zza.get(r2, r4);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.zza.isDone();
    }

    public final boolean zzc(@Nullable Object r2) {
        boolean r3 = this.zza.zzc(r2);
        zza(r3);
        return r3;
    }

    public final boolean zzd(Throwable r2) {
        boolean r3 = this.zza.zzd(r2);
        zza(r3);
        return r3;
    }
}
