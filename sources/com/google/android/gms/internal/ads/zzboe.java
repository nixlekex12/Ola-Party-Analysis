package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzboe extends zzbae implements zzbof {
    public zzboe() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
    L9:
        r4.writeNoException();
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        r3.readInt();
        zzbaf.zzc(r3);
        goto L9
    }
}
