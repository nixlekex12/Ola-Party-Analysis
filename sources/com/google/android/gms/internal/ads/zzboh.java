package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzboh extends zzbae implements zzboi {
    public static zzboi zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
        if ((r0 instanceof zzboi) == false) goto L10;
        return (zzboi) r0;
    L10:
        return new zzbog(r2);
    }
}
