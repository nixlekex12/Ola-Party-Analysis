package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zar extends zaa {
    final /* synthetic */ TaskCompletionSource zaa;

    zar(zay r1, TaskCompletionSource r2) {
        this.zaa = r2;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zae(Status r2, @Nullable ModuleAvailabilityResponse r3) {
        TaskUtil.trySetResultOrApiException(r2, r3, this.zaa);
    }
}
