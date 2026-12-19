package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbjl extends zzbae implements zzbjm {
    public static zzbjm zzb(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
        if ((r0 instanceof zzbjm) == false) goto L7;
        return (zzbjm) r0;
    L7:
        return new zzbjk(r2);
    }
}
