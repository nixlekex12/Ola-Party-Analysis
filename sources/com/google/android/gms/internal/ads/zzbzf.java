package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzf extends zzbad implements zzbzh {
    zzbzf(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zze(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg() throws RemoteException {
        zzdc(1, zza());
    }
}
