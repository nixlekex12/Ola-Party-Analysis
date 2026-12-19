package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzas extends com.google.android.gms.internal.maps.zzb implements zzar {
    public zzas() {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        boolean r5 = zza(com.google.android.gms.internal.maps.zzu.zzg(r2.readStrongBinder()));
        r3.writeNoException();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r3, r5);
        return true;
    L6:
        return false;
    }
}
