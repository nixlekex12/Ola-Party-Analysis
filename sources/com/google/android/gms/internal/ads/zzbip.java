package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbip extends IInterface {
    com.google.android.gms.ads.internal.client.zzdq zze() throws RemoteException;

    zzbhs zzf() throws RemoteException;

    zzbhv zzg(String r1) throws RemoteException;

    IObjectWrapper zzh() throws RemoteException;

    String zzi() throws RemoteException;

    String zzj(String r1) throws RemoteException;

    List zzk() throws RemoteException;

    void zzl() throws RemoteException;

    void zzm() throws RemoteException;

    void zzn(String r1) throws RemoteException;

    void zzo() throws RemoteException;

    void zzp(IObjectWrapper r1) throws RemoteException;

    boolean zzq() throws RemoteException;

    boolean zzr(IObjectWrapper r1) throws RemoteException;

    boolean zzs(IObjectWrapper r1) throws RemoteException;

    boolean zzt() throws RemoteException;
}
