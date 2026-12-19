package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbnt;
import com.google.android.gms.internal.ads.zzbnu;
import com.google.android.gms.internal.ads.zzbre;
import com.google.android.gms.internal.ads.zzbrf;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcn extends zzbae implements zzco {
    public zzcn() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        switch(r2) {
            case 1: goto L29;
            case 2: goto L28;
            case 3: goto L27;
            case 4: goto L26;
            case 5: goto L25;
            case 6: goto L24;
            case 7: goto L23;
            case 8: goto L22;
            case 9: goto L21;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L18;
            case 13: goto L17;
            case 14: goto L16;
            case 15: goto L15;
            case 16: goto L7;
            case 17: goto L6;
            case 18: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        String r6 = r3.readString();
        zzbaf.zzc(r3);
        zzt(r6);
    L30:
        r4.writeNoException();
        return true;
    L6:
        boolean r7 = zzbaf.zzg(r3);
        zzbaf.zzc(r3);
        zzj(r7);
        goto L30
    L7:
        IBinder r8 = r3.readStrongBinder();
        if (r8 != null) goto L10;
        zzda r9 = null;
    L14:
        zzbaf.zzc(r3);
        zzm(r9);
        goto L30
    L10:
        IInterface r10 = r8.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
        if ((r10 instanceof zzda) == false) goto L13;
        r9 = (zzda) r10;
        goto L14
    L13:
        r9 = new zzcy(r8);
        goto L14
    L15:
        zzi();
        goto L30
    L16:
        zzff r11 = (zzff) zzbaf.zza(r3, zzff.CREATOR);
        zzbaf.zzc(r3);
        zzu(r11);
        goto L30
    L17:
        List r12 = zzg();
        r4.writeNoException();
        r4.writeTypedList(r12);
        return true;
    L18:
        zzbnu r13 = zzbnt.zzc(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzs(r13);
        goto L30
    L19:
        zzbrf r14 = zzbre.zzf(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzo(r14);
        goto L30
    L20:
        String r15 = r3.readString();
        zzbaf.zzc(r3);
        zzh(r15);
        goto L30
    L21:
        String r16 = zzf();
        r4.writeNoException();
        r4.writeString(r16);
        return true;
    L22:
        boolean r17 = zzv();
        r4.writeNoException();
        int r18 = zzbaf.zza;
        r4.writeInt(r17 ? 1 : 0);
        return true;
    L23:
        float r19 = zze();
        r4.writeNoException();
        r4.writeFloat(r19);
        return true;
    L24:
        String r20 = r3.readString();
        IObjectWrapper r21 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzl(r20, r21);
        goto L30
    L25:
        IObjectWrapper r22 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        String r23 = r3.readString();
        zzbaf.zzc(r3);
        zzn(r22, r23);
        goto L30
    L26:
        boolean r24 = zzbaf.zzg(r3);
        zzbaf.zzc(r3);
        zzp(r24);
        goto L30
    L27:
        String r25 = r3.readString();
        zzbaf.zzc(r3);
        zzr(r25);
        goto L30
    L28:
        float r26 = r3.readFloat();
        zzbaf.zzc(r3);
        zzq(r26);
        goto L30
    L29:
        zzk();
        goto L30
    }
}
