package com.google.android.gms.auth.api.accounttransfer;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzan;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
class zzj extends zzan {
    final zzl zzb;

    public zzj(zzl r1) {
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzan, com.google.android.gms.internal.auth.zzat
    public final void zzd(Status r3) {
        TaskCompletionSource r0 = this.zzb.zzb;
        int r1 = AccountTransferClient.zza;
        r0.setException(new AccountTransferException(r3));
    }
}
