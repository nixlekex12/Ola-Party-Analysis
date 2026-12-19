package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzm {
    public zzbzm() {
    }

    @Nullable
    public static final zzbza zza(Context r4, String r5, zzbrf r6) {
        IObjectWrapper r0 = ObjectWrapper.wrap(r4);
        IBinder r7 = ((zzbze) com.google.android.gms.ads.internal.util.client.zzq.zzb(r4, "com.google.android.gms.ads.rewarded.ChimeraRewardedAdCreatorImpl", new zzbzl())).zze(r0, r5, r6, 241806000);     // Catch: Throwable -> L13 com.google.android.gms.ads.internal.util.client.zzp -> L15
        if (r7 == null) goto L12;
        IInterface r8 = r7.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");     // Catch: Throwable -> L13 com.google.android.gms.ads.internal.util.client.zzp -> L15
        if ((r8 instanceof zzbza) == false) goto L10;
        zzbza r9 = (zzbza) r8;     // Catch: Throwable -> L13 com.google.android.gms.ads.internal.util.client.zzp -> L15
    L19:
        return r9;
    L10:
        r9 = new zzbyy(r7);     // Catch: Throwable -> L13 com.google.android.gms.ads.internal.util.client.zzp -> L15
        goto L19
    L12:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return null;
    }
}
