package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.internal.auth.zzav;

/* JADX INFO: loaded from: classes2.dex */
final class zzi extends zzn {
    final /* synthetic */ zzav zza;

    zzi(AccountTransferClient r1, int r2, zzav r3) {
        this.zza = r3;
        super(1610);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zzf(this.zzc, this.zza);
    }
}
