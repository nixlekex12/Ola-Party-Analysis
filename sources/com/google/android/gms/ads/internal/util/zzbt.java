package com.google.android.gms.ads.internal.util;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public interface zzbt extends IInterface {
    void zze(IObjectWrapper r1) throws RemoteException;

    boolean zzf(IObjectWrapper r1, String r2, String r3) throws RemoteException;

    boolean zzg(IObjectWrapper r1, com.google.android.gms.ads.internal.offline.buffering.zza r2) throws RemoteException;
}
