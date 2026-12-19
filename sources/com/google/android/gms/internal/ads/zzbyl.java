package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbyl extends zzbad implements zzbyn {
    zzbyl(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zze(zzbyh r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzf() throws RemoteException {
        zzdc(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzg(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(7, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzh() throws RemoteException {
        zzdc(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzi() throws RemoteException {
        zzdc(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzj() throws RemoteException {
        zzdc(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzk() throws RemoteException {
        zzdc(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbyn
    public final void zzl() throws RemoteException {
        zzdc(3, zza());
    }
}
