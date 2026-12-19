package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbiv extends zzbae implements zzbiw {
    public static zzbiw zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
        if ((r0 instanceof zzbiw) == false) goto L10;
        return (zzbiw) r0;
    L10:
        return new zzbiu(r2);
    }
}
