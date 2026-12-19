package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbyz extends zzbae implements zzbza {
    public zzbyz() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzbza zzq(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        if ((r0 instanceof zzbza) == false) goto L10;
        return (zzbza) r0;
    L10:
        return new zzbyy(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        zzbzh r0 = null;
        zzbzh r1 = null;
        zzbzi r2 = null;
        zzbzd r7 = null;
        switch(r3) {
            case 1: goto L43;
            case 2: goto L35;
            case 3: goto L34;
            case 4: goto L33;
            case 5: goto L31;
            case 6: goto L23;
            case 7: goto L22;
            case 8: goto L21;
            case 9: goto L20;
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L16;
            case 13: goto L15;
            case 14: goto L7;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        boolean r8 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzh(r8);
    L32:
        r5.writeNoException();
        return true;
    L7:
        com.google.android.gms.ads.internal.client.zzl r9 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r4, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IBinder r10 = r4.readStrongBinder();
        if (r10 == null) goto L14;
        IInterface r11 = r10.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
        if ((r11 instanceof zzbzh) == false) goto L13;
        r1 = (zzbzh) r11;
        goto L14
    L13:
        r1 = new zzbzf(r10);
    L14:
        zzbaf.zzc(r4);
        zzg(r9, r1);
        goto L32
    L15:
        com.google.android.gms.ads.internal.client.zzdg r12 = com.google.android.gms.ads.internal.client.zzdf.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzj(r12);
        goto L32
    L16:
        IInterface r13 = zzc();
    L18:
        r5.writeNoException();
        zzbaf.zzf(r5, r13);
        return true;
    L17:
        r13 = zzd();
        goto L18
    L19:
        IObjectWrapper r14 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        boolean r15 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzn(r14, r15);
        goto L32
    L20:
        Bundle r16 = zzb();
        r5.writeNoException();
        zzbaf.zze(r5, r16);
        return true;
    L21:
        com.google.android.gms.ads.internal.client.zzdd r17 = com.google.android.gms.ads.internal.client.zzdc.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzi(r17);
        goto L32
    L22:
        zzbzo r18 = (zzbzo) zzbaf.zza(r4, zzbzo.CREATOR);
        zzbaf.zzc(r4);
        zzl(r18);
        goto L32
    L23:
        IBinder r19 = r4.readStrongBinder();
        if (r19 == null) goto L30;
        IInterface r20 = r19.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
        if ((r20 instanceof zzbzi) == false) goto L29;
        r2 = (zzbzi) r20;
        goto L30
    L29:
        r2 = new zzbzi(r19);
    L30:
        zzbaf.zzc(r4);
        zzp(r2);
        goto L32
    L31:
        IObjectWrapper r21 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzm(r21);
        goto L32
    L33:
        String r22 = zze();
        r5.writeNoException();
        r5.writeString(r22);
        return true;
    L34:
        boolean r23 = zzo();
        r5.writeNoException();
        int r24 = zzbaf.zza;
        r5.writeInt(r23 ? 1 : 0);
        return true;
    L35:
        IBinder r25 = r4.readStrongBinder();
        if (r25 == null) goto L42;
        IInterface r26 = r25.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
        if ((r26 instanceof zzbzd) == false) goto L41;
        r7 = (zzbzd) r26;
        goto L42
    L41:
        r7 = new zzbzb(r25);
    L42:
        zzbaf.zzc(r4);
        zzk(r7);
        goto L32
    L43:
        com.google.android.gms.ads.internal.client.zzl r27 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r4, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IBinder r28 = r4.readStrongBinder();
        if (r28 == null) goto L50;
        IInterface r29 = r28.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
        if ((r29 instanceof zzbzh) == false) goto L49;
        r0 = (zzbzh) r29;
        goto L50
    L49:
        r0 = new zzbzf(r28);
    L50:
        zzbaf.zzc(r4);
        zzf(r27, r0);
        goto L32
    }
}
