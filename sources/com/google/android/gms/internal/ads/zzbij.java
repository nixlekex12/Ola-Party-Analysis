package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbij extends zzbae implements zzbik {
    public zzbij() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L18;
            case 8: goto L17;
            case 9: goto L16;
            case 10: goto L15;
            case 11: goto L14;
            case 12: goto L12;
            case 13: goto L11;
            case 14: goto L10;
            case 15: goto L9;
            case 16: goto L8;
            case 17: goto L7;
            case 18: goto L6;
            case 19: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        String r5 = zzl();
    L23:
        r3.writeNoException();
        r3.writeString(r5);
        return true;
    L6:
        IInterface r6 = zzg();
    L25:
        r3.writeNoException();
        zzbaf.zzf(r3, r6);
        return true;
    L7:
        r6 = zze();
        goto L25
    L8:
        Bundle r7 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
        zzbaf.zzc(r2);
        zzr(r7);
    L13:
        r3.writeNoException();
        return true;
    L9:
        Bundle r8 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
        zzbaf.zzc(r2);
        boolean r9 = zzs(r8);
        r3.writeNoException();
        r3.writeInt(r9 ? 1 : 0);
        return true;
    L10:
        Bundle r10 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
        zzbaf.zzc(r2);
        zzq(r10);
        goto L13
    L11:
        r6 = zzd();
        goto L25
    L12:
        zzp();
        goto L13
    L14:
        Bundle r11 = zzc();
        r3.writeNoException();
        zzbaf.zze(r3, r11);
        return true;
    L15:
        r5 = zzm();
        goto L23
    L16:
        r5 = zzn();
        goto L23
    L17:
        double r12 = zzb();
        r3.writeNoException();
        r3.writeDouble(r12);
        return true;
    L18:
        r5 = zzj();
        goto L23
    L19:
        r6 = zzf();
        goto L25
    L20:
        r5 = zzi();
        goto L23
    L21:
        List r13 = zzo();
        r3.writeNoException();
        r3.writeList(r13);
        return true;
    L22:
        r5 = zzk();
        goto L23
    L24:
        r6 = zzh();
        goto L25
    }
}
