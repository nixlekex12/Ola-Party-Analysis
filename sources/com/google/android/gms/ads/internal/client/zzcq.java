package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcq extends zzbad implements zzcs {
    zzcq(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcs
    public final void zze() throws RemoteException {
        zzdc(1, zza());
    }
}
