package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbj extends com.google.android.gms.internal.location.zza implements zzbl {
    zzbj(IBinder r2) {
        super(r2, "com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.location.zzbl
    public final void zzd(Location r1) throws RemoteException {
        throw null;
    }
}
