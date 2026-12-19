package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdh extends zzbad implements zzdj {
    zzdh(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // com.google.android.gms.ads.internal.client.zzdj
    public final void zze(String r2, IObjectWrapper r3, IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzbaf.zzf(r0, r3);
        zzbaf.zzf(r0, r4);
        zzdc(1, r0);
    }
}
