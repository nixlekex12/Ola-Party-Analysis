package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvh extends zzbad implements zzbvj {
    zzbvh(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbvj
    public final IBinder zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(1, r0);
        IBinder r1 = r3.readStrongBinder();
        r3.recycle();
        return r1;
    }
}
