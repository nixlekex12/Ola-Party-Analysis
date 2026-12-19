package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxi extends zzbad implements zzbxk {
    zzbxi(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbxk
    public final void zze(com.google.android.gms.ads.internal.util.zzbb r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbxk
    public final void zzf(ParcelFileDescriptor r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(1, r0);
    }
}
