package com.google.android.gms.auth.api.accounttransfer;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzan;

/* JADX INFO: loaded from: classes2.dex */
final class zzm extends zzan {
    final /* synthetic */ zzn zza;

    zzm(zzn r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzan, com.google.android.gms.internal.auth.zzat
    public final void zzd(Status r3) {
        this.zza.zzb.setException(new AccountTransferException(r3));
    }

    @Override // com.google.android.gms.internal.auth.zzan, com.google.android.gms.internal.auth.zzat
    public final void zze() {
        this.zza.zzb.setResult(null);
    }
}
