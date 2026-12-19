package com.google.android.gms.internal.ads;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgem extends AbstractExecutorService implements zzgge {
    public zzgem() {
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Runnable r1, Object r2) {
        return zzggt.zze(r1, r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final RunnableFuture newTaskFor(Callable r2) {
        return new zzggt(r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable r1) {
        return (com.google.common.util.concurrent.m) super.submit(r1);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Runnable r1, Object r2) {
        return (com.google.common.util.concurrent.m) super.submit(r1, r2);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* synthetic */ Future submit(Callable r1) {
        return (com.google.common.util.concurrent.m) super.submit(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgge
    public final com.google.common.util.concurrent.m zza(Runnable r1) {
        return (com.google.common.util.concurrent.m) super.submit(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgge
    public final com.google.common.util.concurrent.m zzb(Callable r1) {
        return (com.google.common.util.concurrent.m) super.submit(r1);
    }
}
