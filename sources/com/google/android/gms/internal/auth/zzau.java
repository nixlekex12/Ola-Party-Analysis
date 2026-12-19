package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzau extends zza {
    zzau(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService");
    }

    public final void zzd(zzat r2, zzaq r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(7, r0);
    }

    public final void zze(zzat r2, zzbb r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(8, r0);
    }

    public final void zzf(zzat r2, zzav r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(9, r0);
    }

    public final void zzg(zzat r2, zzax r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(6, r0);
    }

    public final void zzh(zzat r2, zzaz r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(5, r0);
    }
}
