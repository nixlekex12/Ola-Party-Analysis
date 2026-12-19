package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
    zzw(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    public final Account zzb() throws RemoteException {
        Parcel r0 = zzB(2, zza());
        Account r1 = (Account) com.google.android.gms.internal.common.zzc.zza(r0, Account.CREATOR);
        r0.recycle();
        return r1;
    }
}
