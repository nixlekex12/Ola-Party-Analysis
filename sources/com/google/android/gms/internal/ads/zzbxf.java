package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxf extends zzbad implements zzbxh {
    zzbxf(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.request.IAdsService");
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final void zze(zzbwz r2, zzbxk r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final void zzf(zzbwv r2, zzbxk r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdc(1, r0);
    }
}
