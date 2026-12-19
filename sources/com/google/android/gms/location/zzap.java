package com.google.android.gms.location;

import android.location.Location;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzap extends com.google.android.gms.internal.location.zzan {
    final /* synthetic */ TaskCompletionSource zza;

    zzap(FusedLocationProviderClient r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void zzb(Status r2, @Nullable Location r3) {
        TaskUtil.trySetResultOrApiException(r2, r3, this.zza);
    }
}
