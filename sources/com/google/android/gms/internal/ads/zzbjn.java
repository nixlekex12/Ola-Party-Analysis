package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjn extends zzbad implements zzbjp {
    zzbjn(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zze() throws RemoteException {
        zzdc(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zzf(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(1, r0);
    }
}
