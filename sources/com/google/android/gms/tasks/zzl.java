package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzl implements zzq {
    private final Executor zza;
    private final Object zzb;

    @Nullable
    private OnFailureListener zzc;

    public zzl(@NonNull Executor r2, @NonNull OnFailureListener r3) {
        this.zzb = new Object();
        this.zza = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ OnFailureListener zza(zzl r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Object zzb(zzl r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        this.zzc = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@NonNull Task r3) {
        if (r3.isSuccessful() == false) goto L5;
        return;
    L5:
        if (r3.isCanceled() == true) goto L20;
        Object r0 = this.zzb;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L9:
        if (this.zzc != null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        this.zza.execute(new zzk(this, r3));
        return;
    }
}
