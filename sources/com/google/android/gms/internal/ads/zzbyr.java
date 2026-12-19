package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbyr extends zzbae implements zzbys {
    public zzbyr() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static zzbys zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        if ((r0 instanceof zzbys) == false) goto L10;
        return (zzbys) r0;
    L10:
        return new zzbyq(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Bundle r5 = (Bundle) zzbaf.zza(r2, Bundle.CREATOR);
        zzbaf.zzc(r2);
    L17:
        r3.writeNoException();
        return true;
    L6:
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzn(r6);
        goto L17
    L7:
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzh(r7);
        goto L17
    L8:
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        int r9 = r2.readInt();
        zzbaf.zzc(r2);
        zzg(r8, r9);
        goto L17
    L9:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zze(r10);
        goto L17
    L10:
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbyt r12 = (zzbyt) zzbaf.zza(r2, zzbyt.CREATOR);
        zzbaf.zzc(r2);
        zzm(r11, r12);
        goto L17
    L11:
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzf(r13);
        goto L17
    L12:
        IObjectWrapper r14 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzo(r14);
        goto L17
    L13:
        IObjectWrapper r15 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzj(r15);
        goto L17
    L14:
        IObjectWrapper r16 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzi(r16);
        goto L17
    L15:
        IObjectWrapper r17 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        int r18 = r2.readInt();
        zzbaf.zzc(r2);
        zzk(r17, r18);
        goto L17
    L16:
        IObjectWrapper r19 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzl(r19);
        goto L17
    }
}
