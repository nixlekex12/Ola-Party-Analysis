package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzad extends zzb implements zzac {
    public static zzac zzj(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
        if ((r0 instanceof zzac) == false) goto L10;
        return (zzac) r0;
    L10:
        return new zzae(r2);
    }
}
