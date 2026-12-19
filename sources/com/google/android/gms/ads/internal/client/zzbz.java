package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbz extends zzbad implements zzcb {
    zzbz(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcb
    public final void zzc(String r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzdc(1, r0);
    }
}
