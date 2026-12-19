package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbne extends zzbae implements zzbnf {
    public zzbne() {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        ParcelFileDescriptor r5 = (ParcelFileDescriptor) zzbaf.zza(r2, ParcelFileDescriptor.CREATOR);
        zzbaf.zzc(r2);
        zzb(r5);
        return true;
    L6:
        return false;
    }
}
