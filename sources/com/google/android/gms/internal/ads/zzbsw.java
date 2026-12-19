package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbsw extends zzbad implements zzbsy {
    zzbsw(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zze(String r2) throws RemoteException {
        Parcel r3 = zza();
        r3.writeString("Adapter returned null.");
        zzdc(2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzd(r0, r2);
        zzdc(3, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzg(zzbru r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(1, r0);
    }
}
