package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxb extends zzbad implements zzbxd {
    zzbxb(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zze(zzbxu r2, zzbxn r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(6, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzf(zzbxu r2, zzbxn r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(5, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzg(zzbxu r2, zzbxn r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(4, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzh(String r2, zzbxn r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzbaf.zzf(r0, r3);
        zzdc(7, r0);
    }
}
