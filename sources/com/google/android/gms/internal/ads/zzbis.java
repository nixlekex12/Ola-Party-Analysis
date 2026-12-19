package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbis extends zzbae implements zzbit {
    public static zzbit zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
        if ((r0 instanceof zzbit) == false) goto L10;
        return (zzbit) r0;
    L10:
        return new zzbir(r2);
    }
}
