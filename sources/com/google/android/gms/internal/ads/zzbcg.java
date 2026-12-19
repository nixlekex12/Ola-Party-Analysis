package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbcg extends IInterface {
    com.google.android.gms.ads.internal.client.zzbu zze() throws RemoteException;

    com.google.android.gms.ads.internal.client.zzdn zzf() throws RemoteException;

    void zzg(boolean r1) throws RemoteException;

    void zzh(com.google.android.gms.ads.internal.client.zzdg r1) throws RemoteException;

    void zzi(IObjectWrapper r1, zzbcn r2) throws RemoteException;
}
