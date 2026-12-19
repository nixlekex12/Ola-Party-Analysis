package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbfg extends zzbae implements zzbfh {
    public zzbfg() {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        String r6 = zzb();
    L20:
        r4.writeNoException();
        r4.writeString(r6);
    L21:
        return true;
    L5:
        if (r2 != 2) goto L7;
        r6 = zzc();
        goto L20
    L7:
        if (r2 != 3) goto L9;
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzd(r7);
    L17:
        r4.writeNoException();
        goto L21
    L9:
        if (r2 != 4) goto L11;
        zze();
        goto L17
    L11:
        if (r2 == 5) goto L14;
        return false;
    L14:
        zzf();
        goto L17
    }
}
