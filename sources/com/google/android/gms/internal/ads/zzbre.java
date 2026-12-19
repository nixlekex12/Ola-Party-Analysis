package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbre extends zzbae implements zzbrf {
    public zzbre() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbrf zzf(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        if ((r0 instanceof zzbrf) == false) goto L10;
        return (zzbrf) r0;
    L10:
        return new zzbrd(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        String r6 = r3.readString();
        zzbaf.zzc(r3);
        IInterface r7 = zzb(r6);
    L17:
        r4.writeNoException();
        zzbaf.zzf(r4, r7);
    L18:
        return true;
    L5:
        if (r2 != 2) goto L7;
        String r8 = r3.readString();
        zzbaf.zzc(r3);
        int r9 = zze(r8);
    L15:
        r4.writeNoException();
        r4.writeInt(r9);
        goto L18
    L7:
        if (r2 != 3) goto L9;
        String r10 = r3.readString();
        zzbaf.zzc(r3);
        r7 = zzc(r10);
        goto L17
    L9:
        if (r2 == 4) goto L12;
        return false;
    L12:
        String r11 = r3.readString();
        zzbaf.zzc(r3);
        r9 = zzd(r11);
        goto L15
    }
}
