package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zbbd extends IStatusCallback.Stub {
    final /* synthetic */ TaskCompletionSource zba;

    zbbd(zbbg r1, TaskCompletionSource r2) {
        this.zba = r2;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r2) throws RemoteException {
        TaskUtil.setResultOrApiException(r2, this.zba);
    }
}
