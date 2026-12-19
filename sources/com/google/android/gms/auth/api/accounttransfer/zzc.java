package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.internal.auth.zzaz;

/* JADX INFO: loaded from: classes2.dex */
final class zzc extends zzn {
    final /* synthetic */ zzaz zza;

    zzc(AccountTransferClient r1, int r2, zzaz r3) {
        this.zza = r3;
        super(1606);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zzh(this.zzc, this.zza);
    }
}
