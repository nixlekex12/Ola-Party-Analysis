package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends zza {
    zzg(IBinder r2) {
        super(r2, "com.google.android.gms.appset.internal.IAppSetService");
    }

    public final void zzc(com.google.android.gms.appset.zza r2, zzf r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzc.zzc(r0, r3);
        zzb(1, r0);
    }
}
