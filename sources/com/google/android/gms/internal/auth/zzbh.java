package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbh extends zza {
    zzbh(IBinder r2) {
        super(r2, "com.google.android.gms.auth.api.internal.IAuthService");
    }

    public final void zzd(zzbg r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc(3, r0);
    }

    public final void zze(zzbg r2, ProxyRequest r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(1, r0);
    }
}
