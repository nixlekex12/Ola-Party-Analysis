package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbn extends zzl implements zzbo {
    public static zzbo zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        if ((r0 instanceof zzbo) == false) goto L10;
        return (zzbo) r0;
    L10:
        return new zzbm(r2);
    }
}
