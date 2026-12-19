package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzas extends com.google.android.play.core.splitinstall.internal.zzv {
    final /* synthetic */ int zza;
    final /* synthetic */ TaskCompletionSource zzb;
    final /* synthetic */ zzbc zzc;

    zzas(zzbc r1, TaskCompletionSource r2, int r3, TaskCompletionSource r4) {
        this.zzc = r1;
        this.zza = r3;
        this.zzb = r4;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.splitinstall.internal.zzbo] */
    @Override // com.google.android.play.core.splitinstall.internal.zzv
    protected final void zzc() {
        this.zzc.zza.zze().zzc(zzbc.zzl(this.zzc), this.zza, zzbc.zza(), new zzat(this.zzc, this.zzb));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzbc.zzk().zzc(e, "cancelInstall(%d)", new Object[]{Integer.valueOf(this.zza)});
        this.zzb.trySetException(new RuntimeException(e));
    }
}
