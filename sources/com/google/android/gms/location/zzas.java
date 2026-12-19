package com.google.android.gms.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzas extends IStatusCallback.Stub {
    final /* synthetic */ TaskCompletionSource zza;

    zzas(FusedLocationProviderClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r2) {
        TaskUtil.setResultOrApiException(r2, this.zza);
    }
}
