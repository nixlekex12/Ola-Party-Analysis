package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbp extends zzbm implements zzbr {
    zzbp(IBinder r2) {
        super(r2, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbr
    public final Bundle zzd(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        Parcel r3 = zzb(1, r0);
        Bundle r1 = (Bundle) zzbo.zza(r3, Bundle.CREATOR);
        r3.recycle();
        return r1;
    }
}
