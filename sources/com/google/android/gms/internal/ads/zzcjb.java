package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcjb extends zzbae implements zzcjc {
    public static zzcjc zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
        if ((r0 instanceof zzcjc) == false) goto L10;
        return (zzcjc) r0;
    L10:
        return new zzcja(r2);
    }
}
