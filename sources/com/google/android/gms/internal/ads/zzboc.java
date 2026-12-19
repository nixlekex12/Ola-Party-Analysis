package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzboc extends IInterface {
    com.google.android.gms.ads.internal.client.zzdq zzb() throws RemoteException;

    zzbhs zzc() throws RemoteException;

    void zzd() throws RemoteException;

    void zze(IObjectWrapper r1) throws RemoteException;

    void zzf(IObjectWrapper r1, zzbof r2) throws RemoteException;
}
