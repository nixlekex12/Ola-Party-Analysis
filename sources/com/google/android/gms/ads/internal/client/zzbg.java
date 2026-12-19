package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbg extends zzbae implements zzbh {
    public zzbg() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L13;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zzk();
        goto L13
    L6:
        zze r5 = (zze) zzbaf.zza(r2, zze.CREATOR);
        zzbaf.zzc(r2);
        zzf(r5);
        goto L13
    L7:
        zzg();
        goto L13
    L8:
        zzc();
        goto L13
    L9:
        zzj();
        goto L13
    L10:
        zzi();
        goto L13
    L11:
        int r6 = r2.readInt();
        zzbaf.zzc(r2);
        zze(r6);
        goto L13
    L12:
        zzd();
    L13:
        r3.writeNoException();
        return true;
    }
}
