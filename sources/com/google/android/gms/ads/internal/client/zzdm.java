package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdm extends zzbae implements zzdn {
    public zzdm() {
        super("com.google.android.gms.ads.internal.client.IResponseInfo");
    }

    public static zzdn zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        if ((r0 instanceof zzdn) == false) goto L10;
        return (zzdn) r0;
    L10:
        return new zzdl(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        String r5 = zzh();
    L12:
        r3.writeNoException();
        r3.writeString(r5);
        return true;
    L6:
        Parcelable r6 = zze();
    L8:
        r3.writeNoException();
        zzbaf.zze(r3, r6);
        return true;
    L7:
        r6 = zzf();
        goto L8
    L9:
        List r7 = zzj();
        r3.writeNoException();
        r3.writeTypedList(r7);
        return true;
    L10:
        r5 = zzi();
        goto L12
    L11:
        r5 = zzg();
        goto L12
    }
}
