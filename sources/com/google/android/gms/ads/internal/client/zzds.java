package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzds extends zzbae implements zzdt {
    public zzds() {
        super("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzi();
    L19:
        r4.writeNoException();
        return true;
    L5:
        if (r2 != 2) goto L7;
        zzh();
        goto L19
    L7:
        if (r2 != 3) goto L9;
        zzg();
        goto L19
    L9:
        if (r2 != 4) goto L11;
        zze();
        goto L19
    L11:
        if (r2 == 5) goto L14;
        return false;
    L14:
        boolean r6 = zzbaf.zzg(r3);
        zzbaf.zzc(r3);
        zzf(r6);
        goto L19
    }
}
