package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzl extends zzb implements zzk {
    public static zzk zzd(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
        if ((r0 instanceof zzk) == false) goto L10;
        return (zzk) r0;
    L10:
        return new zzm(r2);
    }
}
