package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvr extends zzbae implements zzbvs {
    public static zzbvs zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IPlayStorePurchaseListener");
        if ((r0 instanceof zzbvs) == false) goto L10;
        return (zzbvs) r0;
    L10:
        return new zzbvq(r2);
    }
}
