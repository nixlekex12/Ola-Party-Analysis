package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbfj extends zzbae implements zzbfk {
    public static zzbfk zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.customrenderedad.client.IOnCustomRenderedAdLoadedListener");
        if ((r0 instanceof zzbfk) == false) goto L10;
        return (zzbfk) r0;
    L10:
        return new zzbfi(r2);
    }
}
