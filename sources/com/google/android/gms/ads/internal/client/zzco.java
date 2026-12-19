package com.google.android.gms.ads.internal.client;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbnu;
import com.google.android.gms.internal.ads.zzbrf;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface zzco extends IInterface {
    float zze() throws RemoteException;

    String zzf() throws RemoteException;

    List zzg() throws RemoteException;

    void zzh(@Nullable String r1) throws RemoteException;

    void zzi() throws RemoteException;

    void zzj(boolean r1) throws RemoteException;

    void zzk() throws RemoteException;

    void zzl(@Nullable String r1, IObjectWrapper r2) throws RemoteException;

    void zzm(zzda r1) throws RemoteException;

    void zzn(IObjectWrapper r1, String r2) throws RemoteException;

    void zzo(zzbrf r1) throws RemoteException;

    void zzp(boolean r1) throws RemoteException;

    void zzq(float r1) throws RemoteException;

    void zzr(String r1) throws RemoteException;

    void zzs(zzbnu r1) throws RemoteException;

    void zzt(String r1) throws RemoteException;

    void zzu(zzff r1) throws RemoteException;

    boolean zzv() throws RemoteException;
}
