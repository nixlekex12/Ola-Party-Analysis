package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvd extends RemoteCreator {
    public zzbvd() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
        if ((r0 instanceof zzbvj) == false) goto L8;
        return (zzbvj) r0;
    L8:
        return new zzbvh(r3);
    }

    @Nullable
    public final zzbvg zza(Activity r5) {
        IObjectWrapper r2 = ObjectWrapper.wrap(r5);     // Catch: RemoteCreator.RemoteCreatorException -> L13 RemoteException -> L16
        IBinder r6 = ((zzbvj) getRemoteCreatorInstance(r5)).zze(r2);     // Catch: RemoteCreator.RemoteCreatorException -> L13 RemoteException -> L16
        if (r6 == null) goto L12;
        IInterface r3 = r6.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");     // Catch: RemoteCreator.RemoteCreatorException -> L13 RemoteException -> L16
        if ((r3 instanceof zzbvg) == false) goto L10;
        zzbvg r4 = (zzbvg) r3;     // Catch: RemoteCreator.RemoteCreatorException -> L13 RemoteException -> L16
    L20:
        return r4;
    L10:
        r4 = new zzbve(r6);     // Catch: RemoteCreator.RemoteCreatorException -> L13 RemoteException -> L16
        goto L20
    L12:
        return null;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not create remote AdOverlay.", e);
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not create remote AdOverlay.", e);
        return null;
    }
}
