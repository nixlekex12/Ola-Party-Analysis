package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbsx extends zzbae implements zzbsy {
    public zzbsx() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzbru r6 = zzbrt.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzg(r6);
    L13:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        String r7 = r3.readString();
        zzbaf.zzc(r3);
        zze(r7);
        goto L13
    L7:
        if (r2 == 3) goto L10;
        return false;
    L10:
        com.google.android.gms.ads.internal.client.zze r8 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r3, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r3);
        zzf(r8);
        goto L13
    }
}
