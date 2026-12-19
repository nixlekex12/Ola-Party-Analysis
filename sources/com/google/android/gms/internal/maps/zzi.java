package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzi extends zzb implements zzh {
    public static zzh zzc(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
        if ((r0 instanceof zzh) == false) goto L10;
        return (zzh) r0;
    L10:
        return new zzj(r2);
    }
}
