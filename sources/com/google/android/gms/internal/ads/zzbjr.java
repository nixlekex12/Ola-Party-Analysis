package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbjr extends zzbae implements zzbjs {
    public zzbjr() {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 2: goto L47;
            case 3: goto L45;
            case 4: goto L44;
            case 5: goto L42;
            case 6: goto L41;
            case 7: goto L40;
            case 8: goto L39;
            case 9: goto L38;
            case 10: goto L37;
            case 11: goto L36;
            case 12: goto L35;
            case 13: goto L33;
            case 14: goto L32;
            case 15: goto L31;
            case 16: goto L29;
            case 17: goto L28;
            case 18: goto L27;
            case 19: goto L26;
            case 20: goto L25;
            case 21: goto L17;
            case 22: goto L16;
            case 23: goto L15;
            case 24: goto L13;
            case 25: goto L12;
            case 26: goto L11;
            case 27: goto L10;
            case 28: goto L9;
            case 29: goto L8;
            case 30: goto L7;
            case 31: goto L6;
            case 32: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        com.google.android.gms.ads.internal.client.zzdg r6 = com.google.android.gms.ads.internal.client.zzdf.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzE(r6);
    L34:
        r4.writeNoException();
        return true;
    L6:
        IInterface r7 = zzg();
    L43:
        r4.writeNoException();
        zzbaf.zzf(r4, r7);
        return true;
    L7:
        boolean r8 = zzG();
    L14:
        r4.writeNoException();
        int r9 = zzbaf.zza;
        int r10 = r8;
    L30:
        r4.writeInt(r10);
        return true;
    L8:
        r7 = zzj();
        goto L43
    L9:
        zzA();
        goto L34
    L10:
        zzC();
        goto L34
    L11:
        com.google.android.gms.ads.internal.client.zzcs r11 = com.google.android.gms.ads.internal.client.zzcr.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzD(r11);
        goto L34
    L12:
        com.google.android.gms.ads.internal.client.zzcw r12 = com.google.android.gms.ads.internal.client.zzcv.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzy(r12);
        goto L34
    L13:
        r8 = zzH();
        goto L14
    L15:
        List r13 = zzv();
    L46:
        r4.writeNoException();
        r4.writeList(r13);
        return true;
    L16:
        zzw();
        goto L34
    L17:
        IBinder r14 = r3.readStrongBinder();
        if (r14 != null) goto L20;
        zzbjp r15 = null;
    L24:
        zzbaf.zzc(r3);
        zzF(r15);
        goto L34
    L20:
        IInterface r16 = r14.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
        if ((r16 instanceof zzbjp) == false) goto L23;
        r15 = (zzbjp) r16;
        goto L24
    L23:
        r15 = new zzbjn(r14);
        goto L24
    L25:
        Bundle r17 = zzf();
        r4.writeNoException();
        zzbaf.zze(r4, r17);
        return true;
    L26:
        r7 = zzl();
        goto L43
    L27:
        r7 = zzm();
        goto L43
    L28:
        Bundle r18 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzB(r18);
        goto L34
    L29:
        Bundle r19 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        boolean r20 = zzI(r19);
        r4.writeNoException();
        r10 = r20;
        goto L30
    L31:
        Bundle r21 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzz(r21);
        goto L34
    L32:
        r7 = zzi();
        goto L43
    L33:
        zzx();
        goto L34
    L35:
        String r22 = zzr();
    L48:
        r4.writeNoException();
        r4.writeString(r22);
        return true;
    L36:
        r7 = zzh();
        goto L43
    L37:
        r22 = zzs();
        goto L48
    L38:
        r22 = zzt();
        goto L48
    L39:
        double r23 = zze();
        r4.writeNoException();
        r4.writeDouble(r23);
        return true;
    L40:
        r22 = zzn();
        goto L48
    L41:
        r22 = zzp();
        goto L48
    L42:
        r7 = zzk();
        goto L43
    L44:
        r22 = zzo();
        goto L48
    L45:
        r13 = zzu();
        goto L46
    L47:
        r22 = zzq();
        goto L48
    }
}
