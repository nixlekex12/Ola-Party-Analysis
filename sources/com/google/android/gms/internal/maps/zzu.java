package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzu extends zzb implements zzt {
    public static zzt zzg(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        if ((r0 instanceof zzt) == false) goto L10;
        return (zzt) r0;
    L10:
        return new zzv(r2);
    }
}
