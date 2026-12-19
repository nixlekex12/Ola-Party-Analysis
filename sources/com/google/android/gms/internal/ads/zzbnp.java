package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbnp extends zzbad implements zzbnr {
    zzbnp(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbnr
    public final void zze(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbnr
    public final void zzf() throws RemoteException {
        zzdc(2, zza());
    }
}
