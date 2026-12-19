package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcbf extends zzbae implements zzcbg {
    public zzcbf() {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    public static zzcbg zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        if ((r0 instanceof zzcbg) == false) goto L10;
        return (zzcbg) r0;
    L10:
        return new zzcbe(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
        zzcbd r8 = null;
        switch(r4) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        String r0 = r5.readString();
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbaf.zzc(r5);
        IObjectWrapper r11 = zze(r9, r10, r0, r1);
        r6.writeNoException();
        zzbaf.zzf(r6, r11);
        return true;
    L7:
        ArrayList r12 = r5.createTypedArrayList(Uri.CREATOR);
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbvv r2 = zzbvu.zzb(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzh(r12, r13, r2);
    L16:
        r6.writeNoException();
        return true;
    L8:
        ArrayList r14 = r5.createTypedArrayList(Uri.CREATOR);
        IObjectWrapper r15 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbvv r3 = zzbvu.zzb(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzi(r14, r15, r3);
        goto L16
    L9:
        IObjectWrapper r16 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzj(r16);
        goto L16
    L10:
        zzbwe r17 = (zzbwe) zzbaf.zza(r5, zzbwe.CREATOR);
        zzbaf.zzc(r5);
        zzg(r17);
        goto L16
    L11:
        ArrayList r18 = r5.createTypedArrayList(Uri.CREATOR);
        IObjectWrapper r19 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbvv r20 = zzbvu.zzb(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzl(r18, r19, r20);
        goto L16
    L12:
        ArrayList r21 = r5.createTypedArrayList(Uri.CREATOR);
        IObjectWrapper r22 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbvv r23 = zzbvu.zzb(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzm(r21, r22, r23);
        goto L16
    L13:
        IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
    L14:
        IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbaf.zzc(r5);
        r6.writeNoException();
        zzbaf.zzf(r6, null);
        return true;
    L15:
        IObjectWrapper r24 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzbaf.zzc(r5);
        zzk(r24);
        goto L16
    L17:
        IObjectWrapper r25 = IObjectWrapper.Stub.asInterface(r5.readStrongBinder());
        zzcbk r26 = (zzcbk) zzbaf.zza(r5, zzcbk.CREATOR);
        IBinder r27 = r5.readStrongBinder();
        if (r27 == null) goto L24;
        IInterface r28 = r27.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
        if ((r28 instanceof zzcbd) == false) goto L23;
        r8 = (zzcbd) r28;
        goto L24
    L23:
        r8 = new zzcbb(r27);
    L24:
        zzbaf.zzc(r5);
        zzf(r25, r26, r8);
        goto L16
    }
}
