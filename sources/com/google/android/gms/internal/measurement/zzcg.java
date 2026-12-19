package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcg extends zzbm implements zzci {
    zzcg(IBinder r2) {
        super(r2, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final int zzd() throws RemoteException {
        Parcel r0 = zzb(2, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.measurement.zzci
    public final void zze(String r2, String r3, Bundle r4, long r5) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        r0.writeString(r3);
        zzbo.zze(r0, r4);
        r0.writeLong(r5);
        zzc(1, r0);
    }
}
