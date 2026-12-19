package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzbte extends IInterface {
    com.google.android.gms.ads.internal.client.zzdq zze() throws RemoteException;

    zzbtt zzf() throws RemoteException;

    zzbtt zzg() throws RemoteException;

    void zzh(IObjectWrapper r1, String r2, Bundle r3, Bundle r4, com.google.android.gms.ads.internal.client.zzq r5, zzbth r6) throws RemoteException;

    void zzi(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbsp r5, zzbrl r6) throws RemoteException;

    void zzj(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbss r5, zzbrl r6, com.google.android.gms.ads.internal.client.zzq r7) throws RemoteException;

    void zzk(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbss r5, zzbrl r6, com.google.android.gms.ads.internal.client.zzq r7) throws RemoteException;

    void zzl(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbsv r5, zzbrl r6) throws RemoteException;

    void zzm(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbsy r5, zzbrl r6) throws RemoteException;

    void zzn(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbsy r5, zzbrl r6, zzbhk r7) throws RemoteException;

    void zzo(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbtb r5, zzbrl r6) throws RemoteException;

    void zzp(String r1, String r2, com.google.android.gms.ads.internal.client.zzl r3, IObjectWrapper r4, zzbtb r5, zzbrl r6) throws RemoteException;

    void zzq(String r1) throws RemoteException;

    boolean zzr(IObjectWrapper r1) throws RemoteException;

    boolean zzs(IObjectWrapper r1) throws RemoteException;

    boolean zzt(IObjectWrapper r1) throws RemoteException;
}
