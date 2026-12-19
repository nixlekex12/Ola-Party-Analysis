package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzap extends com.google.android.play.core.splitinstall.internal.zzv {
    final /* synthetic */ List zza;
    final /* synthetic */ TaskCompletionSource zzb;
    final /* synthetic */ zzbc zzc;

    zzap(zzbc r1, TaskCompletionSource r2, List r3, TaskCompletionSource r4) {
        this.zzc = r1;
        this.zza = r3;
        this.zzb = r4;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.splitinstall.internal.zzbo] */
    @Override // com.google.android.play.core.splitinstall.internal.zzv
    protected final void zzc() {
        this.zzc.zza.zze().zzf(zzbc.zzl(this.zzc), zzbc.zzm(this.zza), zzbc.zza(), new zzaw(this.zzc, this.zzb));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzbc.zzk().zzc(e, "deferredLanguageUninstall(%s)", new Object[]{this.zza});
        this.zzb.trySetException(new RuntimeException(e));
    }
}
