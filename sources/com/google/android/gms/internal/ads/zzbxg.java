package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbxg extends zzbae implements zzbxh {
    public zzbxg() {
        super("com.google.android.gms.ads.internal.request.IAdsService");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
        zzbxk r8 = null;
        if (r4 != 1) goto L5;
        zzbwv r9 = (zzbwv) zzbaf.zza(r5, zzbwv.CREATOR);
        IBinder r2 = r5.readStrongBinder();
        if (r2 == null) goto L32;
        IInterface r10 = r2.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
        if ((r10 instanceof zzbxk) == false) goto L31;
        r8 = (zzbxk) r10;
        goto L32
    L31:
        r8 = new zzbxi(r2);
    L32:
        zzbaf.zzc(r5);
        zzf(r9, r8);
    L33:
        r6.writeNoException();
        return true;
    L5:
        if (r4 != 2) goto L7;
        zzbwv r11 = (zzbwv) zzbaf.zza(r5, zzbwv.CREATOR);
        IBinder r12 = r5.readStrongBinder();
        if (r12 == null) goto L24;
        IInterface r13 = r12.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
        if ((r13 instanceof zzbxk) == false) goto L24;
        zzbxk r14 = (zzbxk) r13;
    L24:
        zzbaf.zzc(r5);
        goto L33
    L7:
        if (r4 == 3) goto L10;
        return false;
    L10:
        zzbwz r15 = (zzbwz) zzbaf.zza(r5, zzbwz.CREATOR);
        IBinder r3 = r5.readStrongBinder();
        if (r3 == null) goto L17;
        IInterface r16 = r3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
        if ((r16 instanceof zzbxk) == false) goto L16;
        r8 = (zzbxk) r16;
        goto L17
    L16:
        r8 = new zzbxi(r3);
    L17:
        zzbaf.zzc(r5);
        zze(r15, r8);
        goto L33
    }
}
