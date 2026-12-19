package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbhr extends zzbae implements zzbhs {
    public zzbhr() {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 2: goto L23;
            case 3: goto L21;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L6;
            case 10: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        int r6 = zzk();
    L15:
        r4.writeNoException();
        int r7 = zzbaf.zza;
        r4.writeInt(r6);
        return true;
    L6:
        IBinder r8 = r3.readStrongBinder();
        if (r8 != null) goto L9;
        zzbjd r9 = null;
    L13:
        zzbaf.zzc(r3);
        zzm(r9);
    L22:
        r4.writeNoException();
        return true;
    L9:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
        if ((r10 instanceof zzbjd) == false) goto L12;
        r9 = (zzbjd) r10;
        goto L13
    L12:
        r9 = new zzbjd(r8);
        goto L13
    L14:
        r6 = zzl();
        goto L15
    L16:
        IInterface r11 = zzh();
    L20:
        r4.writeNoException();
        zzbaf.zzf(r4, r11);
        return true;
    L17:
        float r12 = zzf();
    L24:
        r4.writeNoException();
        r4.writeFloat(r12);
        return true;
    L18:
        r12 = zzg();
        goto L24
    L19:
        r11 = zzi();
        goto L20
    L21:
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzj(r13);
        goto L22
    L23:
        r12 = zze();
        goto L24
    }
}
