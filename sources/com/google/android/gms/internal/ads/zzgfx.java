package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfx implements com.google.common.util.concurrent.m {
    static final com.google.common.util.concurrent.m zza = null;
    private static final zzggd zzb = null;
    private final Object zzc;

    static {
        zza = new zzgfx(null);
        zzb = new zzggd(zzgfx.class);
    }

    zzgfx(Object r1) {
        this.zzc = r1;
    }

    @Override // com.google.common.util.concurrent.m
    public final void addListener(Runnable r8, Executor r9) {
        zzfyg.zzc(r8, "Runnable was null.");
        zzfyg.zzc(r9, "Executor was null.");
        r9.execute(r8);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        zzb.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + String.valueOf(r8) + " with executor " + String.valueOf(r9), e);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r1) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.zzc;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r1, TimeUnit r3) throws ExecutionException {
        r3.getClass();
        return this.zzc;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        Object r0 = this.zzc;
        return super.toString() + "[status=SUCCESS, result=[" + String.valueOf(r0) + "]]";
    }
}
