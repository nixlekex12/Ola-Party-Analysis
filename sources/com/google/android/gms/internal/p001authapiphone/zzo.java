package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends IStatusCallback.Stub {
    final /* synthetic */ TaskCompletionSource zza;

    zzo(zzr r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r3) {
        if (r3.getStatusCode() != 6) goto L6;
        this.zza.trySetException(ApiExceptionUtil.fromStatus(r3));
        return;
    L6:
        TaskUtil.setResultOrApiException(r3, this.zza);
    }
}
