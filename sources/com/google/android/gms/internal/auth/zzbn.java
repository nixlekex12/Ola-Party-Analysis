package com.google.android.gms.internal.auth;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzbn extends zzbd {
    final /* synthetic */ TaskCompletionSource zza;

    zzbn(zzbo r1, TaskCompletionSource r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String r3) throws RemoteException {
        if (r3 == null) goto L4;
        Status r0 = Status.RESULT_SUCCESS;
    L5:
        TaskUtil.setResultOrApiException(r0, r3, this.zza);
        return;
    L4:
        r0 = new Status(3006);
        goto L5
    }
}
