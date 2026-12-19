package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzr extends zzb implements zzq {
    public static zzq zzf(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IIndoorLevelDelegate");
        if ((r0 instanceof zzq) == false) goto L10;
        return (zzq) r0;
    L10:
        return new zzs(r2);
    }
}
