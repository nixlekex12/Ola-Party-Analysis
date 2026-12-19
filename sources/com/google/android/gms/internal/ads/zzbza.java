package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbza extends IInterface {
    Bundle zzb() throws RemoteException;

    com.google.android.gms.ads.internal.client.zzdn zzc() throws RemoteException;

    zzbyx zzd() throws RemoteException;

    String zze() throws RemoteException;

    void zzf(com.google.android.gms.ads.internal.client.zzl r1, zzbzh r2) throws RemoteException;

    void zzg(com.google.android.gms.ads.internal.client.zzl r1, zzbzh r2) throws RemoteException;

    void zzh(boolean r1) throws RemoteException;

    void zzi(com.google.android.gms.ads.internal.client.zzdd r1) throws RemoteException;

    void zzj(com.google.android.gms.ads.internal.client.zzdg r1) throws RemoteException;

    void zzk(zzbzd r1) throws RemoteException;

    void zzl(zzbzo r1) throws RemoteException;

    void zzm(IObjectWrapper r1) throws RemoteException;

    void zzn(IObjectWrapper r1, boolean r2) throws RemoteException;

    boolean zzo() throws RemoteException;

    void zzp(zzbzi r1) throws RemoteException;
}
