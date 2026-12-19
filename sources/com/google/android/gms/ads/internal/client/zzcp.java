package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcp extends zzbad {
    zzcp(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
    }

    public final IBinder zze(IObjectWrapper r1, int r2) throws RemoteException {
        Parcel r3 = zza();
        zzbaf.zzf(r3, r1);
        r3.writeInt(241806000);
        Parcel r4 = zzdb(1, r3);
        IBinder r5 = r4.readStrongBinder();
        r4.recycle();
        return r5;
    }
}
