package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzch extends zzbae implements zzci {
    public zzch() {
        super("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L5;
        zze r5 = (zze) zzbaf.zza(r2, zze.CREATOR);
        zzbaf.zzc(r2);
        zzd(r5);
    L19:
        r3.writeNoException();
        return true;
    L5:
        if (r1 != 2) goto L7;
        zzf();
        goto L19
    L7:
        if (r1 != 3) goto L9;
        zzc();
        goto L19
    L9:
        if (r1 != 4) goto L11;
        zze();
        goto L19
    L11:
        if (r1 == 5) goto L14;
        return false;
    L14:
        zzb();
        goto L19
    }
}
