package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbk extends com.google.android.gms.internal.location.zzb implements zzbl {
    public zzbk() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static zzbl zzb(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        if ((r0 instanceof zzbl) == false) goto L7;
        return (zzbl) r0;
    L7:
        return new zzbj(r2);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        zzd((Location) com.google.android.gms.internal.location.zzc.zza(r2, Location.CREATOR));
        return true;
    L6:
        return false;
    }
}
