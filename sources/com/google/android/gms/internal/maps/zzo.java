package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzo extends zzb implements zzn {
    public static zzn zze(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IIndoorBuildingDelegate");
        if ((r0 instanceof zzn) == false) goto L10;
        return (zzn) r0;
    L10:
        return new zzp(r2);
    }
}
