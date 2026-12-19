package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcbc extends zzbae implements zzcbd {
    public zzcbc() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        r4.readString();
        r4.readString();
        zzbaf.zzc(r4);
    L13:
        r5.writeNoException();
        return true;
    L5:
        if (r3 != 2) goto L7;
        String r7 = r4.readString();
        zzbaf.zzc(r4);
        zzb(r7);
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        String r8 = r4.readString();
        String r0 = r4.readString();
        Bundle r1 = (Bundle) zzbaf.zza(r4, Bundle.CREATOR);
        zzbaf.zzc(r4);
        zzc(r8, r0, r1);
        goto L13
    }
}
