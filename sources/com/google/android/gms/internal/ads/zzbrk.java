package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbrk extends zzbae implements zzbrl {
    public zzbrk() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static zzbrl zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r0 instanceof zzbrl) == false) goto L10;
        return (zzbrl) r0;
    L10:
        return new zzbrj(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L31;
            case 5: goto L30;
            case 6: goto L29;
            case 7: goto L23;
            case 8: goto L22;
            case 9: goto L21;
            case 10: goto L18;
            case 11: goto L17;
            case 12: goto L19;
            case 13: goto L16;
            case 14: goto L15;
            case 15: goto L14;
            case 16: goto L13;
            case 17: goto L12;
            case 18: goto L11;
            case 19: goto L10;
            case 20: goto L9;
            case 21: goto L8;
            case 22: goto L7;
            case 23: goto L6;
            case 24: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        com.google.android.gms.ads.internal.client.zze r5 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r2, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r2);
        zzk(r5);
    L35:
        r3.writeNoException();
        return true;
    L6:
        com.google.android.gms.ads.internal.client.zze r6 = (com.google.android.gms.ads.internal.client.zze) zzbaf.zza(r2, com.google.android.gms.ads.internal.client.zze.CREATOR);
        zzbaf.zzc(r2);
        zzh(r6);
        goto L35
    L7:
        int r7 = r2.readInt();
        String r8 = r2.readString();
        zzbaf.zzc(r2);
        zzi(r7, r8);
        goto L35
    L8:
        String r9 = r2.readString();
        zzbaf.zzc(r2);
        zzl(r9);
        goto L35
    L9:
        zzx();
        goto L35
    L10:
        Bundle r10 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
    L20:
        zzbaf.zzc(r2);
        goto L35
    L11:
        zzu();
        goto L35
    L12:
        int r11 = r2.readInt();
        zzbaf.zzc(r2);
        zzj(r11);
        goto L35
    L13:
        zzbyx r12 = zzbyw.zzb(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzt(r12);
        goto L35
    L14:
        zzw();
        goto L35
    L15:
        zzbyt r13 = (zzbyt) zzbaf.zza(r2, zzbyt.CREATOR);
        zzbaf.zzc(r2);
        zzs(r13);
        goto L35
    L16:
        zzy();
        goto L35
    L17:
        zzv();
        goto L35
    L18:
        zzbio.zzb(r2.readStrongBinder());
    L19:
        r2.readString();
        goto L20
    L21:
        String r14 = r2.readString();
        String r15 = r2.readString();
        zzbaf.zzc(r2);
        zzq(r14, r15);
        goto L35
    L22:
        zzm();
        goto L35
    L23:
        IBinder r16 = r2.readStrongBinder();
        if (r16 == null) goto L20;
        IInterface r17 = r16.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
        if ((r17 instanceof zzbrp) == false) goto L20;
        zzbrp r18 = (zzbrp) r17;
        goto L20
    L29:
        zzo();
        goto L35
    L30:
        zzp();
        goto L35
    L31:
        zzn();
        goto L35
    L32:
        int r19 = r2.readInt();
        zzbaf.zzc(r2);
        zzg(r19);
        goto L35
    L33:
        zzf();
        goto L35
    L34:
        zze();
        goto L35
    }
}
