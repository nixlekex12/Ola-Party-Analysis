package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.internal.auth.zzbb;

/* JADX INFO: loaded from: classes2.dex */
final class zzh extends zzn {
    final /* synthetic */ zzbb zza;

    zzh(AccountTransferClient r1, int r2, zzbb r3) {
        this.zza = r3;
        super(1609);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zze(this.zzc, this.zza);
    }
}
