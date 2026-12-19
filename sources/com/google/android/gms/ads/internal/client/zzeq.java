package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeq extends RemoteCreator {
    public zzeq() {
        super("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl");
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    protected final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
        if ((r0 instanceof zzcp) == false) goto L8;
        return (zzcp) r0;
    L8:
        return new zzcp(r3);
    }

    @Nullable
    public final zzco zza(Context r4) {
        IObjectWrapper r1 = ObjectWrapper.wrap(r4);     // Catch: Throwable -> L13 RemoteException -> L15
        IBinder r5 = ((zzcp) getRemoteCreatorInstance(r4)).zze(r1, 241806000);     // Catch: Throwable -> L13 RemoteException -> L15
        if (r5 == null) goto L12;
        IInterface r2 = r5.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");     // Catch: Throwable -> L13 RemoteException -> L15
        if ((r2 instanceof zzco) == false) goto L10;
        zzco r3 = (zzco) r2;     // Catch: Throwable -> L13 RemoteException -> L15
    L19:
        return r3;
    L10:
        r3 = new zzcm(r5);     // Catch: Throwable -> L13 RemoteException -> L15
        goto L19
    L12:
        return null;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not get remote MobileAdsSettingManager.", e);
        return null;
    }
}
