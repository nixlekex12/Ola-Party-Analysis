package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbo extends IInterface {
    void zzc(String r1, int r2, Bundle r3, zzbq r4) throws RemoteException;

    void zzd(String r1, List r2, Bundle r3, zzbq r4) throws RemoteException;

    void zze(String r1, List r2, Bundle r3, zzbq r4) throws RemoteException;

    void zzf(String r1, List r2, Bundle r3, zzbq r4) throws RemoteException;

    void zzg(String r1, List r2, Bundle r3, zzbq r4) throws RemoteException;

    void zzh(String r1, int r2, zzbq r3) throws RemoteException;

    void zzi(String r1, zzbq r2) throws RemoteException;

    void zzj(String r1, List r2, Bundle r3, zzbq r4) throws RemoteException;
}
