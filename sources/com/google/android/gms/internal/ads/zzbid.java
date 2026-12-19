package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbid extends zzbad implements zzbif {
    zzbid(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final void zzb(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final void zzc(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbif
    public final void zzd() throws RemoteException {
        zzdc(2, zza());
    }
}
