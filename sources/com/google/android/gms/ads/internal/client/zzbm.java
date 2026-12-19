package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbm extends zzbae implements zzbn {
    public zzbm() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        zzl r6 = (zzl) zzbaf.zza(r3, zzl.CREATOR);
        zzbaf.zzc(r3);
        zzg(r6);
    L20:
        r4.writeNoException();
    L21:
        return true;
    L5:
        if (r2 != 2) goto L7;
        String r7 = zze();
    L18:
        r4.writeNoException();
        r4.writeString(r7);
        goto L21
    L7:
        if (r2 != 3) goto L9;
        boolean r8 = zzi();
        r4.writeNoException();
        int r9 = zzbaf.zza;
        r4.writeInt(r8 ? 1 : 0);
        goto L21
    L9:
        if (r2 != 4) goto L11;
        r7 = zzf();
        goto L18
    L11:
        if (r2 == 5) goto L14;
        return false;
    L14:
        zzl r10 = (zzl) zzbaf.zza(r3, zzl.CREATOR);
        int r0 = r3.readInt();
        zzbaf.zzc(r3);
        zzh(r10, r0);
        goto L20
    }
}
