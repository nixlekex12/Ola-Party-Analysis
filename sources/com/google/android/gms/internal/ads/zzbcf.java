package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbcf extends zzbae implements zzbcg {
    public zzbcf() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 2: goto L24;
            case 3: goto L17;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        com.google.android.gms.ads.internal.client.zzdg r7 = com.google.android.gms.ads.internal.client.zzdf.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzh(r7);
    L7:
        r5.writeNoException();
        return true;
    L6:
        boolean r8 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzg(r8);
        goto L7
    L8:
        IInterface r9 = zzf();
    L25:
        r5.writeNoException();
        zzbaf.zzf(r5, r9);
        return true;
    L9:
        IObjectWrapper r10 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        IBinder r11 = r4.readStrongBinder();
        if (r11 != null) goto L12;
        zzbcn r12 = null;
    L16:
        zzbaf.zzc(r4);
        zzi(r10, r12);
        goto L7
    L12:
        IInterface r0 = r11.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
        if ((r0 instanceof zzbcn) == false) goto L15;
        r12 = (zzbcn) r0;
        goto L16
    L15:
        r12 = new zzbcl(r11);
        goto L16
    L17:
        IBinder r13 = r4.readStrongBinder();
        if (r13 == null) goto L23;
        IInterface r14 = r13.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
        if ((r14 instanceof zzbck) == false) goto L23;
        zzbck r15 = (zzbck) r14;
    L23:
        zzbaf.zzc(r4);
        goto L7
    L24:
        r9 = zze();
        goto L25
    }
}
