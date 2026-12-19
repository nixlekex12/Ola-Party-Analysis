package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjk extends zzbad implements zzbjm {
    zzbjk(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbjm
    public final boolean zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzbaf.zzf(r0, r2);
        Parcel r3 = zzdb(2, r0);
        boolean r1 = zzbaf.zzg(r3);
        r3.recycle();
        return r1;
    }
}
