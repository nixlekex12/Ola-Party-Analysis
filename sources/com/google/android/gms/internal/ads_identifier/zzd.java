package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r2) {
        super(r2, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String zzc() throws RemoteException {
        Parcel r0 = zzb(1, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zzd() throws RemoteException {
        Parcel r0 = zzb(6, zza());
        boolean r1 = zzc.zzb(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zze(boolean r2) throws RemoteException {
        Parcel r3 = zza();
        zzc.zza(r3, true);
        Parcel r4 = zzb(2, r3);
        boolean r0 = zzc.zzb(r4);
        r4.recycle();
        return r0;
    }
}
