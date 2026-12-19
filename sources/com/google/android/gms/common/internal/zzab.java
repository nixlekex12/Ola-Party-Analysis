package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzab extends com.google.android.gms.internal.common.zza implements IGmsCallbacks {
    zzab(IBinder r2) {
        super(r2, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void onPostInitComplete(int r2, IBinder r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        r0.writeStrongBinder(r3);
        com.google.android.gms.internal.common.zzc.zzc(r0, r4);
        zzC(1, r0);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzb(int r1, Bundle r2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzc(int r1, IBinder r2, zzk r3) throws RemoteException {
        throw null;
    }
}
