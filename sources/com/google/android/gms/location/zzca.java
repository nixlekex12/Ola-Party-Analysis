package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzca implements BaseImplementation.ResultHolder {
    private final TaskCompletionSource zza;

    public zzca(TaskCompletionSource r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final void setFailedResult(Status r3) {
        this.zza.setException(new ApiException(r3));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* bridge */ /* synthetic */ void setResult(Object r3) {
        LocationSettingsResult r4 = (LocationSettingsResult) r3;
        Status r0 = r4.getStatus();
        if (r0.isSuccess() == false) goto L7;
        this.zza.setResult(new LocationSettingsResponse(r4));
        return;
    L7:
        if (r0.hasResolution() == false) goto L10;
        this.zza.setException(new ResolvableApiException(r0));
        return;
    L10:
        this.zza.setException(new ApiException(r0));
    }
}
