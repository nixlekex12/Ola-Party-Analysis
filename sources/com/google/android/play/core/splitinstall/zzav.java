package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzav extends zzbb {
    zzav(zzbc r1, TaskCompletionSource r2) {
        super(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzd(Bundle r2) throws RemoteException {
        super.zzd(r2);
        this.zza.trySetResult(null);
    }
}
