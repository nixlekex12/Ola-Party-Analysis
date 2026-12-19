package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaf extends com.google.android.gms.internal.common.zzb implements zzag {
    public static zzag zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        if ((r0 instanceof zzag) == false) goto L10;
        return (zzag) r0;
    L10:
        return new zzae(r2);
    }
}
