package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbod extends zzbad implements zzbof {
    zzbod(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbof
    public final void zze(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbof
    public final void zzf() throws RemoteException {
        zzdc(1, zza());
    }
}
