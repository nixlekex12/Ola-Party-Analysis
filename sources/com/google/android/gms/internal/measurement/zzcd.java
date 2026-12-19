package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcd extends zzbm implements zzcf {
    zzcd(IBinder r2) {
        super(r2, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.zzcf
    public final void zzd(Bundle r2) throws RemoteException {
        Parcel r0 = zza();
        zzbo.zze(r0, r2);
        zzc(1, r0);
    }
}
