package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbc extends zzbad implements zzbe {
    zzbc(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IAdClickListener");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbe
    public final void zzb() throws RemoteException {
        zzdc(1, zza());
    }
}
