package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zze extends IInterface {
    IObjectWrapper zza(float r1) throws RemoteException;

    IObjectWrapper zza(int r1) throws RemoteException;

    IObjectWrapper zza(Bitmap r1) throws RemoteException;

    IObjectWrapper zza(String r1) throws RemoteException;

    IObjectWrapper zzb(String r1) throws RemoteException;

    IObjectWrapper zzc(String r1) throws RemoteException;

    IObjectWrapper zzi() throws RemoteException;
}
