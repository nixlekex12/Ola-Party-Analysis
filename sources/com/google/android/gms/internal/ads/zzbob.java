package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbob extends zzbae implements zzboc {
    public zzbob() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 3) goto L5;
        IInterface r7 = zzb();
    L27:
        r5.writeNoException();
        zzbaf.zzf(r5, r7);
        return true;
    L5:
        if (r3 != 4) goto L7;
        zzd();
    L25:
        r5.writeNoException();
        return true;
    L7:
        if (r3 != 5) goto L9;
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        IBinder r9 = r4.readStrongBinder();
        if (r9 != null) goto L19;
        zzbof r10 = null;
    L23:
        zzbaf.zzc(r4);
        zzf(r8, r10);
        goto L25
    L19:
        IInterface r0 = r9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
        if ((r0 instanceof zzbof) == false) goto L22;
        r10 = (zzbof) r0;
        goto L23
    L22:
        r10 = new zzbod(r9);
        goto L23
    L9:
        if (r3 != 6) goto L11;
        IObjectWrapper r11 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zze(r11);
        goto L25
    L11:
        if (r3 == 7) goto L14;
        return false;
    L14:
        r7 = zzc();
        goto L27
    }
}
