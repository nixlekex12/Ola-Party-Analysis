package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbyv extends zzbad implements zzbyx {
    zzbyv(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzbyx
    public final int zze() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbyx
    public final String zzf() throws RemoteException {
        Parcel r0 = zzdb(1, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }
}
