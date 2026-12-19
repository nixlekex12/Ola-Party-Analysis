package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbhn extends zzbae implements zzbho {
    public zzbhn() {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    public static zzbho zzj(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        if ((r0 instanceof zzbho) == false) goto L10;
        return (zzbho) r0;
    L10:
        return new zzbhm(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 2) goto L5;
        String r5 = zzg();
        r3.writeNoException();
        r3.writeString(r5);
        return true;
    L5:
        if (r1 == 3) goto L8;
        return false;
    L8:
        List r6 = zzh();
        r3.writeNoException();
        r3.writeList(r6);
        return true;
    }
}
