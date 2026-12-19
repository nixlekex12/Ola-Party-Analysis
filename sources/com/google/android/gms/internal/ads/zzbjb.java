package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbjb extends zzbae implements zzbjc {
    public zzbjb() {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    public static zzbjc zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
        if ((r0 instanceof zzbjc) == false) goto L10;
        return (zzbjc) r0;
    L10:
        return new zzbja(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L13;
        IBinder r7 = r4.readStrongBinder();
        if (r7 != null) goto L7;
        zzbip r8 = null;
    L11:
        zzbaf.zzc(r4);
        zze(r8);
        r5.writeNoException();
        return true;
    L7:
        IInterface r0 = r7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        if ((r0 instanceof zzbip) == false) goto L10;
        r8 = (zzbip) r0;
        goto L11
    L10:
        r8 = new zzbin(r7);
        goto L11
    L13:
        return false;
    }
}
