package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmm extends zzbad implements zzbmo {
    zzbmm(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbmo
    public final void zzb(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(1, r0);
    }
}
