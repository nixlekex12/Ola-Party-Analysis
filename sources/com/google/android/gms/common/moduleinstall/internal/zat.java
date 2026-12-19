package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zat extends zaa {
    final /* synthetic */ TaskCompletionSource zaa;

    zat(zay r1, TaskCompletionSource r2) {
        this.zaa = r2;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zad(Status r2, @Nullable ModuleInstallResponse r3) {
        TaskUtil.trySetResultOrApiException(r2, r3, this.zaa);
    }
}
