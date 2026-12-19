package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbsr extends zzbae implements zzbss {
    public zzbsr() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzg(r6);
    L16:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        String r7 = r3.readString();
        zzbaf.zzc(r3);
        zze(r7);
        goto L16
    L7:
        if (r2 != 3) goto L9;
        com.google.android.gms.ads.internal.client.zze r8 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r3, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r3);
        zzf(r8);
        goto L16
    L9:
        if (r2 == 4) goto L12;
        return false;
    L12:
        zzbro r9 = zzbrn.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzh(r9);
        goto L16
    }
}
