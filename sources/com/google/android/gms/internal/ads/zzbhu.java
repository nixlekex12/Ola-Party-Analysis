package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbhu extends zzbae implements zzbhv {
    public zzbhu() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    public static zzbhv zzg(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        if ((r0 instanceof zzbhv) == false) goto L10;
        return (zzbhv) r0;
    L10:
        return new zzbht(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        IObjectWrapper r7 = zzf();
        r5.writeNoException();
        zzbaf.zzf(r5, r7);
    L20:
        return true;
    L5:
        if (r3 != 2) goto L7;
        Uri r8 = zze();
        r5.writeNoException();
        zzbaf.zze(r5, r8);
        goto L20
    L7:
        if (r3 != 3) goto L9;
        double r0 = zzb();
        r5.writeNoException();
        r5.writeDouble(r0);
        goto L20
    L9:
        if (r3 != 4) goto L11;
        int r9 = zzd();
    L16:
        r5.writeNoException();
        r5.writeInt(r9);
        goto L20
    L11:
        if (r3 == 5) goto L14;
        return false;
    L14:
        r9 = zzc();
        goto L16
    }
}
