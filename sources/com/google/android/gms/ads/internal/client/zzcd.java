package com.google.android.gms.ads.internal.client;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbmn;
import com.google.android.gms.internal.ads.zzbmo;
import com.google.android.gms.internal.ads.zzbre;
import com.google.android.gms.internal.ads.zzbrf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcd extends zzbae implements zzce {
    public zzcd() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r7, Parcel r8, Parcel r9, int r10) throws RemoteException {
        switch(r7) {
            case 1: goto L21;
            case 2: goto L20;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L18;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L11;
            case 13: goto L10;
            case 14: goto L9;
            case 15: goto L8;
            case 16: goto L7;
            case 17: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbrf r12 = zzbre.zzf(r8.readStrongBinder());
        int r0 = r8.readInt();
        zzbaf.zzc(r8);
        IInterface r13 = zzh(r11, r12, r0);
    L22:
        r9.writeNoException();
        zzbaf.zzf(r9, r13);
        return true;
    L7:
        IObjectWrapper r14 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbrf r15 = zzbre.zzf(r8.readStrongBinder());
        int r1 = r8.readInt();
        zzbmo r2 = zzbmn.zzc(r8.readStrongBinder());
        zzbaf.zzc(r8);
        r13 = zzk(r14, r15, r1, r2);
        goto L22
    L8:
        IObjectWrapper r16 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbrf r17 = zzbre.zzf(r8.readStrongBinder());
        int r3 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzl(r16, r17, r3);
        goto L22
    L9:
        IObjectWrapper r18 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbrf r19 = zzbre.zzf(r8.readStrongBinder());
        int r4 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzp(r18, r19, r4);
        goto L22
    L10:
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzq r6 = (zzq) zzbaf.zza(r8, zzq.CREATOR);
        String r20 = r8.readString();
        zzbrf r21 = zzbre.zzf(r8.readStrongBinder());
        int r22 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzc(r5, r6, r20, r21, r22);
        goto L22
    L11:
        IObjectWrapper r23 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        String r110 = r8.readString();
        zzbrf r24 = zzbre.zzf(r8.readStrongBinder());
        int r25 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzo(r23, r110, r24, r25);
        goto L22
    L12:
        IObjectWrapper r26 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        IObjectWrapper r111 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        IObjectWrapper r27 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbaf.zzc(r8);
        r13 = zzj(r26, r111, r27);
        goto L22
    L13:
        IObjectWrapper r28 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzq r112 = (zzq) zzbaf.zza(r8, zzq.CREATOR);
        String r29 = r8.readString();
        int r30 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzf(r28, r112, r29, r30);
        goto L22
    L14:
        IObjectWrapper r31 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        int r113 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzg(r31, r113);
        goto L22
    L15:
        IObjectWrapper r32 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbaf.zzc(r8);
        r13 = zzm(r32);
        goto L22
    L16:
        IObjectWrapper r33 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbrf r114 = zzbre.zzf(r8.readStrongBinder());
        int r34 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzn(r33, r114, r34);
        goto L22
    L17:
        IObjectWrapper r35 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        IObjectWrapper r115 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbaf.zzc(r8);
        r13 = zzi(r35, r115);
        goto L22
    L18:
        IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzbaf.zzc(r8);
        r9.writeNoException();
        zzbaf.zzf(r9, null);
        return true;
    L19:
        IObjectWrapper r36 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        String r116 = r8.readString();
        zzbrf r37 = zzbre.zzf(r8.readStrongBinder());
        int r38 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzb(r36, r116, r37, r38);
        goto L22
    L20:
        IObjectWrapper r39 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzq r40 = (zzq) zzbaf.zza(r8, zzq.CREATOR);
        String r41 = r8.readString();
        zzbrf r42 = zzbre.zzf(r8.readStrongBinder());
        int r43 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zze(r39, r40, r41, r42, r43);
        goto L22
    L21:
        IObjectWrapper r44 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        zzq r45 = (zzq) zzbaf.zza(r8, zzq.CREATOR);
        String r46 = r8.readString();
        zzbrf r47 = zzbre.zzf(r8.readStrongBinder());
        int r48 = r8.readInt();
        zzbaf.zzc(r8);
        r13 = zzd(r44, r45, r46, r47, r48);
        goto L22
    }
}
