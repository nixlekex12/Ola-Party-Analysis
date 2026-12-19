package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbvb extends zzbae implements zzbvc {
    public static zzbvc zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
        if ((r0 instanceof zzbvc) == false) goto L10;
        return (zzbvc) r0;
    L10:
        return new zzbva(r2);
    }
}
