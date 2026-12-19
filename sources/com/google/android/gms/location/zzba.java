package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzba implements BaseImplementation.ResultHolder {
    private final TaskCompletionSource zza;

    public zzba(TaskCompletionSource r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final void setFailedResult(Status r3) {
        this.zza.setException(new ApiException(r3));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* synthetic */ void setResult(Object r3) {
        TaskUtil.setResultOrApiException((Status) r3, null, this.zza);
    }
}
