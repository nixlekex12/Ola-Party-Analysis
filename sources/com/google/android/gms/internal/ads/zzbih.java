package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbih extends zzbae implements zzbii {
    public static zzbii zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
        if ((r0 instanceof zzbii) == false) goto L10;
        return (zzbii) r0;
    L10:
        return new zzbig(r2);
    }
}
