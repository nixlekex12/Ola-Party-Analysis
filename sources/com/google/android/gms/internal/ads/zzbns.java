package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbns extends zzbad implements zzbnu {
    zzbns(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbnu
    public final void zzb(List r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzdc(1, r0);
    }
}
