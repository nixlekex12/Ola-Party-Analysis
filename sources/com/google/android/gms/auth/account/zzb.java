package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface zzb extends IInterface {
    void zzb(@Nullable Account r1) throws RemoteException;

    void zzc(boolean r1) throws RemoteException;
}
