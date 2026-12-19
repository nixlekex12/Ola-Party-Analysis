package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface zzciz extends IInterface {
    int zzb(String r1) throws RemoteException;

    long zzc() throws RemoteException;

    Bundle zzd(Bundle r1) throws RemoteException;

    String zze() throws RemoteException;

    String zzf() throws RemoteException;

    String zzg() throws RemoteException;

    String zzh() throws RemoteException;

    String zzi() throws RemoteException;

    List zzj(String r1, String r2) throws RemoteException;

    Map zzk(String r1, String r2, boolean r3) throws RemoteException;

    void zzl(String r1) throws RemoteException;

    void zzm(String r1, String r2, Bundle r3) throws RemoteException;

    void zzn(String r1) throws RemoteException;

    void zzo(String r1, String r2, Bundle r3) throws RemoteException;

    void zzp(Bundle r1) throws RemoteException;

    void zzq(Bundle r1) throws RemoteException;

    void zzr(Bundle r1) throws RemoteException;

    void zzs(IObjectWrapper r1, String r2, String r3) throws RemoteException;

    void zzt(String r1, String r2, IObjectWrapper r3) throws RemoteException;
}
