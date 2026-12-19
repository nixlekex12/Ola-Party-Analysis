package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
final class zzal extends com.google.android.play.core.splitinstall.internal.zzv {
    final /* synthetic */ Collection zza;
    final /* synthetic */ Collection zzb;
    final /* synthetic */ com.google.android.play.core.splitinstall.internal.zzn zzc;
    final /* synthetic */ TaskCompletionSource zzd;
    final /* synthetic */ zzbc zze;

    zzal(zzbc r1, TaskCompletionSource r2, Collection r3, Collection r4, com.google.android.play.core.splitinstall.internal.zzn r5, TaskCompletionSource r6) {
        this.zze = r1;
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        super(r2);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [android.os.IInterface, com.google.android.play.core.splitinstall.internal.zzbo] */
    @Override // com.google.android.play.core.splitinstall.internal.zzv
    protected final void zzc() {
        ArrayList r0 = zzbc.zzn(this.zza);
        r0.addAll(zzbc.zzm(this.zzb));
        this.zzc.zzb(2);     // Catch: RemoteException -> L5
        this.zze.zza.zze().zzj(zzbc.zzl(this.zze), r0, zzbc.zzb(this.zzc), new zzba(this.zze, this.zzd));     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        zzbc.zzk().zzc(e, "startInstall(%s,%s)", new Object[]{this.zza, this.zzb});
        this.zzd.trySetException(new RuntimeException(e));
    }
}
