package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbh extends com.google.android.gms.internal.location.zzb implements zzbi {
    public zzbh() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static zzbi zzb(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if ((r0 instanceof zzbi) == false) goto L7;
        return (zzbi) r0;
    L7:
        return new zzbg(r2);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        zze((LocationResult) com.google.android.gms.internal.location.zzc.zza(r2, LocationResult.CREATOR));
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        zzd((LocationAvailability) com.google.android.gms.internal.location.zzc.zza(r2, LocationAvailability.CREATOR));
        goto L10
    }
}
