package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbtd extends zzbae implements zzbte {
    public zzbtd() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbte zzb(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        if ((r0 instanceof zzbte) == false) goto L10;
        return (zzbte) r0;
    L10:
        return new zzbtc(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v77, types: [int] */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.google.android.gms.internal.ads.zzbth] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.gms.internal.ads.zzbtb] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.google.android.gms.internal.ads.zzbsy] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.zzbtb] */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.google.android.gms.internal.ads.zzbsy] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzbtd, com.google.android.gms.internal.ads.zzbte] */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zzbss] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbss] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.google.android.gms.internal.ads.zzbsp] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.android.gms.internal.ads.zzbsv] */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r15, Parcel r16, Parcel r17, int r18) throws RemoteException {
        Object r2 = null;
        if (r15 != 1) goto L5;
        IObjectWrapper r3 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        String r4 = r16.readString();
        Parcelable.Creator r0 = Bundle.CREATOR;
        Bundle r5 = (Bundle) zzbaf.zza(r16, r0);
        Bundle r6 = (Bundle) zzbaf.zza(r16, r0);
        com.google.android.gms.ads.internal.client.zzq r7 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        IBinder r1 = r16.readStrongBinder();
        if (r1 != null) goto L98;
    L97:
        ?? r11 = r2;
        zzbaf.zzc(r16);
        zzh(r3, r4, r5, r6, r7, r11);
    L90:
        r17.writeNoException();
    L103:
        return true;
    L98:
        Object r8 = r1.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        if ((r8 instanceof zzbth) == false) goto L101;
        r2 = (zzbth) r8;
        goto L97
    L101:
        r2 = new zzbtf(r1);
        goto L97
    L5:
        if (r15 != 2) goto L7;
        zzbtt r9 = zzf();
    L94:
        r17.writeNoException();
        zzbaf.zze(r17, r9);
        goto L103
    L7:
        if (r15 != 3) goto L9;
        r9 = zzg();
        goto L94
    L9:
        if (r15 != 5) goto L11;
        com.google.android.gms.ads.internal.client.zzdq r10 = zze();
        r17.writeNoException();
        zzbaf.zzf(r17, r10);
        goto L103
    L11:
        if (r15 != 10) goto L13;
        IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
    L89:
        zzbaf.zzc(r16);
        goto L90
    L13:
        if (r15 != 11) goto L15;
        r16.createStringArray();
        Bundle[] r12 = (Bundle[]) r16.createTypedArray(Bundle.CREATOR);
        goto L89
    L15:
        switch(r15) {
            case 13: goto L79;
            case 14: goto L71;
            case 15: goto L69;
            case 16: goto L61;
            case 17: goto L60;
            case 18: goto L52;
            case 19: goto L51;
            case 20: goto L43;
            case 21: goto L35;
            case 22: goto L27;
            case 23: goto L19;
            case 24: goto L18;
            default: goto L16;
        };
    L16:
        return false;
    L18:
        IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        zzbaf.zzc(r16);
        ?? r14 = zzr(r13);
    L70:
        r17.writeNoException();
        r17.writeInt(r14);
        goto L103
    L19:
        String r19 = r16.readString();
        String r20 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r21 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r22 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r23 = r16.readStrongBinder();
        if (r23 != null) goto L22;
    L21:
        ?? r24 = r2;
        zzbrl r110 = zzbrk.zzb(r16.readStrongBinder());
        zzbaf.zzc(r16);
        zzi(r19, r20, r21, r22, r24, r110);
        goto L90
    L22:
        Object r25 = r23.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
        if ((r25 instanceof zzbsp) == false) goto L25;
        r2 = (zzbsp) r25;
        goto L21
    L25:
        r2 = new zzbsn(r23);
        goto L21
    L27:
        String r26 = r16.readString();
        String r27 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r28 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r29 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r30 = r16.readStrongBinder();
        if (r30 != null) goto L30;
    L29:
        ?? r111 = r2;
        zzbrl r112 = zzbrk.zzb(r16.readStrongBinder());
        zzbhk r113 = (zzbhk) zzbaf.zza(r16, zzbhk.CREATOR);
        zzbaf.zzc(r16);
        zzn(r26, r27, r28, r29, r111, r112, r113);
        goto L90
    L30:
        Object r31 = r30.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        if ((r31 instanceof zzbsy) == false) goto L33;
        r2 = (zzbsy) r31;
        goto L29
    L33:
        r2 = new zzbsw(r30);
        goto L29
    L35:
        String r32 = r16.readString();
        String r33 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r34 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r35 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r36 = r16.readStrongBinder();
        if (r36 != null) goto L38;
    L37:
        ?? r37 = r2;
        zzbrl r114 = zzbrk.zzb(r16.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzq r115 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        zzbaf.zzc(r16);
        zzk(r32, r33, r34, r35, r37, r114, r115);
        goto L90
    L38:
        Object r38 = r36.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        if ((r38 instanceof zzbss) == false) goto L41;
        r2 = (zzbss) r38;
        goto L37
    L41:
        r2 = new zzbsq(r36);
        goto L37
    L43:
        String r39 = r16.readString();
        String r40 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r41 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r42 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r43 = r16.readStrongBinder();
        if (r43 != null) goto L46;
    L45:
        ?? r116 = r2;
        zzbrl r117 = zzbrk.zzb(r16.readStrongBinder());
        zzbaf.zzc(r16);
        zzo(r39, r40, r41, r42, r116, r117);
        goto L90
    L46:
        Object r44 = r43.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
        if ((r44 instanceof zzbtb) == false) goto L49;
        r2 = (zzbtb) r44;
        goto L45
    L49:
        r2 = new zzbsz(r43);
        goto L45
    L51:
        String r45 = r16.readString();
        zzbaf.zzc(r16);
        zzq(r45);
        goto L90
    L52:
        String r46 = r16.readString();
        String r47 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r48 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r49 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r50 = r16.readStrongBinder();
        if (r50 != null) goto L55;
    L54:
        ?? r118 = r2;
        zzbrl r119 = zzbrk.zzb(r16.readStrongBinder());
        zzbaf.zzc(r16);
        zzm(r46, r47, r48, r49, r118, r119);
        goto L90
    L55:
        Object r51 = r50.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        if ((r51 instanceof zzbsy) == false) goto L58;
        r2 = (zzbsy) r51;
        goto L54
    L58:
        r2 = new zzbsw(r50);
        goto L54
    L60:
        IObjectWrapper r52 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        zzbaf.zzc(r16);
        r14 = zzt(r52);
        goto L70
    L61:
        String r53 = r16.readString();
        String r54 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r55 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r56 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r57 = r16.readStrongBinder();
        if (r57 != null) goto L64;
    L63:
        ?? r120 = r2;
        zzbrl r121 = zzbrk.zzb(r16.readStrongBinder());
        zzbaf.zzc(r16);
        zzp(r53, r54, r55, r56, r120, r121);
        goto L90
    L64:
        Object r58 = r57.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
        if ((r58 instanceof zzbtb) == false) goto L67;
        r2 = (zzbtb) r58;
        goto L63
    L67:
        r2 = new zzbsz(r57);
        goto L63
    L69:
        IObjectWrapper r59 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        zzbaf.zzc(r16);
        r14 = zzs(r59);
        goto L70
    L71:
        String r60 = r16.readString();
        String r61 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r62 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r63 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r64 = r16.readStrongBinder();
        if (r64 != null) goto L74;
    L73:
        ?? r65 = r2;
        zzbrl r122 = zzbrk.zzb(r16.readStrongBinder());
        zzbaf.zzc(r16);
        zzl(r60, r61, r62, r63, r65, r122);
        goto L90
    L74:
        Object r66 = r64.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
        if ((r66 instanceof zzbsv) == false) goto L77;
        r2 = (zzbsv) r66;
        goto L73
    L77:
        r2 = new zzbst(r64);
        goto L73
    L79:
        String r67 = r16.readString();
        String r68 = r16.readString();
        com.google.android.gms.ads.internal.client.zzl r69 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        IObjectWrapper r70 = IObjectWrapper.Stub.asInterface(r16.readStrongBinder());
        IBinder r71 = r16.readStrongBinder();
        if (r71 != null) goto L82;
    L81:
        ?? r72 = r2;
        zzbrl r123 = zzbrk.zzb(r16.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzq r124 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r16, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        zzbaf.zzc(r16);
        zzj(r67, r68, r69, r70, r72, r123, r124);
        goto L90
    L82:
        Object r73 = r71.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        if ((r73 instanceof zzbss) == false) goto L85;
        r2 = (zzbss) r73;
        goto L81
    L85:
        r2 = new zzbsq(r71);
        goto L81
    }
}
