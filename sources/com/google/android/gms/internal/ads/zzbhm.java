package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhm extends zzbad implements zzbho {
    zzbhm(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzbho
    public final String zzg() throws RemoteException {
        Parcel r0 = zzdb(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbho
    public final List zzh() throws RemoteException {
        Parcel r0 = zzdb(3, zza());
        ArrayList r1 = zzbaf.zzb(r0);
        r0.recycle();
        return r1;
    }
}
