package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.zzbae;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbx extends zzbae implements zzby {
    public static zzby zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
        if ((r0 instanceof zzby) == false) goto L10;
        return (zzby) r0;
    L10:
        return new zzbw(r2);
    }
}
