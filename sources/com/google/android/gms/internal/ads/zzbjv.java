package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjv extends RemoteCreator {
    @VisibleForTesting
    public zzbjv() {
        super("com.google.android.gms.ads.NativeAdViewHolderDelegateCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
        if ((r0 instanceof zzbii) == false) goto L8;
        return (zzbii) r0;
    L8:
        return new zzbig(r3);
    }

    @Nullable
    public final zzbif zza(View r3, HashMap r4, HashMap r5) {
        IObjectWrapper r1 = ObjectWrapper.wrap(r3);     // Catch: Throwable -> L13 RemoteException -> L15
        IObjectWrapper r6 = ObjectWrapper.wrap(r4);     // Catch: Throwable -> L13 RemoteException -> L15
        IObjectWrapper r7 = ObjectWrapper.wrap(r5);     // Catch: Throwable -> L13 RemoteException -> L15
        IBinder r8 = ((zzbii) getRemoteCreatorInstance(r3.getContext())).zze(r1, r6, r7);     // Catch: Throwable -> L13 RemoteException -> L15
        if (r8 == null) goto L12;
        IInterface r9 = r8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");     // Catch: Throwable -> L13 RemoteException -> L15
        if ((r9 instanceof zzbif) == false) goto L10;
        zzbif r10 = (zzbif) r9;     // Catch: Throwable -> L13 RemoteException -> L15
    L19:
        return r10;
    L10:
        r10 = new zzbid(r8);     // Catch: Throwable -> L13 RemoteException -> L15
        goto L19
    L12:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not create remote NativeAdViewHolderDelegate.", e);
        return null;
    }
}
