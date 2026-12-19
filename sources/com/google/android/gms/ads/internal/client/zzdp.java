package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdp extends zzbae implements zzdq {
    public zzdp() {
        super("com.google.android.gms.ads.internal.client.IVideoController");
    }

    public static zzdq zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
        if ((r0 instanceof zzdq) == false) goto L10;
        return (zzdq) r0;
    L10:
        return new zzdo(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L19;
            case 7: goto L18;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        zzn();
    L28:
        r4.writeNoException();
        return true;
    L6:
        boolean r6 = zzo();
    L23:
        r4.writeNoException();
        int r7 = zzbaf.zza;
        int r8 = r6;
    L24:
        r4.writeInt(r8);
        return true;
    L7:
        zzdt r9 = zzi();
        r4.writeNoException();
        zzbaf.zzf(r4, r9);
        return true;
    L8:
        r6 = zzp();
        goto L23
    L9:
        float r10 = zze();
    L20:
        r4.writeNoException();
        r4.writeFloat(r10);
        return true;
    L10:
        IBinder r11 = r3.readStrongBinder();
        if (r11 != null) goto L13;
        zzdt r12 = null;
    L17:
        zzbaf.zzc(r3);
        zzm(r12);
        goto L28
    L13:
        IInterface r13 = r11.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
        if ((r13 instanceof zzdt) == false) goto L16;
        r12 = (zzdt) r13;
        goto L17
    L16:
        r12 = new zzdr(r11);
        goto L17
    L18:
        r10 = zzf();
        goto L20
    L19:
        r10 = zzg();
        goto L20
    L21:
        int r14 = zzh();
        r4.writeNoException();
        r8 = r14;
        goto L24
    L22:
        r6 = zzq();
        goto L23
    L25:
        boolean r15 = zzbaf.zzg(r3);
        zzbaf.zzc(r3);
        zzj(r15);
        goto L28
    L26:
        zzk();
        goto L28
    L27:
        zzl();
        goto L28
    }
}
