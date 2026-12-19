package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcv extends zzbae implements zzcw {
    public zzcv() {
        super("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    public static zzcw zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdReason");
        if ((r0 instanceof zzcw) == false) goto L10;
        return (zzcw) r0;
    L10:
        return new zzcu(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        String r5 = zze();
    L10:
        r3.writeNoException();
        r3.writeString(r5);
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        r5 = zzf();
        goto L10
    }
}
