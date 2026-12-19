package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzay extends zzbb {
    zzay(zzbc r1, TaskCompletionSource r2) {
        super(r1, r2);
    }

    @Override // com.google.android.play.core.splitinstall.zzbb, com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzg(int r1, Bundle r2) throws RemoteException {
        super.zzg(r1, r2);
        this.zza.trySetResult(SplitInstallSessionState.zzd(r2));
    }
}
