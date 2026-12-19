package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbym extends zzbae implements zzbyn {
    public static zzbyn zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
        if ((r0 instanceof zzbyn) == false) goto L10;
        return (zzbyn) r0;
    L10:
        return new zzbyl(r2);
    }
}
