package com.google.android.gms.location;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzj implements BaseImplementation.ResultHolder {
    private final TaskCompletionSource zza;

    public zzj(TaskCompletionSource r1) {
        Preconditions.checkNotNull(r1);
        this.zza = r1;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final void setFailedResult(@Nullable Status r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.zza.setException(new ApiException(r3));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* synthetic */ void setResult(Object r3) {
        TaskUtil.setResultOrApiException((Status) r3, null, this.zza);
    }
}
