package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcu extends zzbad implements zzcw {
    zzcu(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcw
    public final String zze() throws RemoteException {
        Parcel r0 = zzdb(1, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcw
    public final String zzf() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }
}
