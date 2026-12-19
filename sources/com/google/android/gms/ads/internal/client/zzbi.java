package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbi extends zzbad implements zzbk {
    zzbi(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzb(zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzc() throws RemoteException {
        zzdc(1, zza());
    }
}
