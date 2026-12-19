package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbhz extends IInterface {
    IObjectWrapper zzb(String r1) throws RemoteException;

    void zzc() throws RemoteException;

    void zzd(IObjectWrapper r1) throws RemoteException;

    void zzdv(String r1, IObjectWrapper r2) throws RemoteException;

    void zzdw(IObjectWrapper r1) throws RemoteException;

    void zzdx(@Nullable zzbhs r1) throws RemoteException;

    void zzdy(IObjectWrapper r1) throws RemoteException;

    void zzdz(@Nullable IObjectWrapper r1) throws RemoteException;

    void zze(IObjectWrapper r1, int r2) throws RemoteException;
}
