package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzv implements Runnable {

    @Nullable
    private final TaskCompletionSource zza;

    zzv() {
    }

    public zzv(@Nullable TaskCompletionSource r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzc();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        zzb(e);
    }

    @Nullable
    final TaskCompletionSource zza() {
        return this.zza;
    }

    public final void zzb(Exception r2) {
        TaskCompletionSource r0 = this.zza;
        if (r0 == null) goto L6;
        r0.trySetException(r2);
        return;
    }

    protected abstract void zzc();
}
