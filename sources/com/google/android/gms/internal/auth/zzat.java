package com.google.android.gms.internal.auth;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public interface zzat extends IInterface {
    void zzb(byte[] r1) throws RemoteException;

    void zzc(DeviceMetaData r1) throws RemoteException;

    void zzd(Status r1) throws RemoteException;

    void zze() throws RemoteException;

    void zzf(Status r1, com.google.android.gms.auth.api.accounttransfer.zzw r2) throws RemoteException;

    void zzg(Status r1, com.google.android.gms.auth.api.accounttransfer.zzo r2) throws RemoteException;

    void zzh(Status r1) throws RemoteException;
}
