package com.google.android.gms.internal.appset;

import androidx.annotation.Nullable;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends zze {
    final /* synthetic */ TaskCompletionSource zza;

    zzo(zzp r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    public final void zzb(Status r3, @Nullable com.google.android.gms.appset.zzc r4) {
        if (r4 == null) goto L4;
        AppSetIdInfo r0 = new AppSetIdInfo(r4.zzb(), r4.zza());
    L5:
        TaskUtil.setResultOrApiException(r3, r0, this.zza);
        return;
    L4:
        r0 = null;
        goto L5
    }
}
