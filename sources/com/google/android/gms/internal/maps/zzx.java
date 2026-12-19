package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzx extends zzb implements zzw {
    public static zzw zzh(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
        if ((r0 instanceof zzw) == false) goto L10;
        return (zzw) r0;
    L10:
        return new zzy(r2);
    }
}
