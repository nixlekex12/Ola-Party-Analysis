package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbq extends zzbn implements zzbr {
    public static zzbr zzb(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if ((r0 instanceof zzbr) == false) goto L7;
        return (zzbr) r0;
    L7:
        return new zzbp(r2);
    }
}
