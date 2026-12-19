package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzfvn extends zzbae implements zzfvo {
    public static zzfvo zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.play.core.lmd.protocol.ILmdOverlayService");
        if ((r0 instanceof zzfvo) == false) goto L10;
        return (zzfvo) r0;
    L10:
        return new zzfvm(r2);
    }
}
