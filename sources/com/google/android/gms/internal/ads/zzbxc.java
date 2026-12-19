package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbxc extends zzbae implements zzbxd {
    public zzbxc() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
        zzbxn r0 = null;
        if (r4 != 1) goto L5;
        zzbws r8 = (zzbws) zzbaf.zza(r5, zzbws.CREATOR);
        zzbaf.zzc(r5);
        r6.writeNoException();
        zzbaf.zze(r6, null);
    L57:
        return true;
    L5:
        if (r4 != 2) goto L7;
        zzbws r9 = (zzbws) zzbaf.zza(r5, zzbws.CREATOR);
        IBinder r10 = r5.readStrongBinder();
        if (r10 == null) goto L54;
        IInterface r11 = r10.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
        if ((r11 instanceof zzbxe) == false) goto L54;
        zzbxe r12 = (zzbxe) r11;
    L54:
        zzbaf.zzc(r5);
    L55:
        r6.writeNoException();
        goto L57
    L7:
        if (r4 != 4) goto L9;
        zzbxu r13 = (zzbxu) zzbaf.zza(r5, zzbxu.CREATOR);
        IBinder r1 = r5.readStrongBinder();
        if (r1 == null) goto L47;
        IInterface r2 = r1.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
        if ((r2 instanceof zzbxn) == false) goto L46;
        r0 = (zzbxn) r2;
        goto L47
    L46:
        r0 = new zzbxl(r1);
    L47:
        zzbaf.zzc(r5);
        zzg(r13, r0);
        goto L55
    L9:
        if (r4 != 5) goto L11;
        zzbxu r14 = (zzbxu) zzbaf.zza(r5, zzbxu.CREATOR);
        IBinder r3 = r5.readStrongBinder();
        if (r3 == null) goto L39;
        IInterface r15 = r3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
        if ((r15 instanceof zzbxn) == false) goto L38;
        r0 = (zzbxn) r15;
        goto L39
    L38:
        r0 = new zzbxl(r3);
    L39:
        zzbaf.zzc(r5);
        zzf(r14, r0);
        goto L55
    L11:
        if (r4 != 6) goto L13;
        zzbxu r16 = (zzbxu) zzbaf.zza(r5, zzbxu.CREATOR);
        IBinder r17 = r5.readStrongBinder();
        if (r17 == null) goto L31;
        IInterface r18 = r17.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
        if ((r18 instanceof zzbxn) == false) goto L30;
        r0 = (zzbxn) r18;
        goto L31
    L30:
        r0 = new zzbxl(r17);
    L31:
        zzbaf.zzc(r5);
        zze(r16, r0);
        goto L55
    L13:
        if (r4 == 7) goto L16;
        return false;
    L16:
        String r19 = r5.readString();
        IBinder r20 = r5.readStrongBinder();
        if (r20 == null) goto L23;
        IInterface r21 = r20.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
        if ((r21 instanceof zzbxn) == false) goto L22;
        r0 = (zzbxn) r21;
        goto L23
    L22:
        r0 = new zzbxl(r20);
    L23:
        zzbaf.zzc(r5);
        zzh(r19, r0);
        goto L55
    }
}
