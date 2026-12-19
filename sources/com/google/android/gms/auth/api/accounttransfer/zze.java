package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.internal.auth.zzax;

/* JADX INFO: loaded from: classes2.dex */
final class zze extends zzl {
    final /* synthetic */ zzax zza;

    zze(AccountTransferClient r1, int r2, zzax r3) {
        this.zza = r3;
        super(1607, null);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zzg(new zzd(this, this), this.zza);
    }
}
