package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbio extends zzbae implements zzbip {
    public zzbio() {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    public static zzbip zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        if ((r0 instanceof zzbip) == false) goto L10;
        return (zzbip) r0;
    L10:
        return new zzbin(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L27;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L18;
            case 8: goto L17;
            case 9: goto L16;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L10;
            case 13: goto L9;
            case 14: goto L8;
            case 15: goto L7;
            case 16: goto L6;
            case 17: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        boolean r6 = zzr(r5);
    L14:
        r3.writeNoException();
        int r7 = r6;
    L15:
        r3.writeInt(r7);
        return true;
    L6:
        IInterface r8 = zzf();
    L25:
        r3.writeNoException();
    L26:
        zzbaf.zzf(r3, r8);
        return true;
    L7:
        zzm();
    L21:
        r3.writeNoException();
        return true;
    L8:
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        zzp(r9);
        goto L21
    L9:
        boolean r10 = zzt();
    L11:
        r3.writeNoException();
        int r11 = zzbaf.zza;
        r7 = r10;
        goto L15
    L10:
        r10 = zzq();
        goto L11
    L12:
        r3.writeNoException();
        r8 = null;
        goto L26
    L13:
        IObjectWrapper r12 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        zzbaf.zzc(r2);
        r6 = zzs(r12);
        goto L14
    L16:
        r8 = zzh();
        goto L25
    L17:
        zzl();
        goto L21
    L18:
        r8 = zze();
        goto L25
    L19:
        zzo();
        goto L21
    L20:
        String r13 = r2.readString();
        zzbaf.zzc(r2);
        zzn(r13);
        goto L21
    L22:
        String r14 = zzi();
    L28:
        r3.writeNoException();
        r3.writeString(r14);
        return true;
    L23:
        List<String> r15 = zzk();
        r3.writeNoException();
        r3.writeStringList(r15);
        return true;
    L24:
        String r16 = r2.readString();
        zzbaf.zzc(r2);
        r8 = zzg(r16);
        goto L25
    L27:
        String r17 = r2.readString();
        zzbaf.zzc(r2);
        r14 = zzj(r17);
        goto L28
    }
}
