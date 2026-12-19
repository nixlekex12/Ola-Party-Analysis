package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbja extends zzbad implements zzbjc {
    zzbja(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbjc
    public final void zze(zzbip r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        zzdc(1, r0);
    }
}
