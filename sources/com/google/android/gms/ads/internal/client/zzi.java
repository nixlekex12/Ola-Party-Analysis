package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzi extends RemoteCreator {
    public zzi() {
        super("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
        if ((r0 instanceof zzbr) == false) goto L8;
        return (zzbr) r0;
    L8:
        return new zzbr(r3);
    }

    @Nullable
    public final zzbq zza(Context r4, String r5, zzbrf r6) {
        IObjectWrapper r1 = ObjectWrapper.wrap(r4);     // Catch: Throwable -> L13 RemoteException -> L15
        IBinder r7 = ((zzbr) getRemoteCreatorInstance(r4)).zze(r1, r5, r6, 241806000);     // Catch: Throwable -> L13 RemoteException -> L15
        if (r7 == null) goto L12;
        IInterface r8 = r7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");     // Catch: Throwable -> L13 RemoteException -> L15
        if ((r8 instanceof zzbq) == false) goto L10;
        zzbq r9 = (zzbq) r8;     // Catch: Throwable -> L13 RemoteException -> L15
    L19:
        return r9;
    L10:
        r9 = new zzbo(r7);     // Catch: Throwable -> L13 RemoteException -> L15
        goto L19
    L12:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not create remote builder for AdLoader.", e);
        return null;
    }
}
