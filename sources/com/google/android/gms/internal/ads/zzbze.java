package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbze extends zzbad {
    zzbze(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
    }

    public final IBinder zze(IObjectWrapper r1, String r2, zzbrf r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzbaf.zzf(r5, r1);
        r5.writeString(r2);
        zzbaf.zzf(r5, r3);
        r5.writeInt(241806000);
        Parcel r6 = zzdb(1, r5);
        IBinder r7 = r6.readStrongBinder();
        r6.recycle();
        return r7;
    }
}
