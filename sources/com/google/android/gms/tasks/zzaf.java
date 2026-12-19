package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaf<T> implements zzae<T> {
    private final Object zza;
    private final int zzb;
    private final zzw zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private Exception zzg;
    private boolean zzh;

    public zzaf(int r2, zzw r3) {
        this.zza = new Object();
        this.zzb = r2;
        this.zzc = r3;
    }

    private final void zza() {
        if (((this.zzd + this.zze) + this.zzf) == this.zzb) goto L5;
        return;
    L5:
        if (this.zzg == null) goto L9;
        this.zzc.zza(new ExecutionException(this.zze + " out of " + this.zzb + " underlying tasks failed", this.zzg));
        return;
    L9:
        if (this.zzh == false) goto L12;
        this.zzc.zzc();
        return;
    L12:
        this.zzc.zzb(null);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzf++;     // Catch: Throwable -> L7
        this.zzh = true;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zze++;     // Catch: Throwable -> L7
        this.zzg = r3;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(T r2) {
        Object r3 = this.zza;
        monitor-enter(r3);
        this.zzd++;     // Catch: Throwable -> L7
        zza();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
