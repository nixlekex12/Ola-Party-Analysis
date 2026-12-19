package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbtf extends zzbad implements zzbth {
    zzbtf(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final void zze(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final void zzf(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final void zzg(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(3, r0);
    }
}
