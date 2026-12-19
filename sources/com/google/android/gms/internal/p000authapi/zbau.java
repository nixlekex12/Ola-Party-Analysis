package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zbau extends zbai {
    final /* synthetic */ TaskCompletionSource zba;

    zbau(zbaw r1, TaskCompletionSource r2) {
        this.zba = r2;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbaj
    public final void zbb(Status r2, SaveAccountLinkingTokenResult r3) throws RemoteException {
        if (r2.isSuccess() == false) goto L6;
        this.zba.setResult(r3);
        return;
    L6:
        this.zba.setException(ApiExceptionUtil.fromStatus(r2));
    }
}
