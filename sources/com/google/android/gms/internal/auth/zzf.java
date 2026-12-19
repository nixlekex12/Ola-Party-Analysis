package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface zzf extends IInterface {
    Bundle zzd(String r1, Bundle r2) throws RemoteException;

    @Nullable
    Bundle zze(Account r1, String r2, Bundle r3) throws RemoteException;

    @Nullable
    Bundle zzf(Account r1) throws RemoteException;

    Bundle zzg(String r1) throws RemoteException;

    AccountChangeEventsResponse zzh(AccountChangeEventsRequest r1) throws RemoteException;
}
