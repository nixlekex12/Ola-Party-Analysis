package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbhy extends zzbae implements zzbhz {
    public zzbhy() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    public static zzbhz zzdA(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
        if ((r0 instanceof zzbhz) == false) goto L10;
        return (zzbhz) r0;
    L10:
        return new zzbhx(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L6;
            case 9: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        IObjectWrapper r6 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzdy(r6);
    L21:
        r4.writeNoException();
        return true;
    L6:
        IBinder r7 = r3.readStrongBinder();
        if (r7 != null) goto L9;
        zzbhs r8 = null;
    L13:
        zzbaf.zzc(r3);
        zzdx(r8);
        goto L21
    L9:
        IInterface r9 = r7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        if ((r9 instanceof zzbhs) == false) goto L12;
        r8 = (zzbhs) r9;
        goto L13
    L12:
        r8 = new zzbhq(r7);
        goto L13
    L14:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzd(r10);
        goto L21
    L15:
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzdw(r11);
        goto L21
    L16:
        IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.readInt();
        zzbaf.zzc(r3);
        goto L21
    L17:
        zzc();
        goto L21
    L18:
        IObjectWrapper r12 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzdz(r12);
        goto L21
    L19:
        String r13 = r3.readString();
        zzbaf.zzc(r3);
        IObjectWrapper r14 = zzb(r13);
        r4.writeNoException();
        zzbaf.zzf(r4, r14);
        return true;
    L20:
        String r15 = r3.readString();
        IObjectWrapper r16 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzdv(r15, r16);
        goto L21
    }
}
