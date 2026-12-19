package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbuz extends IInterface {
    void zze(Intent r1) throws RemoteException;

    void zzf(String[] r1, int[] r2, IObjectWrapper r3) throws RemoteException;

    void zzg(IObjectWrapper r1) throws RemoteException;

    void zzh() throws RemoteException;

    void zzi(IObjectWrapper r1, String r2, String r3) throws RemoteException;

    void zzj(IObjectWrapper r1, com.google.android.gms.ads.internal.offline.buffering.zza r2) throws RemoteException;
}
