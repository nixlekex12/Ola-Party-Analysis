package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbrt extends zzbae implements zzbru {
    public zzbrt() {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    public static zzbru zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        if ((r0 instanceof zzbru) == false) goto L10;
        return (zzbru) r0;
    L10:
        return new zzbrs(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L31;
            case 5: goto L28;
            case 6: goto L27;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L24;
            case 10: goto L23;
            case 11: goto L22;
            case 12: goto L21;
            case 13: goto L20;
            case 14: goto L19;
            case 15: goto L18;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L14;
            case 19: goto L12;
            case 20: goto L11;
            case 21: goto L10;
            case 22: goto L9;
            case 23: goto L7;
            case 24: goto L6;
            case 25: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        float r6 = zzg();
    L8:
        r4.writeNoException();
        r4.writeFloat(r6);
        return true;
    L6:
        r6 = zzh();
        goto L8
    L7:
        r6 = zzf();
        goto L8
    L9:
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzz(r7);
    L13:
        r4.writeNoException();
        return true;
    L10:
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        IObjectWrapper r0 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzy(r8, r9, r0);
        goto L13
    L11:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzw(r10);
        goto L13
    L12:
        zzx();
        goto L13
    L14:
        int r11 = zzA();
    L16:
        r4.writeNoException();
        int r12 = zzbaf.zza;
        r4.writeInt(r11);
        return true;
    L15:
        r11 = zzB();
        goto L16
    L17:
        Bundle r13 = zzi();
        r4.writeNoException();
        zzbaf.zze(r4, r13);
        return true;
    L18:
        IInterface r14 = zzo();
    L29:
        r4.writeNoException();
    L30:
        zzbaf.zzf(r4, r14);
        return true;
    L19:
        r14 = zzn();
        goto L29
    L20:
        r14 = zzm();
        goto L29
    L21:
        r4.writeNoException();
        r14 = null;
        goto L30
    L22:
        r14 = zzj();
        goto L29
    L23:
        String r15 = zzt();
    L34:
        r4.writeNoException();
        r4.writeString(r15);
        return true;
    L24:
        r15 = zzu();
        goto L34
    L25:
        double r16 = zze();
        r4.writeNoException();
        r4.writeDouble(r16);
        return true;
    L26:
        r15 = zzp();
        goto L34
    L27:
        r15 = zzr();
        goto L34
    L28:
        r14 = zzl();
        goto L29
    L31:
        r15 = zzq();
        goto L34
    L32:
        List r17 = zzv();
        r4.writeNoException();
        r4.writeList(r17);
        return true;
    L33:
        r15 = zzs();
        goto L34
    }
}
