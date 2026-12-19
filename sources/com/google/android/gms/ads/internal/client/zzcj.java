package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbre;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcj extends zzbad implements zzcl {
    zzcj(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcl
    public final zzbrf getAdapterCreator() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        zzbrf r1 = zzbre.zzf(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcl
    public final zzen getLiteSdkVersion() throws RemoteException {
        Parcel r0 = zzdb(1, zza());
        zzen r1 = (zzen) zzbaf.zza(r0, zzen.CREATOR);
        r0.recycle();
        return r1;
    }
}
