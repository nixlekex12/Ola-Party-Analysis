package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbcj;
import com.google.android.gms.internal.ads.zzbfj;
import com.google.android.gms.internal.ads.zzbfk;
import com.google.android.gms.internal.ads.zzbvo;
import com.google.android.gms.internal.ads.zzbvp;
import com.google.android.gms.internal.ads.zzbvr;
import com.google.android.gms.internal.ads.zzbvs;
import com.google.android.gms.internal.ads.zzbym;
import com.google.android.gms.internal.ads.zzbyn;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbt extends zzbae implements zzbu {
    public zzbt() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static zzbu zzad(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        if ((r0 instanceof zzbu) == false) goto L10;
        return (zzbu) r0;
    L10:
        return new zzbs(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        zzbh r7 = null;
        zzci r8 = null;
        zzbk r9 = null;
        zzdg r10 = null;
        zzby r11 = null;
        zzcf r12 = null;
        zzbe r13 = null;
        zzcb r14 = null;
        switch(r3) {
            case 1: goto L107;
            case 2: goto L105;
            case 3: goto L102;
            case 4: goto L101;
            case 5: goto L100;
            case 6: goto L99;
            case 7: goto L91;
            case 8: goto L83;
            case 9: goto L82;
            case 10: goto L106;
            case 11: goto L81;
            case 12: goto L79;
            case 13: goto L78;
            case 14: goto L77;
            case 15: goto L76;
            case 16: goto L4;
            case 17: goto L4;
            case 18: goto L74;
            case 19: goto L73;
            case 20: goto L65;
            case 21: goto L57;
            case 22: goto L56;
            case 23: goto L55;
            case 24: goto L54;
            case 25: goto L53;
            case 26: goto L52;
            case 27: goto L4;
            case 28: goto L4;
            case 29: goto L51;
            case 30: goto L50;
            case 31: goto L49;
            case 32: goto L48;
            case 33: goto L47;
            case 34: goto L46;
            case 35: goto L45;
            case 36: goto L37;
            case 37: goto L36;
            case 38: goto L35;
            case 39: goto L34;
            case 40: goto L33;
            case 41: goto L32;
            case 42: goto L24;
            case 43: goto L16;
            case 44: goto L15;
            case 45: goto L7;
            case 46: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        boolean r15 = zzY();
    L103:
        r5.writeNoException();
        int r16 = zzbaf.zza;
        int r17 = r15;
    L104:
        r5.writeInt(r17);
        return true;
    L7:
        IBinder r18 = r4.readStrongBinder();
        if (r18 == null) goto L14;
        IInterface r19 = r18.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
        if ((r19 instanceof zzci) == false) goto L13;
        r8 = (zzci) r19;
        goto L14
    L13:
        r8 = new zzcg(r18);
    L14:
        zzbaf.zzc(r4);
        zzJ(r8);
        goto L106
    L15:
        IObjectWrapper r20 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzW(r20);
        goto L106
    L16:
        zzl r21 = (zzl) zzbaf.zza(r4, zzl.CREATOR);
        IBinder r0 = r4.readStrongBinder();
        if (r0 == null) goto L23;
        IInterface r22 = r0.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
        if ((r22 instanceof zzbk) == false) goto L22;
        r9 = (zzbk) r22;
        goto L23
    L22:
        r9 = new zzbi(r0);
    L23:
        zzbaf.zzc(r4);
        zzy(r21, r9);
        goto L106
    L24:
        IBinder r23 = r4.readStrongBinder();
        if (r23 == null) goto L31;
        IInterface r24 = r23.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        if ((r24 instanceof zzdg) == false) goto L30;
        r10 = (zzdg) r24;
        goto L31
    L30:
        r10 = new zzde(r23);
    L31:
        zzbaf.zzc(r4);
        zzP(r10);
        goto L106
    L32:
        IInterface r25 = zzk();
    L108:
        r5.writeNoException();
        zzbaf.zzf(r5, r25);
        return true;
    L33:
        zzbcj r26 = zzbci.zze(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzH(r26);
        goto L106
    L34:
        zzw r27 = (zzw) zzbaf.zza(r4, zzw.CREATOR);
        zzbaf.zzc(r4);
        zzI(r27);
        goto L106
    L35:
        String r28 = r4.readString();
        zzbaf.zzc(r4);
        zzR(r28);
        goto L106
    L36:
        Parcelable r29 = zzd();
    L80:
        r5.writeNoException();
        zzbaf.zze(r5, r29);
        return true;
    L37:
        IBinder r30 = r4.readStrongBinder();
        if (r30 == null) goto L44;
        IInterface r31 = r30.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
        if ((r31 instanceof zzby) == false) goto L43;
        r11 = (zzby) r31;
        goto L44
    L43:
        r11 = new zzbw(r30);
    L44:
        zzbaf.zzc(r4);
        zzE(r11);
        goto L106
    L45:
        String r32 = zzt();
    L75:
        r5.writeNoException();
        r5.writeString(r32);
        return true;
    L46:
        boolean r33 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzL(r33);
        goto L106
    L47:
        r25 = zzi();
        goto L108
    L48:
        r25 = zzj();
        goto L108
    L49:
        r32 = zzr();
        goto L75
    L50:
        zzdu r34 = (zzdu) zzbaf.zza(r4, zzdu.CREATOR);
        zzbaf.zzc(r4);
        zzK(r34);
        goto L106
    L51:
        zzfk r35 = (zzfk) zzbaf.zza(r4, zzfk.CREATOR);
        zzbaf.zzc(r4);
        zzU(r35);
        goto L106
    L52:
        r25 = zzl();
        goto L108
    L53:
        String r36 = r4.readString();
        zzbaf.zzc(r4);
        zzT(r36);
        goto L106
    L54:
        zzbyn r37 = zzbym.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzS(r37);
        goto L106
    L55:
        r15 = zzZ();
        goto L103
    L56:
        boolean r38 = zzbaf.zzg(r4);
        zzbaf.zzc(r4);
        zzN(r38);
        goto L106
    L57:
        IBinder r39 = r4.readStrongBinder();
        if (r39 == null) goto L64;
        IInterface r40 = r39.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
        if ((r40 instanceof zzcf) == false) goto L63;
        r12 = (zzcf) r40;
        goto L64
    L63:
        r12 = new zzcf(r39);
    L64:
        zzbaf.zzc(r4);
        zzac(r12);
        goto L106
    L65:
        IBinder r41 = r4.readStrongBinder();
        if (r41 == null) goto L72;
        IInterface r42 = r41.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
        if ((r42 instanceof zzbe) == false) goto L71;
        r13 = (zzbe) r42;
        goto L72
    L71:
        r13 = new zzbc(r41);
    L72:
        zzbaf.zzc(r4);
        zzC(r13);
        goto L106
    L73:
        zzbfk r43 = zzbfj.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzO(r43);
        goto L106
    L74:
        r32 = zzs();
        goto L75
    L76:
        zzbvs r44 = zzbvr.zzb(r4.readStrongBinder());
        String r45 = r4.readString();
        zzbaf.zzc(r4);
        zzQ(r44, r45);
        goto L106
    L77:
        zzbvp r46 = zzbvo.zzb(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zzM(r46);
        goto L106
    L78:
        zzq r47 = (zzq) zzbaf.zza(r4, zzq.CREATOR);
        zzbaf.zzc(r4);
        zzF(r47);
        goto L106
    L79:
        r29 = zzg();
        goto L80
    L81:
        zzA();
        goto L106
    L82:
        zzX();
        goto L106
    L83:
        IBinder r48 = r4.readStrongBinder();
        if (r48 == null) goto L90;
        IInterface r49 = r48.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
        if ((r49 instanceof zzcb) == false) goto L89;
        r14 = (zzcb) r49;
        goto L90
    L89:
        r14 = new zzbz(r48);
    L90:
        zzbaf.zzc(r4);
        zzG(r14);
        goto L106
    L91:
        IBinder r50 = r4.readStrongBinder();
        if (r50 == null) goto L98;
        IInterface r51 = r50.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
        if ((r51 instanceof zzbh) == false) goto L97;
        r7 = (zzbh) r51;
        goto L98
    L97:
        r7 = new zzbf(r50);
    L98:
        zzbaf.zzc(r4);
        zzD(r7);
        goto L106
    L99:
        zzB();
        goto L106
    L100:
        zzz();
        goto L106
    L101:
        zzl r52 = (zzl) zzbaf.zza(r4, zzl.CREATOR);
        zzbaf.zzc(r4);
        boolean r53 = zzab(r52);
        r5.writeNoException();
        r17 = r53;
        goto L104
    L102:
        r15 = zzaa();
        goto L103
    L105:
        zzx();
    L106:
        r5.writeNoException();
        return true;
    L107:
        r25 = zzn();
        goto L108
    }
}
