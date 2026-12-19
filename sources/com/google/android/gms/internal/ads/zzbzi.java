package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzi extends zzbad {
    zzbzi(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    public final void zze(zzbyx r2, String r3, String r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        r0.writeString(r3);
        r0.writeString(r4);
        zzdc(2, r0);
    }
}
