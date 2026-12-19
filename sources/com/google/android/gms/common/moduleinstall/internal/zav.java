package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zav extends IStatusCallback.Stub {
    final /* synthetic */ TaskCompletionSource zaa;

    zav(zay r1, TaskCompletionSource r2) {
        this.zaa = r2;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r3) {
        TaskUtil.trySetResultOrApiException(r3, Boolean.TRUE, this.zaa);
    }
}
