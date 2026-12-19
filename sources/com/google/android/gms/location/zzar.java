package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzar extends com.google.android.gms.internal.location.zzah {
    final /* synthetic */ TaskCompletionSource zza;

    zzar(FusedLocationProviderClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzb(com.google.android.gms.internal.location.zzaa r5) {
        Status r6 = r5.getStatus();
        if (r6 != null) goto L7;
        this.zza.trySetException(new ApiException(new Status(8, "Got null status from location service")));
        return;
    L7:
        if (r6.getStatusCode() != 0) goto L10;
        this.zza.setResult(Boolean.TRUE);
        return;
    L10:
        this.zza.trySetException(ApiExceptionUtil.fromStatus(r6));
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() {
    }
}
