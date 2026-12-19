package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzen extends com.google.android.gms.internal.measurement.zzbn implements zzeo {
    public zzen() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    protected final boolean zza(int r7, Parcel r8, Parcel r9, int r10) throws RemoteException {
        switch(r7) {
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L3;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L17;
            case 8: goto L3;
            case 9: goto L16;
            case 10: goto L15;
            case 11: goto L14;
            case 12: goto L13;
            case 13: goto L12;
            case 14: goto L11;
            case 15: goto L10;
            case 16: goto L9;
            case 17: goto L8;
            case 18: goto L7;
            case 19: goto L6;
            case 20: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zzp r11 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzp(r11);
    L24:
        r9.writeNoException();
        return true;
    L6:
        Bundle r12 = (Bundle) com.google.android.gms.internal.measurement.zzbo.zza(r8, Bundle.CREATOR);
        zzp r13 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzr(r12, r13);
        goto L24
    L7:
        zzp r14 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzm(r14);
        goto L24
    L8:
        String r15 = r8.readString();
        String r16 = r8.readString();
        String r0 = r8.readString();
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        List r17 = zzg(r15, r16, r0);
    L18:
        r9.writeNoException();
        r9.writeTypedList(r17);
        return true;
    L9:
        String r18 = r8.readString();
        String r19 = r8.readString();
        zzp r1 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        r17 = zzf(r18, r19, r1);
        goto L18
    L10:
        String r20 = r8.readString();
        String r110 = r8.readString();
        String r2 = r8.readString();
        boolean r3 = com.google.android.gms.internal.measurement.zzbo.zzg(r8);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        r17 = zzi(r20, r110, r2, r3);
        goto L18
    L11:
        String r21 = r8.readString();
        String r111 = r8.readString();
        boolean r4 = com.google.android.gms.internal.measurement.zzbo.zzg(r8);
        zzp r5 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        r17 = zzh(r21, r111, r4, r5);
        goto L18
    L12:
        zzab r22 = (zzab) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzab.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzo(r22);
        goto L24
    L13:
        zzab r23 = (zzab) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzab.CREATOR);
        zzp r112 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzn(r23, r112);
        goto L24
    L14:
        zzp r24 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        String r25 = zzd(r24);
        r9.writeNoException();
        r9.writeString(r25);
        return true;
    L15:
        long r6 = r8.readLong();
        String r26 = r8.readString();
        String r27 = r8.readString();
        String r28 = r8.readString();
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzq(r6, r26, r27, r28);
        goto L24
    L16:
        zzav r29 = (zzav) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzav.CREATOR);
        String r113 = r8.readString();
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        byte[] r30 = zzu(r29, r113);
        r9.writeNoException();
        r9.writeByteArray(r30);
        return true;
    L17:
        zzp r31 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        boolean r114 = com.google.android.gms.internal.measurement.zzbo.zzg(r8);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        r17 = zze(r31, r114);
        goto L18
    L19:
        zzp r32 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzs(r32);
        goto L24
    L20:
        zzav r33 = (zzav) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzav.CREATOR);
        String r115 = r8.readString();
        String r34 = r8.readString();
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzl(r33, r115, r34);
        goto L24
    L21:
        zzp r35 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzj(r35);
        goto L24
    L22:
        zzll r36 = (zzll) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzll.CREATOR);
        zzp r116 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzt(r36, r116);
        goto L24
    L23:
        zzav r37 = (zzav) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzav.CREATOR);
        zzp r117 = (zzp) com.google.android.gms.internal.measurement.zzbo.zza(r8, zzp.CREATOR);
        com.google.android.gms.internal.measurement.zzbo.zzc(r8);
        zzk(r37, r117);
        goto L24
    }
}
