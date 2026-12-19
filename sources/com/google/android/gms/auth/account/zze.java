package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface zze extends IInterface {
    void zzd(zzb r1, String r2) throws RemoteException;

    void zze(zzb r1, Account r2) throws RemoteException;

    void zzf(boolean r1) throws RemoteException;
}
