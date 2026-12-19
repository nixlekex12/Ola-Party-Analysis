package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbxn extends IInterface {
    void zze(com.google.android.gms.ads.internal.util.zzbb r1) throws RemoteException;

    @Deprecated
    void zzf(ParcelFileDescriptor r1) throws RemoteException;

    void zzg(ParcelFileDescriptor r1, zzbxu r2) throws RemoteException;
}
