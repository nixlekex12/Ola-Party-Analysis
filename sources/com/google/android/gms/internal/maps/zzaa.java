package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaa extends zzb implements zzz {
    public static zzz zzi(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
        if ((r0 instanceof zzz) == false) goto L10;
        return (zzz) r0;
    L10:
        return new zzab(r2);
    }
}
