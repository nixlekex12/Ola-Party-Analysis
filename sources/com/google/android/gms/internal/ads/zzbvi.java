package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbvi extends zzbae implements zzbvj {
    public static zzbvj zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        if ((r0 instanceof zzbvj) == false) goto L10;
        return (zzbvj) r0;
    L10:
        return new zzbvh(r2);
    }
}
