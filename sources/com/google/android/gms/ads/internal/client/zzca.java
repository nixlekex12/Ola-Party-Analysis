package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzca extends zzbae implements zzcb {
    public zzca() {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    public static zzcb zzd(IBinder r2) {
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
        if ((r0 instanceof zzcb) == false) goto L7;
        return (zzcb) r0;
    L7:
        return new zzbz(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L6;
        String r6 = r3.readString();
        String r0 = r3.readString();
        zzbaf.zzc(r3);
        zzc(r6, r0);
        r4.writeNoException();
        return true;
    L6:
        return false;
    }
}
