package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbyq extends zzbad implements zzbys {
    zzbyq(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(8, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzf(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzg(IObjectWrapper r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeInt(r3);
        zzdc(9, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzh(IObjectWrapper r1) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzi(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzj(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(4, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzk(IObjectWrapper r1, int r2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzl(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzm(IObjectWrapper r2, zzbyt r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzd(r0, r3);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzn(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(11, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzo(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(5, r0);
    }
}
