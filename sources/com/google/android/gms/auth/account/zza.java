package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zza extends com.google.android.gms.internal.auth.zzb implements zzb {
    public zza() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        Account r5 = (Account) com.google.android.gms.internal.auth.zzc.zza(r2, Account.CREATOR);
        com.google.android.gms.internal.auth.zzc.zzb(r2);
        zzb(r5);
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        boolean r6 = com.google.android.gms.internal.auth.zzc.zzf(r2);
        com.google.android.gms.internal.auth.zzc.zzb(r2);
        zzc(r6);
        goto L10
    }
}
