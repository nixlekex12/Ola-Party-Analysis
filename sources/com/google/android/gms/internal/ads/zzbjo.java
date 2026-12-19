package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbjo extends zzbae implements zzbjp {
    public zzbjo() {
        super("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        String r5 = r2.readString();
        zzbaf.zzc(r2);
        zzf(r5);
    L10:
        r3.writeNoException();
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        zze();
        goto L10
    }
}
