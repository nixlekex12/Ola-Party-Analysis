package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbvu extends zzbae implements zzbvv {
    public zzbvu() {
        super("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    public static zzbvv zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        if ((r0 instanceof zzbvv) == false) goto L10;
        return (zzbvv) r0;
    L10:
        return new zzbvt(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        ArrayList r6 = r3.createTypedArrayList(Uri.CREATOR);
        zzbaf.zzc(r3);
        zzf(r6);
    L10:
        r4.writeNoException();
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        String r7 = r3.readString();
        zzbaf.zzc(r3);
        zze(r7);
        goto L10
    }
}
