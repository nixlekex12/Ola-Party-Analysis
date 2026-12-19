package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbhk;
import com.google.android.gms.internal.ads.zzbis;
import com.google.android.gms.internal.ads.zzbit;
import com.google.android.gms.internal.ads.zzbiv;
import com.google.android.gms.internal.ads.zzbiw;
import com.google.android.gms.internal.ads.zzbiy;
import com.google.android.gms.internal.ads.zzbiz;
import com.google.android.gms.internal.ads.zzbjb;
import com.google.android.gms.internal.ads.zzbjc;
import com.google.android.gms.internal.ads.zzbjf;
import com.google.android.gms.internal.ads.zzbjg;
import com.google.android.gms.internal.ads.zzbji;
import com.google.android.gms.internal.ads.zzbjj;
import com.google.android.gms.internal.ads.zzbnz;
import com.google.android.gms.internal.ads.zzboh;
import com.google.android.gms.internal.ads.zzboi;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbp extends zzbae implements zzbq {
    public zzbp() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        zzbh r6 = null;
        zzcf r7 = null;
        switch(r2) {
            case 1: goto L33;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L4;
            case 12: goto L4;
            case 13: goto L8;
            case 14: goto L7;
            case 15: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        AdManagerAdViewOptions r8 = (AdManagerAdViewOptions) zzbaf.zza(r3, AdManagerAdViewOptions.CREATOR);
        zzbaf.zzc(r3);
        zzm(r8);
    L24:
        r4.writeNoException();
        return true;
    L7:
        zzboi r9 = zzboh.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzi(r9);
        goto L24
    L8:
        zzbnz r10 = (zzbnz) zzbaf.zza(r3, zzbnz.CREATOR);
        zzbaf.zzc(r3);
        zzn(r10);
        goto L24
    L9:
        zzbjj r11 = zzbji.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzk(r11);
        goto L24
    L10:
        PublisherAdViewOptions r12 = (PublisherAdViewOptions) zzbaf.zza(r3, PublisherAdViewOptions.CREATOR);
        zzbaf.zzc(r3);
        zzp(r12);
        goto L24
    L11:
        zzbjg r13 = zzbjf.zzb(r3.readStrongBinder());
        zzq r14 = (zzq) zzbaf.zza(r3, zzq.CREATOR);
        zzbaf.zzc(r3);
        zzj(r13, r14);
        goto L24
    L12:
        IBinder r15 = r3.readStrongBinder();
        if (r15 == null) goto L19;
        IInterface r16 = r15.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
        if ((r16 instanceof zzcf) == false) goto L18;
        r7 = (zzcf) r16;
        goto L19
    L18:
        r7 = new zzcf(r15);
    L19:
        zzbaf.zzc(r3);
        zzq(r7);
        goto L24
    L20:
        zzbhk r17 = (zzbhk) zzbaf.zza(r3, zzbhk.CREATOR);
        zzbaf.zzc(r3);
        zzo(r17);
        goto L24
    L21:
        String r18 = r3.readString();
        zzbjc r19 = zzbjb.zzb(r3.readStrongBinder());
        zzbiz r0 = zzbiy.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzh(r18, r19, r0);
        goto L24
    L22:
        zzbiw r20 = zzbiv.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzg(r20);
        goto L24
    L23:
        zzbit r21 = zzbis.zzb(r3.readStrongBinder());
        zzbaf.zzc(r3);
        zzf(r21);
        goto L24
    L25:
        IBinder r22 = r3.readStrongBinder();
        if (r22 == null) goto L32;
        IInterface r23 = r22.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
        if ((r23 instanceof zzbh) == false) goto L31;
        r6 = (zzbh) r23;
        goto L32
    L31:
        r6 = new zzbf(r22);
    L32:
        zzbaf.zzc(r3);
        zzl(r6);
        goto L24
    L33:
        zzbn r24 = zze();
        r4.writeNoException();
        zzbaf.zzf(r4, r24);
        return true;
    }
}
