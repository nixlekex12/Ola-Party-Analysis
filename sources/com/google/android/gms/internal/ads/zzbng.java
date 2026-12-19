package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbng extends zzbad {
    zzbng(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzbna r2, zzbnf r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdd(2, r0);
    }
}
