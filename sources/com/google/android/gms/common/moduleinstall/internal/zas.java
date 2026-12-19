package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zas extends zaa {
    final /* synthetic */ TaskCompletionSource zaa;

    zas(zay r1, TaskCompletionSource r2) {
        this.zaa = r2;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zab(Status r3) {
        TaskUtil.trySetResultOrApiException(r3, null, this.zaa);
    }
}
