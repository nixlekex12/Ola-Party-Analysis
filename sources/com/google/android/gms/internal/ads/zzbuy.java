package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbuy extends zzbae implements zzbuz {
    public zzbuy() {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    public static zzbuz zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        if ((r0 instanceof zzbuz) == false) goto L10;
        return (zzbuz) r0;
    L10:
        return new zzbux(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        com.google.android.gms.ads.internal.offline.buffering.zza r7 = (com.google.android.gms.ads.internal.offline.buffering.zza) zzbaf.zza(r3, com.google.android.gms.ads.internal.offline.buffering.zza.CREATOR);
        zzbaf.zzc(r3);
        zzj(r6, r7);
    L11:
        r4.writeNoException();
        return true;
    L6:
        String[] r8 = r3.createStringArray();
        int[] r9 = r3.createIntArray();
        IObjectWrapper r0 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzf(r8, r9, r0);
        goto L11
    L7:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzg(r10);
        goto L11
    L8:
        zzh();
        goto L11
    L9:
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        String r12 = r3.readString();
        String r1 = r3.readString();
        zzbaf.zzc(r3);
        zzi(r11, r12, r1);
        goto L11
    L10:
        Intent r13 = (Intent) zzbaf.zza(r3, Intent.CREATOR);
        zzbaf.zzc(r3);
        zze(r13);
        goto L11
    }
}
