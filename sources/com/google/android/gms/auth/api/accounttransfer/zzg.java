package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzaq;
import com.google.android.gms.internal.auth.zzau;

/* JADX INFO: loaded from: classes2.dex */
final class zzg extends zzl {
    final /* synthetic */ zzaq zza;

    zzg(AccountTransferClient r1, int r2, zzaq r3) {
        this.zza = r3;
        super(1608, null);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zzd(new zzf(this, this), this.zza);
    }
}
