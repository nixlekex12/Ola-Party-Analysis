package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbju extends RemoteCreator {
    @VisibleForTesting
    public zzbju() {
        super("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
        if ((r0 instanceof zzbic) == false) goto L8;
        return (zzbic) r0;
    L8:
        return new zzbia(r3);
    }

    @Nullable
    public final zzbhz zza(Context r4, FrameLayout r5, FrameLayout r6) {
        IObjectWrapper r1 = ObjectWrapper.wrap(r4);     // Catch: Throwable -> L13 RemoteException -> L15
        IObjectWrapper r7 = ObjectWrapper.wrap(r5);     // Catch: Throwable -> L13 RemoteException -> L15
        IObjectWrapper r8 = ObjectWrapper.wrap(r6);     // Catch: Throwable -> L13 RemoteException -> L15
        IBinder r9 = ((zzbic) getRemoteCreatorInstance(r4)).zze(r1, r7, r8, 241806000);     // Catch: Throwable -> L13 RemoteException -> L15
        if (r9 == null) goto L12;
        IInterface r10 = r9.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");     // Catch: Throwable -> L13 RemoteException -> L15
        if ((r10 instanceof zzbhz) == false) goto L10;
        zzbhz r11 = (zzbhz) r10;     // Catch: Throwable -> L13 RemoteException -> L15
    L19:
        return r11;
    L10:
        r11 = new zzbhx(r9);     // Catch: Throwable -> L13 RemoteException -> L15
        goto L19
    L12:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not create remote NativeAdViewDelegate.", e);
        return null;
    }
}
