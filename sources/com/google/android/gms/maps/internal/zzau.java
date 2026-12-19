package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzau extends com.google.android.gms.internal.maps.zzb implements zzat {
    public zzau() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzb(com.google.android.gms.internal.maps.zzu.zzg(r3.readStrongBinder()));
    L13:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        zzd(com.google.android.gms.internal.maps.zzu.zzg(r3.readStrongBinder()));
        goto L13
    L7:
        if (r2 == 3) goto L10;
        return false;
    L10:
        zzc(com.google.android.gms.internal.maps.zzu.zzg(r3.readStrongBinder()));
        goto L13
    }
}
