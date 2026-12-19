package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class TaskCompletionSource<TResult> {
    private final zzw zza;

    public TaskCompletionSource() {
        this.zza = new zzw();
    }

    public TaskCompletionSource(@NonNull CancellationToken r2) {
        this.zza = new zzw();
        r2.onCanceledRequested(new zzs(this));
    }

    static /* bridge */ /* synthetic */ zzw zza(TaskCompletionSource r0) {
        return r0.zza;
    }

    @NonNull
    public Task<TResult> getTask() {
        return this.zza;
    }

    public void setException(@NonNull Exception r2) {
        this.zza.zza(r2);
    }

    public void setResult(@Nullable TResult r2) {
        this.zza.zzb(r2);
    }

    public boolean trySetException(@NonNull Exception r2) {
        return this.zza.zzd(r2);
    }

    public boolean trySetResult(@Nullable TResult r2) {
        return this.zza.zze(r2);
    }
}
