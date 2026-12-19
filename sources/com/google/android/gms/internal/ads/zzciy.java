package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzciy extends zzbae implements zzciz {
    public zzciy() {
        super("com.google.android.gms.ads.measurement.IAppMeasurementProxy");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L18;
            case 8: goto L17;
            case 9: goto L16;
            case 10: goto L14;
            case 11: goto L13;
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
        Bundle r6 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzr(r6);
    L25:
        r4.writeNoException();
        return true;
    L6:
        String r7 = zze();
    L15:
        r4.writeNoException();
        r4.writeString(r7);
        return true;
    L7:
        r7 = zzg();
        goto L15
    L8:
        r7 = zzh();
        goto L15
    L9:
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        String r9 = r3.readString();
        String r0 = r3.readString();
        zzbaf.zzc(r3);
        zzs(r8, r9, r0);
        goto L25
    L10:
        String r10 = r3.readString();
        zzbaf.zzc(r3);
        zzn(r10);
        goto L25
    L11:
        String r11 = r3.readString();
        zzbaf.zzc(r3);
        zzl(r11);
        goto L25
    L12:
        long r12 = zzc();
        r4.writeNoException();
        r4.writeLong(r12);
        return true;
    L13:
        r7 = zzi();
        goto L15
    L14:
        r7 = zzf();
        goto L15
    L16:
        String r13 = r3.readString();
        String r14 = r3.readString();
        zzbaf.zzc(r3);
        List r15 = zzj(r13, r14);
        r4.writeNoException();
        r4.writeList(r15);
        return true;
    L17:
        String r16 = r3.readString();
        String r17 = r3.readString();
        Bundle r1 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzm(r16, r17, r1);
        goto L25
    L18:
        Bundle r18 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzq(r18);
        goto L25
    L19:
        String r19 = r3.readString();
        zzbaf.zzc(r3);
        int r20 = zzb(r19);
        r4.writeNoException();
        r4.writeInt(r20);
        return true;
    L20:
        String r21 = r3.readString();
        String r22 = r3.readString();
        boolean r23 = zzbaf.zzg(r3);
        zzbaf.zzc(r3);
        Map r24 = zzk(r21, r22, r23);
        r4.writeNoException();
        r4.writeMap(r24);
        return true;
    L21:
        String r25 = r3.readString();
        String r26 = r3.readString();
        IObjectWrapper r27 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzt(r25, r26, r27);
        goto L25
    L22:
        String r28 = r3.readString();
        String r29 = r3.readString();
        Bundle r30 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzo(r28, r29, r30);
        goto L25
    L23:
        Bundle r31 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        Bundle r32 = zzd(r31);
        r4.writeNoException();
        zzbaf.zze(r4, r32);
        return true;
    L24:
        Bundle r33 = (Bundle) zzbaf.zza(r3, Bundle.CREATOR);
        zzbaf.zzc(r3);
        zzp(r33);
        goto L25
    }
}
