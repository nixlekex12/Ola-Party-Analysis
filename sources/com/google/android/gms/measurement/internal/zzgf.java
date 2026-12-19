package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgf extends zzhc {
    private static final AtomicLong zza = null;

    @Nullable
    private zzge zzb;

    @Nullable
    private zzge zzc;
    private final PriorityBlockingQueue zzd;
    private final BlockingQueue zze;
    private final Thread.UncaughtExceptionHandler zzf;
    private final Thread.UncaughtExceptionHandler zzg;
    private final Object zzh;
    private final Semaphore zzi;
    private volatile boolean zzj;

    static {
        zza = new AtomicLong(Long.MIN_VALUE);
    }

    zzgf(zzgi r2) {
        super(r2);
        this.zzh = new Object();
        this.zzi = new Semaphore(2);
        this.zzd = new PriorityBlockingQueue();
        this.zze = new LinkedBlockingQueue();
        this.zzf = new zzgc(this, "Thread death: Uncaught exception on worker thread");
        this.zzg = new zzgc(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ zzge zza(zzgf r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzge zzb(zzgf r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Object zzc(zzgf r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ Semaphore zzj(zzgf r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ AtomicLong zzk() {
        return zza;
    }

    static /* bridge */ /* synthetic */ void zzl(zzgf r0, zzge r1) {
        r0.zzc = null;
    }

    static /* bridge */ /* synthetic */ void zzm(zzgf r0, zzge r1) {
        r0.zzb = null;
    }

    static /* bridge */ /* synthetic */ boolean zzr(zzgf r0) {
        boolean r1 = r0.zzj;
        return false;
    }

    private final void zzt(zzgd r4) {
        Object r0 = this.zzh;
        monitor-enter(r0);
        this.zzd.add(r4);     // Catch: Throwable -> L10
        zzge r5 = this.zzb;     // Catch: Throwable -> L10
        if (r5 != null) goto L7;
        zzge r6 = new zzge(this, "Measurement Worker", this.zzd);     // Catch: Throwable -> L10
        this.zzb = r6;     // Catch: Throwable -> L10
        r6.setUncaughtExceptionHandler(this.zzf);     // Catch: Throwable -> L10
        f.h(this.zzb, "\u200bcom.google.android.gms.measurement.internal.zzgf").start();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        r5.zza();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.measurement.internal.zzhb
    public final void zzay() {
        if (Thread.currentThread() != this.zzc) goto L6;
        return;
    L6:
        throw new IllegalStateException("Call expected from network thread");
    }

    @Nullable
    final Object zzd(AtomicReference r2, long r3, String r5, Runnable r6) {
        monitor-enter(r2);
        this.zzs.zzaA().zzp(r6);     // Catch: Throwable -> L14
        r2.wait(r3);     // Catch: InterruptedException -> L10 Throwable -> L14
        monitor-exit(r2);     // Catch: Throwable -> L14
        Object r4 = r2.get();
        if (r4 != null) goto L9;
        this.zzs.zzaz().zzk().zza("Timed out waiting for ".concat(r5));
    L9:
        return r4;
    L10:
        this.zzs.zzaz().zzk().zza("Interrupted waiting for " + r5);     // Catch: Throwable -> L14
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    protected final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzhb
    public final void zzg() {
        if (Thread.currentThread() != this.zzb) goto L6;
        return;
    L6:
        throw new IllegalStateException("Call expected from worker thread");
    }

    public final Future zzh(Callable r4) throws IllegalStateException {
        zzu();
        Preconditions.checkNotNull(r4);
        zzgd r0 = new zzgd(this, r4, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.zzb) goto L5;
        zzt(r0);
    L9:
        return r0;
    L5:
        if (this.zzd.isEmpty() == true) goto L7;
        this.zzs.zzaz().zzk().zza("Callable skipped the worker queue.");
    L7:
        r0.run();
        goto L9
    }

    public final Future zzi(Callable r4) throws IllegalStateException {
        zzu();
        Preconditions.checkNotNull(r4);
        zzgd r0 = new zzgd(this, r4, true, "Task exception on worker thread");
        if (Thread.currentThread() != this.zzb) goto L5;
        r0.run();
    L6:
        return r0;
    L5:
        zzt(r0);
        goto L6
    }

    public final void zzo(Runnable r4) throws IllegalStateException {
        zzu();
        Preconditions.checkNotNull(r4);
        zzgd r0 = new zzgd(this, r4, false, "Task exception on network thread");
        Object r5 = this.zzh;
        monitor-enter(r5);
        this.zze.add(r0);     // Catch: Throwable -> L10
        zzge r1 = this.zzc;     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        zzge r2 = new zzge(this, "Measurement Network", this.zze);     // Catch: Throwable -> L10
        this.zzc = r2;     // Catch: Throwable -> L10
        r2.setUncaughtExceptionHandler(this.zzg);     // Catch: Throwable -> L10
        f.h(this.zzc, "\u200bcom.google.android.gms.measurement.internal.zzgf").start();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L7:
        r1.zza();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzp(Runnable r4) throws IllegalStateException {
        zzu();
        Preconditions.checkNotNull(r4);
        zzt(new zzgd(this, r4, false, "Task exception on worker thread"));
    }

    public final void zzq(Runnable r4) throws IllegalStateException {
        zzu();
        Preconditions.checkNotNull(r4);
        zzt(new zzgd(this, r4, true, "Task exception on worker thread"));
    }

    public final boolean zzs() {
        if (Thread.currentThread() != this.zzb) goto L6;
        return true;
    L6:
        return false;
    }
}
