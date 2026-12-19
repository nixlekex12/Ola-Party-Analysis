package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzj implements zzq {
    private final Executor zza;
    private final Object zzb;

    @Nullable
    private OnCompleteListener zzc;

    public zzj(@NonNull Executor r2, @NonNull OnCompleteListener r3) {
        this.zzb = new Object();
        this.zza = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ OnCompleteListener zza(zzj r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Object zzb(zzj r0) {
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
        Object r0 = this.zzb;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        this.zza.execute(new zzi(this, r3));
    }
}
