package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdf extends zzbae implements zzdg {
    public zzdf() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static zzdg zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        if ((r0 instanceof zzdg) == false) goto L10;
        return (zzdg) r0;
    L10:
        return new zzde(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        zzs r5 = (zzs) zzbaf.zza(r2, zzs.CREATOR);
        zzbaf.zzc(r2);
        zze(r5);
        r3.writeNoException();
    L10:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        boolean r6 = zzf();
        r3.writeNoException();
        int r7 = zzbaf.zza;
        r3.writeInt(r6 ? 1 : 0);
        goto L10
    }
}
