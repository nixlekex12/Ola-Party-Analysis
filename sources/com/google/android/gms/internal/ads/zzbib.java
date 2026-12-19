package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbib extends zzbae implements zzbic {
    public static zzbic zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
        if ((r0 instanceof zzbic) == false) goto L10;
        return (zzbic) r0;
    L10:
        return new zzbia(r2);
    }
}
