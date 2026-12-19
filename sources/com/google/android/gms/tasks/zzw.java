package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzw<TResult> extends Task<TResult> {
    private final Object zza;
    private final zzr zzb;
    private boolean zzc;
    private volatile boolean zzd;

    @Nullable
    private Object zze;
    private Exception zzf;

    zzw() {
        this.zza = new Object();
        this.zzb = new zzr();
    }

    private final void zzf() {
        Preconditions.checkState(this.zzc, "Task is not yet complete");
    }

    private final void zzg() {
        if (this.zzd == true) goto L6;
        return;
    L6:
        throw new CancellationException("Task is already canceled.");
    }

    private final void zzh() {
        if (this.zzc == true) goto L6;
        return;
    L6:
        throw DuplicateTaskCompletionException.of(this);
    }

    private final void zzi() {
        Object r0 = this.zza;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.zzb.zzb(this);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull Activity r3, @NonNull OnCanceledListener r4) {
        zzh r0 = new zzh(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r0);
        zzv.zza(r3).zzb(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull OnCanceledListener r2) {
        addOnCanceledListener(TaskExecutors.MAIN_THREAD, r2);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCanceledListener(@NonNull Executor r2, @NonNull OnCanceledListener r3) {
        zzh r0 = new zzh(r2, r3);
        this.zzb.zza(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull Activity r3, @NonNull OnCompleteListener<TResult> r4) {
        zzj r0 = new zzj(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r0);
        zzv.zza(r3).zzb(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> r3) {
        zzj r1 = new zzj(TaskExecutors.MAIN_THREAD, r3);
        this.zzb.zza(r1);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnCompleteListener(@NonNull Executor r2, @NonNull OnCompleteListener<TResult> r3) {
        zzj r0 = new zzj(r2, r3);
        this.zzb.zza(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull Activity r3, @NonNull OnFailureListener r4) {
        zzl r0 = new zzl(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r0);
        zzv.zza(r3).zzb(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull OnFailureListener r2) {
        addOnFailureListener(TaskExecutors.MAIN_THREAD, r2);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnFailureListener(@NonNull Executor r2, @NonNull OnFailureListener r3) {
        zzl r0 = new zzl(r2, r3);
        this.zzb.zza(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull Activity r3, @NonNull OnSuccessListener<? super TResult> r4) {
        zzn r0 = new zzn(TaskExecutors.MAIN_THREAD, r4);
        this.zzb.zza(r0);
        zzv.zza(r3).zzb(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull OnSuccessListener<? super TResult> r2) {
        addOnSuccessListener(TaskExecutors.MAIN_THREAD, r2);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final Task<TResult> addOnSuccessListener(@NonNull Executor r2, @NonNull OnSuccessListener<? super TResult> r3) {
        zzn r0 = new zzn(r2, r3);
        this.zzb.zza(r0);
        zzi();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Continuation<TResult, TContinuationResult> r2) {
        return continueWith(TaskExecutors.MAIN_THREAD, r2);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Executor r3, @NonNull Continuation<TResult, TContinuationResult> r4) {
        zzw r0 = new zzw();
        zzd r1 = new zzd(r3, r4, r0);
        this.zzb.zza(r1);
        zzi();
        return r0;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Continuation<TResult, Task<TContinuationResult>> r2) {
        return continueWithTask(TaskExecutors.MAIN_THREAD, r2);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Executor r3, @NonNull Continuation<TResult, Task<TContinuationResult>> r4) {
        zzw r0 = new zzw();
        zzf r1 = new zzf(r3, r4, r0);
        this.zzb.zza(r1);
        zzi();
        return r0;
    }

    @Override // com.google.android.gms.tasks.Task
    @Nullable
    public final Exception getException() {
        Object r0 = this.zza;
        monitor-enter(r0);
        Exception r1 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final TResult getResult() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzf();     // Catch: Throwable -> L11
        zzg();     // Catch: Throwable -> L11
        Exception r1 = this.zzf;     // Catch: Throwable -> L11
        if (r1 != null) goto L10;
        TResult r2 = (TResult) this.zze;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L10:
        throw new RuntimeExecutionException(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final <X extends Throwable> TResult getResult(@NonNull Class<X> r3) throws Throwable {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzf();     // Catch: Throwable -> L15
        zzg();     // Catch: Throwable -> L15
        if (r3.isInstance(this.zzf) == true) goto L14;
        Exception r4 = this.zzf;     // Catch: Throwable -> L15
        if (r4 != null) goto L12;
        TResult r5 = (TResult) this.zze;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r5;
    L12:
        throw new RuntimeExecutionException(r4);     // Catch: Throwable -> L15
    L14:
        throw r3.cast(this.zzf);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
        return this.zzd;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
        Object r0 = this.zza;
        monitor-enter(r0);
        boolean r1 = this.zzc;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
        Object r0 = this.zza;
        monitor-enter(r0);
        boolean r2 = false;
        if (this.zzc == true) goto L7;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r2;
    L7:
        if (this.zzd == true) goto L11;
        if (this.zzf != null) goto L11;
        r2 = true;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull SuccessContinuation<TResult, TContinuationResult> r4) {
        Executor r0 = TaskExecutors.MAIN_THREAD;
        zzw r1 = new zzw();
        zzp r2 = new zzp(r0, r4, r1);
        this.zzb.zza(r2);
        zzi();
        return r1;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor r3, SuccessContinuation<TResult, TContinuationResult> r4) {
        zzw r0 = new zzw();
        zzp r1 = new zzp(r3, r4, r0);
        this.zzb.zza(r1);
        zzi();
        return r0;
    }

    public final void zza(@NonNull Exception r3) {
        Preconditions.checkNotNull(r3, "Exception must not be null");
        Object r0 = this.zza;
        monitor-enter(r0);
        zzh();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zzf = r3;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void zzb(@Nullable Object r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzh();     // Catch: Throwable -> L8
        this.zzc = true;     // Catch: Throwable -> L8
        this.zze = r3;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.zzb.zzb(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final boolean zzc() {
        Object r0 = this.zza;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L9:
        this.zzc = true;     // Catch: Throwable -> L13
        this.zzd = true;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.zzb.zzb(this);
        return true;
    }

    public final boolean zzd(@NonNull Exception r3) {
        Preconditions.checkNotNull(r3, "Exception must not be null");
        Object r0 = this.zza;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L9:
        this.zzc = true;     // Catch: Throwable -> L13
        this.zzf = r3;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.zzb.zzb(this);
        return true;
    }

    public final boolean zze(@Nullable Object r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L9:
        this.zzc = true;     // Catch: Throwable -> L13
        this.zze = r3;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.zzb.zzb(this);
        return true;
    }
}
