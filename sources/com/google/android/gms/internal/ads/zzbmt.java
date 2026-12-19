package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbmt extends zzbae implements zzbmu {
    public static zzbmu zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
        if ((r0 instanceof zzbmu) == false) goto L10;
        return (zzbmu) r0;
    L10:
        return new zzbms(r2);
    }
}
