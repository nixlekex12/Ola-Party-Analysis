package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbig extends zzbad implements zzbii {
    zzbig(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegateCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbii
    public final IBinder zze(IObjectWrapper r2, IObjectWrapper r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        Parcel r5 = zzdb(1, r0);
        IBinder r6 = r5.readStrongBinder();
        r5.recycle();
        return r6;
    }
}
