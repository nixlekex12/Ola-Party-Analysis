package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzi extends com.google.android.gms.internal.maps.zzb implements zzh {
    public zzi() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean dispatchTransaction(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        IObjectWrapper r6 = zzh(com.google.android.gms.internal.maps.zzu.zzg(r3.readStrongBinder()));
    L10:
        r4.writeNoException();
        com.google.android.gms.internal.maps.zzc.zza(r4, r6);
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        r6 = zzi(com.google.android.gms.internal.maps.zzu.zzg(r3.readStrongBinder()));
        goto L10
    }
}
