package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzd implements zzq {
    private final Executor zza;
    private final Continuation zzb;
    private final zzw zzc;

    public zzd(@NonNull Executor r1, @NonNull Continuation r2, @NonNull zzw r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ Continuation zza(zzd r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzw zzb(zzd r0) {
        return r0.zzc;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@NonNull Task r2) {
        zzc r0 = new zzc(this, r2);
        this.zza.execute(r0);
    }
}
