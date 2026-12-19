package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbrh extends zzbae implements zzbri {
    public zzbrh() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r11, Parcel r12, Parcel r13, int r14) throws RemoteException {
        zzbrl r1 = null;
        switch(r11) {
            case 1: goto L100;
            case 2: goto L98;
            case 3: goto L90;
            case 4: goto L88;
            case 5: goto L87;
            case 6: goto L79;
            case 7: goto L71;
            case 8: goto L70;
            case 9: goto L69;
            case 10: goto L68;
            case 11: goto L67;
            case 12: goto L66;
            case 13: goto L65;
            case 14: goto L57;
            case 15: goto L56;
            case 16: goto L56;
            case 17: goto L54;
            case 18: goto L53;
            case 19: goto L52;
            case 20: goto L51;
            case 21: goto L50;
            case 22: goto L49;
            case 23: goto L48;
            case 24: goto L47;
            case 25: goto L46;
            case 26: goto L45;
            case 27: goto L44;
            case 28: goto L36;
            case 29: goto L4;
            case 30: goto L35;
            case 31: goto L34;
            case 32: goto L26;
            case 33: goto L25;
            case 34: goto L24;
            case 35: goto L16;
            case 36: goto L15;
            case 37: goto L14;
            case 38: goto L6;
            case 39: goto L5;
            default: goto L4;
        };
    L4:
        return false;
    L5:
        IObjectWrapper r15 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbaf.zzc(r12);
        zzH(r15);
    L89:
        r13.writeNoException();
        return true;
    L6:
        IObjectWrapper r16 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r17 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r2 = r12.readString();
        IBinder r3 = r12.readStrongBinder();
        if (r3 == null) goto L13;
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r0 instanceof zzbrl) == false) goto L12;
        r1 = (zzbrl) r0;
        goto L13
    L12:
        r1 = new zzbrj(r3);
    L13:
        zzbaf.zzc(r12);
        zzt(r16, r17, r2, r1);
        goto L89
    L14:
        IObjectWrapper r18 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbaf.zzc(r12);
        zzJ(r18);
        goto L89
    L15:
        IInterface r19 = zzj();
    L99:
        r13.writeNoException();
        zzbaf.zzf(r13, r19);
        return true;
    L16:
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzq r5 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        com.google.android.gms.ads.internal.client.zzl r6 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r7 = r12.readString();
        String r8 = r12.readString();
        IBinder r110 = r12.readStrongBinder();
        if (r110 != null) goto L19;
    L18:
        zzbrl r9 = r1;
        zzbaf.zzc(r12);
        zzw(r4, r5, r6, r7, r8, r9);
        goto L89
    L19:
        IInterface r111 = r110.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r111 instanceof zzbrl) == false) goto L22;
        r1 = (zzbrl) r111;
        goto L18
    L22:
        r1 = new zzbrj(r110);
        goto L18
    L24:
        Parcelable r112 = zzm();
    L55:
        r13.writeNoException();
        zzbaf.zze(r13, r112);
        return true;
    L25:
        r112 = zzl();
        goto L55
    L26:
        IObjectWrapper r113 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r114 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r10 = r12.readString();
        IBinder r20 = r12.readStrongBinder();
        if (r20 == null) goto L33;
        IInterface r21 = r20.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r21 instanceof zzbrl) == false) goto L32;
        r1 = (zzbrl) r21;
        goto L33
    L32:
        r1 = new zzbrj(r20);
    L33:
        zzbaf.zzc(r12);
        zzC(r113, r114, r10, r1);
        goto L89
    L34:
        IObjectWrapper r115 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbnr r116 = zzbnq.zzb(r12.readStrongBinder());
        ArrayList r22 = r12.createTypedArrayList(zzbnx.CREATOR);
        zzbaf.zzc(r12);
        zzq(r115, r116, r22);
        goto L89
    L35:
        IObjectWrapper r117 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbaf.zzc(r12);
        zzK(r117);
        goto L89
    L36:
        IObjectWrapper r118 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r119 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r23 = r12.readString();
        IBinder r24 = r12.readStrongBinder();
        if (r24 == null) goto L43;
        IInterface r25 = r24.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r25 instanceof zzbrl) == false) goto L42;
        r1 = (zzbrl) r25;
        goto L43
    L42:
        r1 = new zzbrj(r24);
    L43:
        zzbaf.zzc(r12);
        zzA(r118, r119, r23, r1);
        goto L89
    L44:
        r19 = zzk();
        goto L99
    L45:
        r19 = zzh();
        goto L99
    L46:
        boolean r120 = zzbaf.zzg(r12);
        zzbaf.zzc(r12);
        zzG(r120);
        goto L89
    L47:
        r19 = zzi();
        goto L99
    L48:
        IObjectWrapper r121 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbys r122 = zzbyr.zzb(r12.readStrongBinder());
        ArrayList<String> r26 = r12.createStringArrayList();
        zzbaf.zzc(r12);
        zzr(r121, r122, r26);
        goto L89
    L49:
        r13.writeNoException();
        int r123 = zzbaf.zza;
        r13.writeInt(0);
        return true;
    L50:
        IObjectWrapper r124 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        zzbaf.zzc(r12);
        zzD(r124);
        goto L89
    L51:
        com.google.android.gms.ads.internal.client.zzl r125 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r126 = r12.readString();
        String r27 = r12.readString();
        zzbaf.zzc(r12);
        zzB(r125, r126, r27);
        goto L89
    L52:
        r112 = zzg();
        goto L55
    L53:
        r112 = zzf();
        goto L55
    L54:
        r112 = zze();
        goto L55
    L56:
        r13.writeNoException();
        zzbaf.zzf(r13, null);
        return true;
    L57:
        IObjectWrapper r28 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r29 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r30 = r12.readString();
        String r31 = r12.readString();
        IBinder r127 = r12.readStrongBinder();
        if (r127 != null) goto L60;
    L59:
        zzbrl r32 = r1;
        zzbhk r33 = (zzbhk) zzbaf.zza(r12, zzbhk.CREATOR);
        ArrayList<String> r34 = r12.createStringArrayList();
        zzbaf.zzc(r12);
        zzz(r28, r29, r30, r31, r32, r33, r34);
        goto L89
    L60:
        IInterface r128 = r127.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r128 instanceof zzbrl) == false) goto L63;
        r1 = (zzbrl) r128;
        goto L59
    L63:
        r1 = new zzbrj(r127);
        goto L59
    L65:
        boolean r129 = zzN();
        r13.writeNoException();
        int r130 = zzbaf.zza;
        r13.writeInt(r129 ? 1 : 0);
        return true;
    L66:
        zzL();
        goto L89
    L67:
        com.google.android.gms.ads.internal.client.zzl r131 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r132 = r12.readString();
        zzbaf.zzc(r12);
        zzs(r131, r132);
        goto L89
    L68:
        IObjectWrapper r35 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r36 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r37 = r12.readString();
        zzbys r38 = zzbyr.zzb(r12.readStrongBinder());
        String r39 = r12.readString();
        zzbaf.zzc(r12);
        zzp(r35, r36, r37, r38, r39);
        goto L89
    L69:
        zzF();
        goto L89
    L70:
        zzE();
        goto L89
    L71:
        IObjectWrapper r40 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r41 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r42 = r12.readString();
        String r43 = r12.readString();
        IBinder r133 = r12.readStrongBinder();
        if (r133 != null) goto L74;
    L73:
        zzbrl r44 = r1;
        zzbaf.zzc(r12);
        zzy(r40, r41, r42, r43, r44);
        goto L89
    L74:
        IInterface r134 = r133.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r134 instanceof zzbrl) == false) goto L77;
        r1 = (zzbrl) r134;
        goto L73
    L77:
        r1 = new zzbrj(r133);
        goto L73
    L79:
        IObjectWrapper r45 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzq r46 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        com.google.android.gms.ads.internal.client.zzl r47 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r48 = r12.readString();
        String r49 = r12.readString();
        IBinder r135 = r12.readStrongBinder();
        if (r135 != null) goto L82;
    L81:
        zzbrl r50 = r1;
        zzbaf.zzc(r12);
        zzv(r45, r46, r47, r48, r49, r50);
        goto L89
    L82:
        IInterface r136 = r135.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r136 instanceof zzbrl) == false) goto L85;
        r1 = (zzbrl) r136;
        goto L81
    L85:
        r1 = new zzbrj(r135);
        goto L81
    L87:
        zzo();
        goto L89
    L88:
        zzI();
        goto L89
    L90:
        IObjectWrapper r137 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzl r138 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r51 = r12.readString();
        IBinder r52 = r12.readStrongBinder();
        if (r52 == null) goto L97;
        IInterface r53 = r52.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r53 instanceof zzbrl) == false) goto L96;
        r1 = (zzbrl) r53;
        goto L97
    L96:
        r1 = new zzbrj(r52);
    L97:
        zzbaf.zzc(r12);
        zzx(r137, r138, r51, r1);
        goto L89
    L98:
        r19 = zzn();
        goto L99
    L100:
        IObjectWrapper r54 = IObjectWrapper.Stub.asInterface(r12.readStrongBinder());
        com.google.android.gms.ads.internal.client.zzq r55 = (com.google.android.gms.ads.internal.client.zzq) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        com.google.android.gms.ads.internal.client.zzl r56 = (com.google.android.gms.ads.internal.client.zzl) zzbaf.zza(r12, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        String r57 = r12.readString();
        IBinder r139 = r12.readStrongBinder();
        if (r139 != null) goto L103;
    L102:
        zzbrl r58 = r1;
        zzbaf.zzc(r12);
        zzu(r54, r55, r56, r57, r58);
        goto L89
    L103:
        IInterface r140 = r139.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        if ((r140 instanceof zzbrl) == false) goto L106;
        r1 = (zzbrl) r140;
        goto L102
    L106:
        r1 = new zzbrj(r139);
        goto L102
    }
}
