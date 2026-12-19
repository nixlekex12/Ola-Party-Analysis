package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa extends zzi {
    final /* synthetic */ TaskCompletionSource zza;

    zzaa(zzab r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.p001authapiphone.zzj
    public final void zzb(Status r2) {
        TaskUtil.setResultOrApiException(r2, this.zza);
    }
}
