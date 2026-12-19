package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcbi extends zzbae implements zzcbj {
    public static zzcbj zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
        if ((r0 instanceof zzcbj) == false) goto L10;
        return (zzcbj) r0;
    L10:
        return new zzcbh(r2);
    }
}
