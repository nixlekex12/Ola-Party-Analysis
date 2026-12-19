package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzah extends zzb implements zzai {
    public zzah() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        zzb((zzaa) zzc.zza(r2, zzaa.CREATOR));
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        zzc();
        goto L10
    }
}
