package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbvf extends zzbae implements zzbvg {
    public zzbvf() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    public static zzbvg zzI(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
        if ((r0 instanceof zzbvg) == false) goto L10;
        return (zzbvg) r0;
    L10:
        return new zzbve(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L18;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L8;
            case 13: goto L7;
            case 14: goto L6;
            case 15: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        int r6 = r3.readInt();
        String[] r7 = r3.createStringArray();
        int[] r0 = r3.createIntArray();
        zzbaf.zzc(r3);
        zzp(r6, r7, r0);
        goto L19
    L6:
        zzv();
        goto L19
    L7:
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzk(r8);
        goto L19
    L8:
        r3.readInt();
        r3.readInt();
        Intent r9 = (Intent) zzbaf.zza(r3, Intent.CREATOR);
        zzbaf.zzc(r3);
        goto L19
    L9:
        boolean r10 = zzH();
        r4.writeNoException();
        int r11 = zzbaf.zza;
        r4.writeInt(r10 ? 1 : 0);
        return true;
    L10:
        zzi();
        goto L19
    L11:
        zzx();
        goto L19
    L12:
        zzm();
        goto L19
    L13:
        zzu();
        goto L19
    L14:
        Bundle r12 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzs(r12);
        r4.writeNoException();
        zzbaf.zze(r4, r12);
        return true;
    L15:
        zzo();
        goto L19
    L16:
        zzr();
        goto L19
    L17:
        zzt();
        goto L19
    L18:
        Bundle r13 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzl(r13);
    L19:
        r4.writeNoException();
        return true;
    }
}
