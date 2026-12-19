package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbjf extends zzbae implements zzbjg {
    public zzbjf() {
        super("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    public static zzbjg zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
        if ((r0 instanceof zzbjg) == false) goto L10;
        return (zzbjg) r0;
    L10:
        return new zzbje(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L6;
        com.google.android.gms.ads.internal.client.zzbu r6 = com.google.android.gms.ads.internal.client.zzbt.zzad(r3.readStrongBinder());
        IObjectWrapper r0 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zze(r6, r0);
        r4.writeNoException();
        return true;
    L6:
        return false;
    }
}
