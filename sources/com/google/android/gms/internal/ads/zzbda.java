package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbda extends zzbad {
    zzbda(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzbcy r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r3);
        Parcel r4 = zzdb(3, r0);
        long r1 = r4.readLong();
        r4.recycle();
        return r1;
    }

    public final zzbcv zzf(zzbcy r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        Parcel r3 = zzdb(1, r0);
        zzbcv r1 = (zzbcv) zzbaf.zza(r3, zzbcv.CREATOR);
        r3.recycle();
        return r1;
    }

    public final zzbcv zzg(zzbcy r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        Parcel r3 = zzdb(2, r0);
        zzbcv r1 = (zzbcv) zzbaf.zza(r3, zzbcv.CREATOR);
        r3.recycle();
        return r1;
    }
}
