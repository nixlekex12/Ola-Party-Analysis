package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvm extends zzbad implements zzfvo {
    zzfvm(IBinder r2) {
        super(r2, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    @Override // com.google.android.gms.internal.ads.zzfvo
    public final void zze(Bundle r2, zzfvq r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdd(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzfvo
    public final void zzf(String r2, Bundle r3, zzfvq r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzbaf.zzd(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdd(1, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzfvo
    public final void zzg(Bundle r2, zzfvq r3) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzbaf.zzf(r0, r3);
        zzdd(3, r0);
    }
}
