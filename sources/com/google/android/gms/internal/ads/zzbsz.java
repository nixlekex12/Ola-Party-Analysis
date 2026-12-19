package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsz extends zzbad implements zzbtb {
    zzbsz(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zze(String r2) throws RemoteException {
        Parcel r3 = zza();
        r3.writeString("Adapter returned null.");
        zzdc(3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(4, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zzg() throws RemoteException {
        zzdc(2, zza());
    }
}
