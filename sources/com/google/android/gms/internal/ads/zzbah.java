package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbah extends zzbae implements zzbai {
    public static zzbai zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
        if ((r0 instanceof zzbai) == false) goto L10;
        return (zzbai) r0;
    L10:
        return new zzbag(r2);
    }
}
