package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzf<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, zzq {
    private final Executor zza;
    private final Continuation zzb;
    private final zzw zzc;

    public zzf(@NonNull Executor r1, @NonNull Continuation r2, @NonNull zzw r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ Continuation zza(zzf r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzw zzb(zzf r0) {
        return r0.zzc;
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.zzc.zzc();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception r2) {
        this.zzc.zza(r2);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(TContinuationResult r2) {
        this.zzc.zzb(r2);
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void zzd(@NonNull Task r2) {
        zze r0 = new zze(this, r2);
        this.zza.execute(r0);
    }
}
