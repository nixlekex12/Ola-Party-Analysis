package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvo extends zzbae implements zzbvp {
    public static zzbvp zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.purchase.client.IInAppPurchaseListener");
        if ((r0 instanceof zzbvp) == false) goto L10;
        return (zzbvp) r0;
    L10:
        return new zzbvn(r2);
    }
}
