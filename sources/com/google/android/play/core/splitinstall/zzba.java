package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzba extends zzbb {
    zzba(zzbc r1, TaskCompletionSource r2) {
        super(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzi(int r1, Bundle r2) throws RemoteException {
        super.zzi(r1, r2);
        this.zza.trySetResult(Integer.valueOf(r1));
    }
}
