package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbyj extends zzbae implements zzbyk {
    public zzbyj() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        zzbyo r7 = (zzbyo) zzbaf.zza(r4, zzbyo.CREATOR);
        zzbaf.zzc(r4);
        zzg(r7);
    L49:
        r5.writeNoException();
    L50:
        return true;
    L5:
        if (r3 == 2) goto L47;
        zzbyn r1 = null;
        zzbyi r2 = null;
        if (r3 != 3) goto L9;
        IBinder r8 = r4.readStrongBinder();
        if (r8 == null) goto L46;
        IInterface r0 = r8.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
        if ((r0 instanceof zzbyn) == false) goto L45;
        r1 = (zzbyn) r0;
        goto L46
    L45:
        r1 = new zzbyl(r8);
    L46:
        zzbaf.zzc(r4);
        zzo(r1);
        goto L49
    L9:
        if (r3 == 34) goto L38;
        switch(r3) {
            case 5: goto L36;
            case 6: goto L35;
            case 7: goto L34;
            case 8: goto L33;
            case 9: goto L32;
            case 10: goto L31;
            case 11: goto L30;
            case 12: goto L29;
            case 13: goto L28;
            case 14: goto L27;
            case 15: goto L26;
            case 16: goto L18;
            case 17: goto L17;
            case 18: goto L16;
            case 19: goto L15;
            case 20: goto L14;
            case 21: goto L13;
            default: goto L11;
        };
    L11:
        return false;
    L13:
        com.google.android.gms.ads.internal.client.zzdn r9 = zzc();
        r5.writeNoException();
        zzbaf.zzf(r5, r9);
        goto L50
    L14:
        int r10 = zzt();
    L37:
        r5.writeNoException();
        int r11 = zzbaf.zza;
        r5.writeInt(r10);
        goto L50
    L15:
        String r12 = r4.readString();
        zzbaf.zzc(r4);
        zzm(r12);
        goto L49
    L16:
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzr(r13);
        goto L49
    L17:
        r4.readString();
        zzbaf.zzc(r4);
        goto L49
    L18:
        IBinder r14 = r4.readStrongBinder();
        if (r14 == null) goto L25;
        IInterface r15 = r14.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
        if ((r15 instanceof zzbyi) == false) goto L24;
        r2 = (zzbyi) r15;
        goto L25
    L24:
        r2 = new zzbyi(r14);
    L25:
        zzbaf.zzc(r4);
        zzu(r2);
        goto L49
    L26:
        Bundle r16 = zzb();
        r5.writeNoException();
        zzbaf.zze(r5, r16);
        goto L50
    L27:
        com.google.android.gms.ads.internal.client.zzby r17 = com.google.android.gms.ads.internal.client.zzbx.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzl(r17);
        goto L49
    L28:
        String r18 = r4.readString();
        zzbaf.zzc(r4);
        zzp(r18);
        goto L49
    L29:
        String r19 = zzd();
        r5.writeNoException();
        r5.writeString(r19);
        goto L50
    L30:
        IObjectWrapper r20 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzf(r20);
        goto L49
    L31:
        IObjectWrapper r21 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzk(r21);
        goto L49
    L32:
        IObjectWrapper r22 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzi(r22);
        goto L49
    L33:
        zze();
        goto L49
    L34:
        zzj();
        goto L49
    L35:
        zzh();
        goto L49
    L36:
        r10 = zzs();
        goto L37
    L38:
        boolean r23 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzn(r23);
        goto L49
    L47:
        zzq();
        goto L49
    }
}
