package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvt extends zzbad implements zzbvv {
    zzbvt(IBinder r2) {
        super(r2, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zze(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzdc(2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zzf(List r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzdc(1, r0);
    }
}
