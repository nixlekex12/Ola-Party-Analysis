package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbji extends zzbae implements zzbjj {
    public zzbji() {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
    }

    public static zzbjj zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        if ((r0 instanceof zzbjj) == false) goto L10;
        return (zzbjj) r0;
    L10:
        return new zzbjh(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L13;
        IBinder r7 = r4.readStrongBinder();
        if (r7 != null) goto L7;
        zzbjs r8 = null;
    L11:
        zzbaf.zzc(r4);
        zze(r8);
        r5.writeNoException();
        return true;
    L7:
        IInterface r0 = r7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        if ((r0 instanceof zzbjs) == false) goto L10;
        r8 = (zzbjs) r0;
        goto L11
    L10:
        r8 = new zzbjq(r7);
        goto L11
    L13:
        return false;
    }
}
