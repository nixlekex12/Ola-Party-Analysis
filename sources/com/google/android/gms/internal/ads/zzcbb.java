package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcbb extends zzbad implements zzcbd {
    zzcbb(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzcbd
    public final void zzb(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzcbd
    public final void zzc(String r2, String r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbaf.zzd(r0, r4);
        zzdc(3, r0);
    }
}
