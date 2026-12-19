package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzf extends com.google.android.play.core.review.internal.zzj {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzi zzb;

    zzf(zzi r1, TaskCompletionSource r2, TaskCompletionSource r3) {
        this.zzb = r1;
        this.zza = r3;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.review.internal.zzf] */
    @Override // com.google.android.play.core.review.internal.zzj
    protected final void zza() {
        ?? r0 = this.zzb.zza.zze();     // Catch: RemoteException -> L4
        String r1 = zzi.zzc(this.zzb);     // Catch: RemoteException -> L4
        Bundle r2 = zzj.zza();     // Catch: RemoteException -> L4
        zzi r4 = this.zzb;     // Catch: RemoteException -> L4
        r0.zzc(r1, r2, new zzh(r4, this.zza, zzi.zzc(r4)));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzi.zzb().zzc(e, "error requesting in-app review for %s", new Object[]{zzi.zzc(this.zzb)});
        this.zza.trySetException(new RuntimeException(e));
    }
}
