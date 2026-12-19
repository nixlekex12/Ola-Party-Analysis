package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zbav extends zbak {
    final /* synthetic */ TaskCompletionSource zba;

    zbav(zbaw r1, TaskCompletionSource r2) {
        this.zba = r2;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbal
    public final void zbb(Status r2, SavePasswordResult r3) throws RemoteException {
        TaskUtil.setResultOrApiException(r2, r3, this.zba);
    }
}
