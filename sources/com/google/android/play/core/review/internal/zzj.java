package com.google.android.play.core.review.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzj implements Runnable {

    @Nullable
    private final TaskCompletionSource zza;

    zzj() {
    }

    public zzj(@Nullable TaskCompletionSource r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zza();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        zzc(e);
    }

    protected abstract void zza();

    @Nullable
    final TaskCompletionSource zzb() {
        return this.zza;
    }

    public final void zzc(Exception r2) {
        TaskCompletionSource r0 = this.zza;
        if (r0 == null) goto L6;
        r0.trySetException(r2);
        return;
    }
}
