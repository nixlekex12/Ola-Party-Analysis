package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzlm<T> implements zzlu<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlj zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzkx zzm;
    private final zzml zzn;
    private final zzjp zzo;
    private final zzlo zzp;
    private final zzle zzq;

    static {
        zza = new int[0];
        zzb = zzmv.zzg();
    }

    private zzlm(int[] r6, Object[] r7, int r8, int r9, zzlj r10, boolean r11, boolean r12, int[] r13, int r14, int r15, zzlo r16, zzkx r17, zzml r18, zzjp r19, zzle r20, byte[] r21) {
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzi = r11;
        boolean r3 = false;
        if (r19 != null) goto L5;
    L7:
        this.zzh = r3;
        this.zzj = r13;
        this.zzk = r14;
        this.zzl = r15;
        this.zzp = r16;
        this.zzm = r17;
        this.zzn = r18;
        this.zzo = r19;
        this.zzg = r10;
        this.zzq = r20;
        return;
    L5:
        if (r19.zzc(r10) == false) goto L7;
        r3 = true;
        goto L7
    }

    private static int zzA(int r0) {
        return (r0 >>> 20) & 255;
    }

    private final int zzB(int r2) {
        return this.zzc[r2 + 1];
    }

    private static long zzC(Object r0, long r1) {
        return ((Long) zzmv.zzf(r0, r1)).longValue();
    }

    private final zzkg zzD(int r2) {
        int r3 = r2 / 3;
        return (zzkg) this.zzd[(r3 + r3) + 1];
    }

    private final zzlu zzE(int r4) {
        int r5 = r4 / 3;
        int r6 = r5 + r5;
        zzlu r0 = (zzlu) this.zzd[r6];
        if (r0 == null) goto L5;
        return r0;
    L5:
        zzlu r1 = zzlr.zza().zzb((Class) this.zzd[r6 + 1]);
        this.zzd[r6] = r1;
        return r1;
    }

    private final Object zzF(int r2) {
        int r3 = r2 / 3;
        return this.zzd[r3 + r3];
    }

    private static Field zzG(Class r5, String r6) {
        return r5.getDeclaredField(r6);
    L4:
        Field[] r0 = r5.getDeclaredFields();
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L11;
        Field r3 = r0[r2];
        if (r6.equals(r3.getName()) == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return r3;
    L11:
        throw new RuntimeException("Field " + r6 + " for " + r5.getName() + " not found. Known fields are " + Arrays.toString(r0));
    }

    private final void zzH(Object r4, Object r5, int r6) {
        long r0 = zzB(r6) & 1048575;
        if (zzO(r5, r6) == true) goto L5;
        return;
    L5:
        Object r2 = zzmv.zzf(r4, r0);
        Object r7 = zzmv.zzf(r5, r0);
        if (r2 == null) goto L12;
        if (r7 == null) goto L12;
        r7 = zzkk.zzg(r2, r7);
    L10:
        zzmv.zzs(r4, r0, r7);
        zzJ(r4, r6);
        return;
    L12:
        if (r7 != null) goto L10;
    }

    private final void zzI(Object r5, Object r6, int r7) {
        int r0 = zzB(r7);
        int r1 = this.zzc[r7];
        long r2 = r0 & 1048575;
        if (zzR(r6, r1, r7) == true) goto L6;
        return;
    L6:
        if (zzR(r5, r1, r7) == false) goto L8;
        Object r3 = zzmv.zzf(r5, r2);
    L9:
        Object r8 = zzmv.zzf(r6, r2);
        if (r3 == null) goto L16;
        if (r8 == null) goto L16;
        r8 = zzkk.zzg(r3, r8);
    L14:
        zzmv.zzs(r5, r2, r8);
        zzK(r5, r1, r7);
        return;
    L16:
        if (r8 != null) goto L14;
        return;
    L8:
        r3 = null;
        goto L9
    }

    private final void zzJ(Object r6, int r7) {
        int r8 = zzy(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        zzmv.zzq(r6, r0, (1 << (r8 >>> 20)) | zzmv.zzc(r6, r0));
    }

    private final void zzK(Object r3, int r4, int r5) {
        zzmv.zzq(r3, zzy(r5) & 1048575, r4);
    }

    private final void zzL(Object r17, zznd r18) throws IOException {
        if (this.zzh == true) goto L160;
        int r3 = this.zzc.length;
        Unsafe r4 = zzb;
        int r5 = 1048575;
        int r7 = 0;
        int r8 = 0;
        int r9 = 1048575;
    L5:
        if (r7 >= r3) goto L158;
        int r10 = zzB(r7);
        int[] r11 = this.zzc;
        int r12 = r11[r7];
        int r13 = zzA(r10);
        if (r13 > 17) goto L12;
        int r14 = r11[r7 + 2];
        int r15 = r14 & r5;
        if (r15 == r9) goto L11;
        r8 = r4.getInt(r17, r15);
        r9 = r15;
    L11:
        int r16 = 1 << (r14 >>> 20);
    L13:
        long r6 = r10 & r5;
        switch(r13) {
            case 0: goto L155;
            case 1: goto L152;
            case 2: goto L149;
            case 3: goto L146;
            case 4: goto L143;
            case 5: goto L140;
            case 6: goto L137;
            case 7: goto L134;
            case 8: goto L131;
            case 9: goto L128;
            case 10: goto L125;
            case 11: goto L122;
            case 12: goto L119;
            case 13: goto L116;
            case 14: goto L113;
            case 15: goto L110;
            case 16: goto L107;
            case 17: goto L104;
            case 18: goto L102;
            case 19: goto L101;
            case 20: goto L100;
            case 21: goto L99;
            case 22: goto L98;
            case 23: goto L97;
            case 24: goto L96;
            case 25: goto L95;
            case 26: goto L94;
            case 27: goto L93;
            case 28: goto L92;
            case 29: goto L91;
            case 30: goto L90;
            case 31: goto L89;
            case 32: goto L88;
            case 33: goto L87;
            case 34: goto L86;
            case 35: goto L85;
            case 36: goto L84;
            case 37: goto L83;
            case 38: goto L82;
            case 39: goto L81;
            case 40: goto L80;
            case 41: goto L79;
            case 42: goto L78;
            case 43: goto L77;
            case 44: goto L76;
            case 45: goto L75;
            case 46: goto L74;
            case 47: goto L73;
            case 48: goto L72;
            case 49: goto L71;
            case 50: goto L70;
            case 51: goto L68;
            case 52: goto L65;
            case 53: goto L62;
            case 54: goto L59;
            case 55: goto L56;
            case 56: goto L53;
            case 57: goto L50;
            case 58: goto L47;
            case 59: goto L44;
            case 60: goto L41;
            case 61: goto L38;
            case 62: goto L35;
            case 63: goto L32;
            case 64: goto L29;
            case 65: goto L26;
            case 66: goto L23;
            case 67: goto L20;
            case 68: goto L17;
            default: goto L157;
        };
    L70:
        zzM(r18, r12, r4.getObject(r17, r6), r7);
        goto L157
    L71:
        zzlw.zzO(this.zzc[r7], (List) r4.getObject(r17, r6), r18, zzE(r7));
        goto L157
    L72:
        zzlw.zzV(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L73:
        zzlw.zzU(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L74:
        zzlw.zzT(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L75:
        zzlw.zzS(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L76:
        zzlw.zzK(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L77:
        zzlw.zzX(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L78:
        zzlw.zzH(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L79:
        zzlw.zzL(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L80:
        zzlw.zzM(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L81:
        zzlw.zzP(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L82:
        zzlw.zzY(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L83:
        zzlw.zzQ(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L84:
        zzlw.zzN(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L85:
        zzlw.zzJ(this.zzc[r7], (List) r4.getObject(r17, r6), r18, true);
        goto L157
    L86:
        zzlw.zzV(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L87:
        zzlw.zzU(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L88:
        zzlw.zzT(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L89:
        zzlw.zzS(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L90:
        zzlw.zzK(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L91:
        zzlw.zzX(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L92:
        zzlw.zzI(this.zzc[r7], (List) r4.getObject(r17, r6), r18);
        goto L157
    L93:
        zzlw.zzR(this.zzc[r7], (List) r4.getObject(r17, r6), r18, zzE(r7));
        goto L157
    L94:
        zzlw.zzW(this.zzc[r7], (List) r4.getObject(r17, r6), r18);
        goto L157
    L95:
        zzlw.zzH(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L96:
        zzlw.zzL(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L97:
        zzlw.zzM(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L98:
        zzlw.zzP(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L99:
        zzlw.zzY(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L100:
        zzlw.zzQ(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L101:
        zzlw.zzN(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
        goto L157
    L102:
        zzlw.zzJ(this.zzc[r7], (List) r4.getObject(r17, r6), r18, false);
    L157:
        r7 = r7 + 3;
        r5 = 1048575;
        goto L5
    L17:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzq(r12, r4.getObject(r17, r6), zzE(r7));
        goto L157
    L20:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzC(r12, zzC(r17, r6));
        goto L157
    L23:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzA(r12, zzr(r17, r6));
        goto L157
    L26:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzy(r12, zzC(r17, r6));
        goto L157
    L29:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzw(r12, zzr(r17, r6));
        goto L157
    L32:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzi(r12, zzr(r17, r6));
        goto L157
    L35:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzH(r12, zzr(r17, r6));
        goto L157
    L38:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzd(r12, (zzjb) r4.getObject(r17, r6));
        goto L157
    L41:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzv(r12, r4.getObject(r17, r6), zzE(r7));
        goto L157
    L44:
        if (zzR(r17, r12, r7) == false) goto L157;
        zzT(r12, r4.getObject(r17, r6), r18);
        goto L157
    L47:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzb(r12, zzS(r17, r6));
        goto L157
    L50:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzk(r12, zzr(r17, r6));
        goto L157
    L53:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzm(r12, zzC(r17, r6));
        goto L157
    L56:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzr(r12, zzr(r17, r6));
        goto L157
    L59:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzJ(r12, zzC(r17, r6));
        goto L157
    L62:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzt(r12, zzC(r17, r6));
        goto L157
    L65:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzo(r12, zzo(r17, r6));
        goto L157
    L68:
        if (zzR(r17, r12, r7) == false) goto L157;
        r18.zzf(r12, zzn(r17, r6));
        goto L157
    L104:
        if ((r8 & r16) == 0) goto L157;
        r18.zzq(r12, r4.getObject(r17, r6), zzE(r7));
        goto L157
    L107:
        if ((r8 & r16) == 0) goto L157;
        r18.zzC(r12, r4.getLong(r17, r6));
        goto L157
    L110:
        if ((r8 & r16) == 0) goto L157;
        r18.zzA(r12, r4.getInt(r17, r6));
        goto L157
    L113:
        if ((r8 & r16) == 0) goto L157;
        r18.zzy(r12, r4.getLong(r17, r6));
        goto L157
    L116:
        if ((r8 & r16) == 0) goto L157;
        r18.zzw(r12, r4.getInt(r17, r6));
        goto L157
    L119:
        if ((r8 & r16) == 0) goto L157;
        r18.zzi(r12, r4.getInt(r17, r6));
        goto L157
    L122:
        if ((r8 & r16) == 0) goto L157;
        r18.zzH(r12, r4.getInt(r17, r6));
        goto L157
    L125:
        if ((r8 & r16) == 0) goto L157;
        r18.zzd(r12, (zzjb) r4.getObject(r17, r6));
        goto L157
    L128:
        if ((r8 & r16) == 0) goto L157;
        r18.zzv(r12, r4.getObject(r17, r6), zzE(r7));
        goto L157
    L131:
        if ((r8 & r16) == 0) goto L157;
        zzT(r12, r4.getObject(r17, r6), r18);
        goto L157
    L134:
        if ((r8 & r16) == 0) goto L157;
        r18.zzb(r12, zzmv.zzw(r17, r6));
        goto L157
    L137:
        if ((r8 & r16) == 0) goto L157;
        r18.zzk(r12, r4.getInt(r17, r6));
        goto L157
    L140:
        if ((r8 & r16) == 0) goto L157;
        r18.zzm(r12, r4.getLong(r17, r6));
        goto L157
    L143:
        if ((r8 & r16) == 0) goto L157;
        r18.zzr(r12, r4.getInt(r17, r6));
        goto L157
    L146:
        if ((r8 & r16) == 0) goto L157;
        r18.zzJ(r12, r4.getLong(r17, r6));
        goto L157
    L149:
        if ((r8 & r16) == 0) goto L157;
        r18.zzt(r12, r4.getLong(r17, r6));
        goto L157
    L152:
        if ((r8 & r16) == 0) goto L157;
        r18.zzo(r12, zzmv.zzb(r17, r6));
        goto L157
    L155:
        if ((r8 & r16) == 0) goto L157;
        r18.zzf(r12, zzmv.zza(r17, r6));
        goto L157
    L12:
        r16 = 0;
        goto L13
    L158:
        zzml r19 = this.zzn;
        r19.zzi(r19.zzc(r17), r18);
        return;
    L160:
        this.zzo.zza(r17);
        throw null;
    }

    private final void zzM(zznd r1, int r2, Object r3, int r4) throws IOException {
        if (r3 != null) goto L4;
        return;
    L4:
        zzlc r5 = (zzlc) zzF(r4);
        throw null;
    }

    private final boolean zzN(Object r1, Object r2, int r3) {
        if (zzO(r1, r3) != zzO(r2, r3)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzO(Object r10, int r11) {
        int r0 = zzy(r11);
        long r2 = r0 & 1048575;
        if (r2 != 1048575) goto L89;
        int r12 = zzB(r11);
        long r1 = r12 & 1048575;
        switch(zzA(r12)) {
            case 0: goto L85;
            case 1: goto L81;
            case 2: goto L77;
            case 3: goto L73;
            case 4: goto L69;
            case 5: goto L65;
            case 6: goto L61;
            case 7: goto L59;
            case 8: goto L44;
            case 9: goto L41;
            case 10: goto L37;
            case 11: goto L33;
            case 12: goto L29;
            case 13: goto L25;
            case 14: goto L21;
            case 15: goto L17;
            case 16: goto L13;
            case 17: goto L9;
            default: goto L7;
        };
    L44:
        Object r13 = zzmv.zzf(r10, r1);
        if ((r13 instanceof String) == false) goto L51;
        if (((String) r13).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r13 instanceof zzjb) == false) goto L57;
        if (zzjb.zzb.equals(r13) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzmv.zzf(r10, r1) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzmv.zzd(r10, r1) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzmv.zzc(r10, r1) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzmv.zzd(r10, r1) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzmv.zzc(r10, r1) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzmv.zzc(r10, r1) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzmv.zzc(r10, r1) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzjb.zzb.equals(zzmv.zzf(r10, r1)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzmv.zzf(r10, r1) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzmv.zzw(r10, r1);
    L61:
        if (zzmv.zzc(r10, r1) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzmv.zzd(r10, r1) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzmv.zzc(r10, r1) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzmv.zzd(r10, r1) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzmv.zzd(r10, r1) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzmv.zzb(r10, r1)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzmv.zza(r10, r1)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzmv.zzc(r10, r2) & (1 << (r0 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzP(Object r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return zzO(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzQ(Object r2, int r3, zzlu r4) {
        return r4.zzk(zzmv.zzf(r2, r3 & 1048575));
    }

    private final boolean zzR(Object r3, int r4, int r5) {
        if (zzmv.zzc(r3, zzy(r5) & 1048575) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzS(Object r0, long r1) {
        return ((Boolean) zzmv.zzf(r0, r1)).booleanValue();
    }

    private static final void zzT(int r1, Object r2, zznd r3) throws IOException {
        if ((r2 instanceof String) == false) goto L6;
        r3.zzF(r1, (String) r2);
        return;
    L6:
        r3.zzd(r1, (zzjb) r2);
    }

    static zzmm zzd(Object r2) {
        zzkc r3 = (zzkc) r2;
        zzmm r0 = r3.zzc;
        if (r0 != zzmm.zzc()) goto L6;
        zzmm r1 = zzmm.zze();
        r3.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    static zzlm zzl(Class r6, zzlg r7, zzlo r8, zzkx r9, zzml r10, zzjp r11, zzle r12) {
        if ((r7 instanceof zzlt) == true) goto L5;
        zzmi r13 = (zzmi) r7;
        throw null;
    L5:
        return zzm((zzlt) r7, r8, r9, r10, r11, r12);
    }

    static zzlm zzm(zzlt r34, zzlo r35, zzkx r36, zzml r37, zzjp r38, zzle r39) {
        if (r34.zzc() != 2) goto L5;
        boolean r10 = true;
    L6:
        String r0 = r34.zzd();
        int r3 = r0.length();
        char r5 = 55296;
        if (r0.charAt(0) < 55296) goto L12;
        int r4 = 1;
    L9:
        int r6 = r4 + 1;
        if (r0.charAt(r4) < 55296) goto L13;
        r4 = r6;
    L13:
        int r7 = r6 + 1;
        int r8 = r0.charAt(r6);
        if (r8 < 55296) goto L20;
        int r9 = r8 & 8191;
        int r11 = 13;
    L16:
        int r12 = r7 + 1;
        char r13 = r0.charAt(r7);
        if (r13 < 55296) goto L19;
        r9 = r9 | ((r13 & 8191) << r11);
        r11 = r11 + 13;
        r7 = r12;
        goto L16
    L19:
        r8 = r9 | (r13 << r11);
        r7 = r12;
    L20:
        if (r8 != 0) goto L22;
        int[] r14 = zza;
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
        int r111 = 0;
    L79:
        Unsafe r112 = zzb;
        Object[] r113 = r34.zze();
        Class<?> r1 = r34.zza().getClass();
        int[] r20 = new int[r18 * 3];
        Object[] r114 = new Object[r18 + r18];
        int r21 = r110 + r17;
        int r22 = r110;
        int r23 = r21;
        int r24 = 0;
        int r25 = 0;
    L80:
        if (r7 >= r3) goto L193;
        int r26 = r7 + 1;
        int r27 = r0.charAt(r7);
        if (r27 < r5) goto L88;
        int r28 = r27 & 8191;
        int r2 = r26;
        int r29 = 13;
    L84:
        int r210 = r2 + 1;
        char r30 = r0.charAt(r2);
        if (r30 < r5) goto L87;
        r28 = r28 | ((r30 & 8191) << r29);
        r29 = r29 + 13;
        r2 = r210;
        goto L84
    L87:
        r27 = r28 | (r30 << r29);
        int r31 = r210;
    L89:
        int r211 = r31 + 1;
        int r32 = r0.charAt(r31);
        if (r32 < r5) goto L96;
        int r33 = r32 & 8191;
        int r40 = r211;
        int r212 = 13;
    L92:
        int r213 = r40 + 1;
        char r41 = r0.charAt(r40);
        int r214 = r3;
        if (r41 < 55296) goto L95;
        r33 = r33 | ((r41 & 8191) << r212);
        r212 = r212 + 13;
        r40 = r213;
        r3 = r214;
        goto L92
    L95:
        r32 = r33 | (r41 << r212);
        int r42 = r213;
    L97:
        int r43 = r32 & 255;
        int r215 = r110;
        if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L101;
        r14[r25] = r24;
        r25 = r25 + 1;
    L101:
        if (r43 < 51) goto L130;
        int r115 = r42 + 1;
        int r44 = r0.charAt(r42);
        if (r44 < 55296) goto L109;
        int r45 = r44 & 8191;
        int r116 = r115;
        int r216 = 13;
    L105:
        int r310 = r116 + 1;
        char r117 = r0.charAt(r116);
        int r311 = r19;
        if (r117 < 55296) goto L108;
        r45 = r45 | ((r117 & 8191) << r216);
        r216 = r216 + 13;
        r116 = r310;
        r19 = r311;
        goto L105
    L108:
        r44 = r45 | (r117 << r216);
        int r118 = r310;
    L110:
        int r119 = r43 - 51;
        int r217 = r118;
        if (r119 != 9) goto L113;
    L119:
        int r120 = r24 / 3;
        int r121 = r111 + 1;
        r114[(r120 + r120) + 1] = r113[r111];
    L120:
        r111 = r121;
    L121:
        int r46 = r44 + r44;
        Object r122 = r113[r46];
        if ((r122 instanceof Field) == false) goto L124;
        Field r123 = (Field) r122;
    L125:
        int r47 = (int) r112.objectFieldOffset(r123);
        int r48 = r46 + 1;
        Object r49 = r113[r48];
        if ((r49 instanceof Field) == false) goto L128;
        Field r50 = (Field) r49;
    L129:
        int r51 = (int) r112.objectFieldOffset(r50);
        r0 = r0;
        r1 = r1;
        int r52 = r51;
        int r53 = r47;
        int r54 = 0;
    L184:
        int r55 = r24 + 1;
        r20[r24] = r27;
        int r56 = r55 + 1;
        if ((r32 & 512) == 0) goto L187;
        int r57 = 536870912;
    L189:
        if ((r32 & 256) == 0) goto L191;
        int r58 = 268435456;
    L192:
        r20[r55] = ((r58 | r57) | (r43 << 20)) | r53;
        r24 = r56 + 1;
        r20[r56] = (r54 << 20) | r52;
        r1 = r1;
        r16 = r16;
        r110 = r215;
        r7 = r217;
        r3 = r214;
        r114 = r114;
        r0 = r0;
        r20 = r20;
        r19 = r311;
        r5 = 55296;
        goto L80
    L191:
        r58 = 0;
        goto L192
    L187:
        r57 = 0;
        goto L189
    L128:
        r50 = zzG(r1, (String) r49);
        r113[r48] = r50;
        goto L129
    L124:
        r123 = zzG(r1, (String) r122);
        r113[r46] = r123;
        goto L125
    L113:
        if (r119 == 17) goto L119;
        if (r119 != 12) goto L121;
        if (r10 == true) goto L121;
        int r124 = r24 / 3;
        r121 = r111 + 1;
        r114[(r124 + r124) + 1] = r113[r111];
        goto L120
    L109:
        r311 = r19;
        r118 = r115;
        goto L110
    L130:
        r311 = r19;
        int r59 = r111 + 1;
        Field r60 = zzG(r1, (String) r113[r111]);
        if (r43 != 9) goto L133;
    L158:
        int r125 = r24 / 3;
        r114[(r125 + r125) + 1] = r60.getType();
    L159:
        int r126 = r59;
    L160:
        r53 = (int) r112.objectFieldOffset(r60);
        if ((r32 & 4096) == 4096) goto L163;
    L177:
        r217 = r42;
        r52 = 1048575;
        r54 = 0;
    L179:
        if (r43 >= 18) goto L181;
    L183:
        r111 = r126;
        goto L184
    L181:
        if (r43 > 49) goto L183;
        r14[r23] = r53;
        r23 = r23 + 1;
        goto L183
    L163:
        if (r43 > 17) goto L177;
        int r61 = r42 + 1;
        int r62 = r0.charAt(r42);
        if (r62 < 55296) goto L171;
        int r63 = r62 & 8191;
        int r218 = 13;
    L167:
        r217 = r61 + 1;
        char r64 = r0.charAt(r61);
        if (r64 < 55296) goto L170;
        r63 = r63 | ((r64 & 8191) << r218);
        r218 = r218 + 13;
        r61 = r217;
        goto L167
    L170:
        r62 = r63 | (r64 << r218);
    L172:
        int r65 = (r15 + r15) + (r62 / 32);
        Object r127 = r113[r65];
        if ((r127 instanceof Field) == false) goto L175;
        Field r128 = (Field) r127;
    L176:
        r52 = (int) r112.objectFieldOffset(r128);
        r54 = r62 % 32;
        goto L179
    L175:
        r128 = zzG(r1, (String) r127);
        r113[r65] = r128;
        goto L176
    L171:
        r217 = r61;
        goto L172
    L133:
        if (r43 == 17) goto L158;
        if (r43 != 27) goto L138;
    L156:
        int r129 = r24 / 3;
        int r219 = r59 + 1;
        r114[(r129 + r129) + 1] = r113[r59];
    L157:
        r126 = r219;
        goto L160
    L138:
        if (r43 == 49) goto L156;
        if (r43 != 12) goto L143;
    L154:
        if (r10 == true) goto L159;
        int r130 = r24 / 3;
        r219 = r59 + 1;
        r114[(r130 + r130) + 1] = r113[r59];
        goto L157
    L143:
        if (r43 == 30) goto L154;
        if (r43 == 44) goto L154;
        if (r43 != 50) goto L159;
        int r131 = r22 + 1;
        r14[r22] = r24;
        int r220 = r24 / 3;
        int r221 = r220 + r220;
        int r222 = r59 + 1;
        r114[r221] = r113[r59];
        if ((r32 & 2048) == 0) goto L153;
        r59 = r222 + 1;
        r114[r221 + 1] = r113[r222];
        r22 = r131;
        goto L159
    L153:
        r22 = r131;
        r126 = r222;
        goto L160
    L96:
        r214 = r3;
        r42 = r211;
        goto L97
    L88:
        r31 = r26;
        goto L89
    L193:
        int r223 = r110;
        return new zzlm(r20, r114, r16, r19, r34.zza(), r10, false, r14, r223, r21, r35, r36, r37, r38, r39, null);
    L22:
        int r66 = r7 + 1;
        int r67 = r0.charAt(r7);
        if (r67 < 55296) goto L29;
        int r68 = r67 & 8191;
        int r69 = 13;
    L25:
        int r70 = r66 + 1;
        char r71 = r0.charAt(r66);
        if (r71 < 55296) goto L28;
        r68 = r68 | ((r71 & 8191) << r69);
        r69 = r69 + 13;
        r66 = r70;
        goto L25
    L28:
        r67 = r68 | (r71 << r69);
        r66 = r70;
    L29:
        int r72 = r66 + 1;
        int r73 = r0.charAt(r66);
        if (r73 < 55296) goto L36;
        int r74 = r73 & 8191;
        int r75 = 13;
    L32:
        int r132 = r72 + 1;
        char r76 = r0.charAt(r72);
        if (r76 < 55296) goto L35;
        r74 = r74 | ((r76 & 8191) << r75);
        r75 = r75 + 13;
        r72 = r132;
        goto L32
    L35:
        r73 = r74 | (r76 << r75);
        r72 = r132;
    L36:
        int r77 = r72 + 1;
        r16 = r0.charAt(r72);
        if (r16 < 55296) goto L43;
        int r78 = r16 & 8191;
        int r133 = 13;
    L39:
        int r134 = r77 + 1;
        char r79 = r0.charAt(r77);
        if (r79 < 55296) goto L42;
        r78 = r78 | ((r79 & 8191) << r133);
        r133 = r133 + 13;
        r77 = r134;
        goto L39
    L42:
        r16 = r78 | (r79 << r133);
        r77 = r134;
    L43:
        int r135 = r77 + 1;
        int r80 = r0.charAt(r77);
        if (r80 < 55296) goto L50;
        int r81 = r80 & 8191;
        int r136 = 13;
    L46:
        int r137 = r135 + 1;
        char r138 = r0.charAt(r135);
        if (r138 < 55296) goto L49;
        r81 = r81 | ((r138 & 8191) << r136);
        r136 = r136 + 13;
        r135 = r137;
        goto L46
    L49:
        r80 = r81 | (r138 << r136);
        r135 = r137;
    L50:
        int r139 = r135 + 1;
        r18 = r0.charAt(r135);
        if (r18 < 55296) goto L57;
        int r140 = r18 & 8191;
        int r141 = 13;
    L53:
        int r142 = r139 + 1;
        char r143 = r0.charAt(r139);
        if (r143 < 55296) goto L56;
        r140 = r140 | ((r143 & 8191) << r141);
        r141 = r141 + 13;
        r139 = r142;
        goto L53
    L56:
        r18 = r140 | (r143 << r141);
        r139 = r142;
    L57:
        int r144 = r139 + 1;
        int r145 = r0.charAt(r139);
        if (r145 < 55296) goto L64;
        int r146 = r145 & 8191;
        int r147 = 13;
    L60:
        int r148 = r144 + 1;
        char r149 = r0.charAt(r144);
        if (r149 < 55296) goto L63;
        r146 = r146 | ((r149 & 8191) << r147);
        r147 = r147 + 13;
        r144 = r148;
        goto L60
    L63:
        r145 = r146 | (r149 << r147);
        r144 = r148;
    L64:
        int r150 = r144 + 1;
        int r151 = r0.charAt(r144);
        if (r151 < 55296) goto L71;
        int r152 = r151 & 8191;
        int r153 = 13;
    L67:
        int r154 = r150 + 1;
        char r155 = r0.charAt(r150);
        if (r155 < 55296) goto L70;
        r152 = r152 | ((r155 & 8191) << r153);
        r153 = r153 + 13;
        r150 = r154;
        goto L67
    L70:
        r151 = r152 | (r155 << r153);
        r150 = r154;
    L71:
        int r156 = r150 + 1;
        r110 = r0.charAt(r150);
        if (r110 < 55296) goto L78;
        int r157 = r110 & 8191;
        int r158 = 13;
    L74:
        int r159 = r156 + 1;
        char r160 = r0.charAt(r156);
        if (r160 < 55296) goto L77;
        r157 = r157 | ((r160 & 8191) << r158);
        r158 = r158 + 13;
        r156 = r159;
        goto L74
    L77:
        r110 = r157 | (r160 << r158);
        r156 = r159;
    L78:
        r14 = new int[(r110 + r145) + r151];
        r111 = (r67 + r67) + r73;
        r15 = r67;
        r7 = r156;
        int r312 = r145;
        r19 = r80;
        r17 = r312;
        goto L79
    L12:
        r6 = 1;
        goto L13
    L5:
        r10 = false;
        goto L6
    }

    private static double zzn(Object r0, long r1) {
        return ((Double) zzmv.zzf(r0, r1)).doubleValue();
    }

    private static float zzo(Object r0, long r1) {
        return ((Float) zzmv.zzf(r0, r1)).floatValue();
    }

    private final int zzp(Object r17) {
        Unsafe r2 = zzb;
        int r3 = 1048575;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 1048575;
    L4:
        if (r5 >= this.zzc.length) goto L199;
        int r9 = zzB(r5);
        int[] r10 = this.zzc;
        int r11 = r10[r5];
        int r12 = zzA(r9);
        if (r12 > 17) goto L10;
        int r13 = r10[r5 + 2];
        int r14 = r13 & r3;
        int r15 = 1 << (r13 >>> 20);
        if (r14 == r8) goto L11;
        r7 = r2.getInt(r17, r14);
        r8 = r14;
    L11:
        long r4 = r9 & r3;
        switch(r12) {
            case 0: goto L196;
            case 1: goto L193;
            case 2: goto L190;
            case 3: goto L187;
            case 4: goto L182;
            case 5: goto L179;
            case 6: goto L176;
            case 7: goto L173;
            case 8: goto L167;
            case 9: goto L164;
            case 10: goto L160;
            case 11: goto L156;
            case 12: goto L153;
            case 13: goto L150;
            case 14: goto L147;
            case 15: goto L144;
            case 16: goto L141;
            case 17: goto L138;
            case 18: goto L135;
            case 19: goto L134;
            case 20: goto L133;
            case 21: goto L132;
            case 22: goto L131;
            case 23: goto L135;
            case 24: goto L134;
            case 25: goto L130;
            case 26: goto L127;
            case 27: goto L126;
            case 28: goto L125;
            case 29: goto L124;
            case 30: goto L123;
            case 31: goto L122;
            case 32: goto L121;
            case 33: goto L120;
            case 34: goto L119;
            case 35: goto L114;
            case 36: goto L111;
            case 37: goto L108;
            case 38: goto L105;
            case 39: goto L102;
            case 40: goto L99;
            case 41: goto L96;
            case 42: goto L93;
            case 43: goto L90;
            case 44: goto L87;
            case 45: goto L84;
            case 46: goto L81;
            case 47: goto L78;
            case 48: goto L75;
            case 49: goto L74;
            case 50: goto L73;
            case 51: goto L71;
            case 52: goto L68;
            case 53: goto L65;
            case 54: goto L62;
            case 55: goto L59;
            case 56: goto L56;
            case 57: goto L53;
            case 58: goto L50;
            case 59: goto L44;
            case 60: goto L41;
            case 61: goto L37;
            case 62: goto L33;
            case 63: goto L30;
            case 64: goto L27;
            case 65: goto L24;
            case 66: goto L21;
            case 67: goto L18;
            case 68: goto L15;
            default: goto L198;
        };
    L73:
        zzle.zza(r11, r2.getObject(r17, r4), zzF(r5));
        goto L198
    L74:
        int r16 = zzlw.zzj(r11, (List) r2.getObject(r17, r4), zzE(r5));
    L128:
        r6 = r6 + r16;
        goto L198
    L75:
        int r18 = zzlw.zzt((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L116:
        int r19 = zzjj.zzz(r11) + zzjj.zzA(r18);
    L117:
        int r20 = r19 + r18;
    L118:
        r6 = r6 + r20;
        goto L198
    L78:
        r18 = zzlw.zzr((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L81:
        r18 = zzlw.zzi((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L84:
        r18 = zzlw.zzg((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L87:
        r18 = zzlw.zze((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L90:
        r18 = zzlw.zzw((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L93:
        r18 = zzlw.zzb((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L96:
        r18 = zzlw.zzg((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L99:
        r18 = zzlw.zzi((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L102:
        r18 = zzlw.zzl((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L105:
        r18 = zzlw.zzy((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L108:
        r18 = zzlw.zzn((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L111:
        r18 = zzlw.zzg((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L114:
        r18 = zzlw.zzi((List) r2.getObject(r17, r4));
        if (r18 <= 0) goto L198;
    L119:
        r16 = zzlw.zzs(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L120:
        r16 = zzlw.zzq(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L121:
        r16 = zzlw.zzh(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L122:
        r16 = zzlw.zzf(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L123:
        r16 = zzlw.zzd(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L124:
        r16 = zzlw.zzv(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L125:
        r16 = zzlw.zzc(r11, (List) r2.getObject(r17, r4));
        goto L128
    L126:
        r16 = zzlw.zzp(r11, (List) r2.getObject(r17, r4), zzE(r5));
        goto L128
    L127:
        r16 = zzlw.zzu(r11, (List) r2.getObject(r17, r4));
        goto L128
    L130:
        int r21 = zzlw.zza(r11, (List) r2.getObject(r17, r4), false);
    L136:
        r6 = r6 + r21;
        goto L198
    L131:
        r21 = zzlw.zzk(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L132:
        r21 = zzlw.zzx(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L133:
        r21 = zzlw.zzm(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L134:
        r21 = zzlw.zzf(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L135:
        r21 = zzlw.zzh(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L15:
        if (zzR(r17, r11, r5) == false) goto L198;
        r16 = zzjj.zzu(r11, (zzlj) r2.getObject(r17, r4), zzE(r5));
        goto L128
    L18:
        if (zzR(r17, r11, r5) == false) goto L198;
        long r22 = zzC(r17, r4);
        r6 = r6 + (zzjj.zzA(r11 << 3) + zzjj.zzB((r22 >> 63) ^ (r22 + r22)));
        goto L198
    L21:
        if (zzR(r17, r11, r5) == false) goto L198;
        int r23 = zzr(r17, r4);
        r19 = zzjj.zzA(r11 << 3);
        int r24 = (r23 >> 31) ^ (r23 + r23);
    L35:
        r18 = zzjj.zzA(r24);
        goto L117
    L24:
        if (zzR(r17, r11, r5) == false) goto L198;
    L72:
        r16 = zzjj.zzA(r11 << 3) + 8;
        goto L128
    L27:
        if (zzR(r17, r11, r5) == false) goto L198;
    L69:
        r16 = zzjj.zzA(r11 << 3) + 4;
        goto L128
    L30:
        if (zzR(r17, r11, r5) == false) goto L198;
    L60:
        int r25 = zzr(r17, r4);
        r19 = zzjj.zzA(r11 << 3);
        r18 = zzjj.zzv(r25);
        goto L117
    L33:
        if (zzR(r17, r11, r5) == false) goto L198;
        r24 = zzr(r17, r4);
        r19 = zzjj.zzA(r11 << 3);
        goto L35
    L37:
        if (zzR(r17, r11, r5) == false) goto L198;
        Object r26 = r2.getObject(r17, r4);
    L39:
        int r27 = zzjj.zzA(r11 << 3);
        int r28 = ((zzjb) r26).zzd();
        r20 = r27 + (zzjj.zzA(r28) + r28);
        goto L118
    L41:
        if (zzR(r17, r11, r5) == false) goto L198;
        r16 = zzlw.zzo(r11, r2.getObject(r17, r4), zzE(r5));
        goto L128
    L44:
        if (zzR(r17, r11, r5) == false) goto L198;
        r26 = r2.getObject(r17, r4);
        if ((r26 instanceof zzjb) == true) goto L39;
        r19 = zzjj.zzA(r11 << 3);
        r18 = zzjj.zzy((String) r26);
        goto L117
    L50:
        if (zzR(r17, r11, r5) == false) goto L198;
        r16 = zzjj.zzA(r11 << 3) + 1;
        goto L128
    L53:
        if (zzR(r17, r11, r5) == false) goto L198;
    L56:
        if (zzR(r17, r11, r5) == false) goto L198;
    L59:
        if (zzR(r17, r11, r5) == false) goto L198;
    L62:
        if (zzR(r17, r11, r5) == false) goto L198;
    L66:
        r6 = r6 + (zzjj.zzA(r11 << 3) + zzjj.zzB(zzC(r17, r4)));
        goto L198
    L65:
        if (zzR(r17, r11, r5) == false) goto L198;
    L68:
        if (zzR(r17, r11, r5) == false) goto L198;
    L71:
        if (zzR(r17, r11, r5) == false) goto L198;
    L138:
        if ((r7 & r15) == 0) goto L198;
        r21 = zzjj.zzu(r11, (zzlj) r2.getObject(r17, r4), zzE(r5));
        goto L136
    L141:
        if ((r15 & r7) == 0) goto L198;
        long r29 = r2.getLong(r17, r4);
        r6 = r6 + (zzjj.zzA(r11 << 3) + zzjj.zzB((r29 >> 63) ^ (r29 + r29)));
        goto L198
    L144:
        if ((r7 & r15) == 0) goto L198;
        int r30 = r2.getInt(r17, r4);
        int r31 = zzjj.zzA(r11 << 3);
        int r32 = (r30 >> 31) ^ (r30 + r30);
    L158:
        int r33 = zzjj.zzA(r32);
    L184:
        int r34 = r31 + r33;
    L185:
        r6 = r6 + r34;
        goto L198
    L147:
        if ((r7 & r15) == 0) goto L198;
    L197:
        r21 = zzjj.zzA(r11 << 3) + 8;
        goto L136
    L150:
        if ((r7 & r15) == 0) goto L198;
    L194:
        r21 = zzjj.zzA(r11 << 3) + 4;
        goto L136
    L153:
        if ((r7 & r15) == 0) goto L198;
    L183:
        int r35 = r2.getInt(r17, r4);
        r31 = zzjj.zzA(r11 << 3);
        r33 = zzjj.zzv(r35);
        goto L184
    L156:
        if ((r7 & r15) == 0) goto L198;
        r32 = r2.getInt(r17, r4);
        r31 = zzjj.zzA(r11 << 3);
        goto L158
    L160:
        if ((r7 & r15) == 0) goto L198;
        Object r36 = r2.getObject(r17, r4);
    L162:
        int r37 = zzjj.zzA(r11 << 3);
        int r38 = ((zzjb) r36).zzd();
        r34 = r37 + (zzjj.zzA(r38) + r38);
        goto L185
    L164:
        if ((r7 & r15) == 0) goto L198;
        r21 = zzlw.zzo(r11, r2.getObject(r17, r4), zzE(r5));
        goto L136
    L167:
        if ((r7 & r15) == 0) goto L198;
        r36 = r2.getObject(r17, r4);
        if ((r36 instanceof zzjb) == true) goto L162;
        r31 = zzjj.zzA(r11 << 3);
        r33 = zzjj.zzy((String) r36);
        goto L184
    L173:
        if ((r7 & r15) == 0) goto L198;
        r21 = zzjj.zzA(r11 << 3) + 1;
        goto L136
    L176:
        if ((r7 & r15) == 0) goto L198;
    L179:
        if ((r7 & r15) == 0) goto L198;
    L182:
        if ((r7 & r15) == 0) goto L198;
    L187:
        if ((r7 & r15) == 0) goto L198;
    L191:
        r6 = r6 + (zzjj.zzA(r11 << 3) + zzjj.zzB(r2.getLong(r17, r4)));
        goto L198
    L190:
        if ((r7 & r15) == 0) goto L198;
    L193:
        if ((r7 & r15) == 0) goto L198;
    L196:
        if ((r7 & r15) != 0) goto L197;
    L198:
        r5 = r5 + 3;
        r3 = 1048575;
        goto L4
    L10:
        r15 = 0;
        goto L11
    L199:
        zzml r39 = this.zzn;
        int r40 = r6 + r39.zza(r39.zzc(r17));
        if (this.zzh == true) goto L202;
        return r40;
    L202:
        this.zzo.zza(r17);
        throw null;
    }

    private final int zzq(Object r12) {
        Unsafe r0 = zzb;
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= this.zzc.length) goto L194;
        int r4 = zzB(r2);
        int r5 = zzA(r4);
        int r6 = this.zzc[r2];
        long r7 = r4 & 1048575;
        if (r5 < zzju.zzJ.zza()) goto L11;
        if (r5 > zzju.zzW.zza()) goto L11;
        int r8 = this.zzc[r2 + 2];
    L11:
        switch(r5) {
            case 0: goto L191;
            case 1: goto L188;
            case 2: goto L184;
            case 3: goto L181;
            case 4: goto L175;
            case 5: goto L172;
            case 6: goto L169;
            case 7: goto L166;
            case 8: goto L160;
            case 9: goto L157;
            case 10: goto L153;
            case 11: goto L148;
            case 12: goto L145;
            case 13: goto L142;
            case 14: goto L139;
            case 15: goto L135;
            case 16: goto L131;
            case 17: goto L128;
            case 18: goto L125;
            case 19: goto L124;
            case 20: goto L123;
            case 21: goto L122;
            case 22: goto L121;
            case 23: goto L125;
            case 24: goto L124;
            case 25: goto L120;
            case 26: goto L119;
            case 27: goto L118;
            case 28: goto L117;
            case 29: goto L116;
            case 30: goto L115;
            case 31: goto L124;
            case 32: goto L125;
            case 33: goto L114;
            case 34: goto L113;
            case 35: goto L110;
            case 36: goto L107;
            case 37: goto L104;
            case 38: goto L101;
            case 39: goto L98;
            case 40: goto L95;
            case 41: goto L92;
            case 42: goto L89;
            case 43: goto L86;
            case 44: goto L83;
            case 45: goto L80;
            case 46: goto L77;
            case 47: goto L74;
            case 48: goto L71;
            case 49: goto L70;
            case 50: goto L69;
            case 51: goto L67;
            case 52: goto L64;
            case 53: goto L61;
            case 54: goto L58;
            case 55: goto L55;
            case 56: goto L52;
            case 57: goto L49;
            case 58: goto L46;
            case 59: goto L41;
            case 60: goto L38;
            case 61: goto L35;
            case 62: goto L32;
            case 63: goto L29;
            case 64: goto L26;
            case 65: goto L23;
            case 66: goto L20;
            case 67: goto L17;
            case 68: goto L14;
            default: goto L193;
        };
    L69:
        zzle.zza(r6, zzmv.zzf(r12, r7), zzF(r2));
        goto L193
    L70:
        int r9 = zzlw.zzj(r6, (List) zzmv.zzf(r12, r7), zzE(r2));
    L126:
        r3 = r3 + r9;
        goto L193
    L71:
        int r10 = zzlw.zzt((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L112:
        int r11 = zzjj.zzz(r6) + zzjj.zzA(r10);
    L178:
        int r13 = r11 + r10;
    L179:
        r3 = r3 + r13;
        goto L193
    L74:
        r10 = zzlw.zzr((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L77:
        r10 = zzlw.zzi((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L80:
        r10 = zzlw.zzg((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L83:
        r10 = zzlw.zze((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L86:
        r10 = zzlw.zzw((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L89:
        r10 = zzlw.zzb((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L92:
        r10 = zzlw.zzg((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L95:
        r10 = zzlw.zzi((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L98:
        r10 = zzlw.zzl((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L101:
        r10 = zzlw.zzy((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L104:
        r10 = zzlw.zzn((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L107:
        r10 = zzlw.zzg((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L110:
        r10 = zzlw.zzi((List) r0.getObject(r12, r7));
        if (r10 <= 0) goto L193;
    L113:
        r9 = zzlw.zzs(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L114:
        r9 = zzlw.zzq(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L115:
        r9 = zzlw.zzd(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L116:
        r9 = zzlw.zzv(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L117:
        r9 = zzlw.zzc(r6, (List) zzmv.zzf(r12, r7));
        goto L126
    L118:
        r9 = zzlw.zzp(r6, (List) zzmv.zzf(r12, r7), zzE(r2));
        goto L126
    L119:
        r9 = zzlw.zzu(r6, (List) zzmv.zzf(r12, r7));
        goto L126
    L120:
        r9 = zzlw.zza(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L121:
        r9 = zzlw.zzk(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L122:
        r9 = zzlw.zzx(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L123:
        r9 = zzlw.zzm(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L124:
        r9 = zzlw.zzf(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L125:
        r9 = zzlw.zzh(r6, (List) zzmv.zzf(r12, r7), false);
        goto L126
    L14:
        if (zzR(r12, r6, r2) == false) goto L193;
    L129:
        r9 = zzjj.zzu(r6, (zzlj) zzmv.zzf(r12, r7), zzE(r2));
        goto L126
    L17:
        if (zzR(r12, r6, r2) == false) goto L193;
        long r14 = zzC(r12, r7);
    L133:
        r11 = zzjj.zzA(r6 << 3);
        r10 = zzjj.zzB((r14 >> 63) ^ (r14 + r14));
        goto L178
    L20:
        if (zzR(r12, r6, r2) == false) goto L193;
        int r15 = zzr(r12, r7);
    L137:
        r11 = zzjj.zzA(r6 << 3);
        int r16 = (r15 >> 31) ^ (r15 + r15);
    L151:
        r10 = zzjj.zzA(r16);
        goto L178
    L23:
        if (zzR(r12, r6, r2) == false) goto L193;
    L192:
        r9 = zzjj.zzA(r6 << 3) + 8;
        goto L126
    L26:
        if (zzR(r12, r6, r2) == false) goto L193;
    L189:
        r9 = zzjj.zzA(r6 << 3) + 4;
        goto L126
    L29:
        if (zzR(r12, r6, r2) == false) goto L193;
    L56:
        int r17 = zzr(r12, r7);
    L177:
        r11 = zzjj.zzA(r6 << 3);
        r10 = zzjj.zzv(r17);
        goto L178
    L32:
        if (zzR(r12, r6, r2) == false) goto L193;
        r16 = zzr(r12, r7);
    L150:
        r11 = zzjj.zzA(r6 << 3);
        goto L151
    L35:
        if (zzR(r12, r6, r2) == false) goto L193;
    L154:
        Object r18 = zzmv.zzf(r12, r7);
    L155:
        int r19 = zzjj.zzA(r6 << 3);
        int r20 = ((zzjb) r18).zzd();
        r13 = r19 + (zzjj.zzA(r20) + r20);
        goto L179
    L38:
        if (zzR(r12, r6, r2) == false) goto L193;
    L158:
        r9 = zzlw.zzo(r6, zzmv.zzf(r12, r7), zzE(r2));
        goto L126
    L41:
        if (zzR(r12, r6, r2) == false) goto L193;
        r18 = zzmv.zzf(r12, r7);
        if ((r18 instanceof zzjb) == true) goto L155;
    L164:
        r11 = zzjj.zzA(r6 << 3);
        r10 = zzjj.zzy((String) r18);
        goto L178
    L46:
        if (zzR(r12, r6, r2) == false) goto L193;
    L167:
        r9 = zzjj.zzA(r6 << 3) + 1;
        goto L126
    L49:
        if (zzR(r12, r6, r2) == false) goto L193;
    L52:
        if (zzR(r12, r6, r2) == false) goto L193;
    L55:
        if (zzR(r12, r6, r2) == false) goto L193;
    L58:
        if (zzR(r12, r6, r2) == false) goto L193;
    L62:
        long r21 = zzC(r12, r7);
    L186:
        r3 = r3 + (zzjj.zzA(r6 << 3) + zzjj.zzB(r21));
        goto L193
    L61:
        if (zzR(r12, r6, r2) == false) goto L193;
    L64:
        if (zzR(r12, r6, r2) == false) goto L193;
    L67:
        if (zzR(r12, r6, r2) == false) goto L193;
    L128:
        if (zzO(r12, r2) == false) goto L193;
    L131:
        if (zzO(r12, r2) == false) goto L193;
        r14 = zzmv.zzd(r12, r7);
        goto L133
    L135:
        if (zzO(r12, r2) == false) goto L193;
        r15 = zzmv.zzc(r12, r7);
        goto L137
    L139:
        if (zzO(r12, r2) == false) goto L193;
    L142:
        if (zzO(r12, r2) == false) goto L193;
    L145:
        if (zzO(r12, r2) == false) goto L193;
    L176:
        r17 = zzmv.zzc(r12, r7);
        goto L177
    L148:
        if (zzO(r12, r2) == false) goto L193;
        r16 = zzmv.zzc(r12, r7);
        goto L150
    L153:
        if (zzO(r12, r2) == false) goto L193;
    L157:
        if (zzO(r12, r2) == false) goto L193;
    L160:
        if (zzO(r12, r2) == false) goto L193;
        r18 = zzmv.zzf(r12, r7);
        if ((r18 instanceof zzjb) == false) goto L164;
    L166:
        if (zzO(r12, r2) == false) goto L193;
    L169:
        if (zzO(r12, r2) == false) goto L193;
    L172:
        if (zzO(r12, r2) == false) goto L193;
    L175:
        if (zzO(r12, r2) == false) goto L193;
    L181:
        if (zzO(r12, r2) == false) goto L193;
    L185:
        r21 = zzmv.zzd(r12, r7);
        goto L186
    L184:
        if (zzO(r12, r2) == false) goto L193;
    L188:
        if (zzO(r12, r2) == false) goto L193;
    L191:
        if (zzO(r12, r2) == true) goto L192;
    L193:
        r2 = r2 + 3;
        goto L4
    L194:
        zzml r1 = this.zzn;
        return r3 + r1.zza(r1.zzc(r12));
    }

    private static int zzr(Object r0, long r1) {
        return ((Integer) zzmv.zzf(r0, r1)).intValue();
    }

    private final int zzs(Object r1, byte[] r2, int r3, int r4, int r5, long r6, zzio r8) throws IOException {
        Unsafe r7 = zzb;
        Object r9 = zzF(r5);
        Object r10 = r7.getObject(r1, r6);
        if (((zzld) r10).zze() == true) goto L6;
        zzld r11 = zzld.zza().zzb();
        zzle.zzb(r11, r10);
        r7.putObject(r1, r6, r11);
    L6:
        zzlc r12 = (zzlc) r9;
        throw null;
    }

    private final int zzt(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, zzio r29) throws IOException {
        Unsafe r12 = zzb;
        long r13 = this.zzc[r28 + 2] & 1048575;
        switch(r25) {
            case 51: goto L86;
            case 52: goto L81;
            case 53: goto L78;
            case 54: goto L78;
            case 55: goto L75;
            case 56: goto L71;
            case 57: goto L66;
            case 58: goto L60;
            case 59: goto L46;
            case 60: goto L37;
            case 61: goto L34;
            case 62: goto L75;
            case 63: goto L25;
            case 64: goto L66;
            case 65: goto L71;
            case 66: goto L21;
            case 67: goto L15;
            case 68: goto L6;
            default: goto L112;
        };
    L15:
        if (r23 != 0) goto L113;
        int r2 = zzip.zzm(r18, r19, r29);
        long r3 = zzjf.zzc(r29.zzb);
    L18:
        Object r4 = Long.valueOf(r3);
    L19:
        r12.putObject(r17, r26, r4);
        r12.putInt(r17, r13, r22);
        return r2;
    L113:
        return r19;
    L21:
        if (r23 != 0) goto L114;
        r2 = zzip.zzj(r18, r19, r29);
        int r5 = zzjf.zzb(r29.zza);
    L24:
        r4 = Integer.valueOf(r5);
        goto L19
    L114:
        return r19;
    L25:
        if (r23 != 0) goto L108;
        int r6 = zzip.zzj(r18, r19, r29);
        int r7 = r29.zza;
        zzkg r8 = zzD(r28);
        if (r8 != null) goto L29;
    L32:
        r12.putObject(r17, r26, Integer.valueOf(r7));
        r12.putInt(r17, r13, r22);
    L106:
        return r6;
    L29:
        if (r8.zza(r7) == true) goto L32;
        zzd(r17).zzh(r21, Long.valueOf(r7));
        goto L106
    L108:
        return r19;
    L34:
        if (r23 != 2) goto L115;
        r2 = zzip.zza(r18, r19, r29);
        r4 = r29.zzc;
        goto L19
    L115:
        return r19;
    L37:
        if (r23 != 2) goto L109;
        int r9 = zzip.zzd(zzE(r28), r18, r19, r20, r29);
        if (r12.getInt(r17, r13) != r22) goto L41;
        Object r15 = r12.getObject(r17, r26);
    L42:
        Object r10 = r29.zzc;
        if (r15 == null) goto L50;
        r10 = zzkk.zzg(r15, r10);
    L50:
        r12.putObject(r17, r26, r10);
    L59:
        r12.putInt(r17, r13, r22);
        return r9;
    L41:
        r15 = null;
        goto L42
    L109:
        return r19;
    L46:
        if (r23 != 2) goto L110;
        r9 = zzip.zzj(r18, r19, r29);
        int r11 = r29.zza;
        if (r11 != 0) goto L52;
        r10 = "";
        goto L50
    L52:
        if ((r24 & 536870912) != 0) goto L54;
    L58:
        r12.putObject(r17, r26, new String(r18, r9, r11, zzkk.zzb));
        r9 = r9 + r11;
        goto L59
    L54:
        if (zzna.zzf(r18, r9, r9 + r11) == true) goto L58;
        throw zzkm.zzc();
    L110:
        return r19;
    L60:
        if (r23 != 0) goto L111;
        r2 = zzip.zzm(r18, r19, r29);
        if (r29.zzb == 0) goto L64;
        boolean r16 = true;
    L65:
        r4 = Boolean.valueOf(r16);
        goto L19
    L64:
        r16 = false;
        goto L65
    L111:
        return r19;
    L66:
        if (r23 != 5) goto L116;
        r12.putObject(r17, r26, Integer.valueOf(zzip.zzb(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L116:
        return r19;
    L75:
        if (r23 != 0) goto L118;
        r2 = zzip.zzj(r18, r19, r29);
        r5 = r29.zza;
        goto L24
    L118:
        return r19;
    L78:
        if (r23 != 0) goto L119;
        r2 = zzip.zzm(r18, r19, r29);
        r3 = r29.zzb;
        goto L18
    L119:
        return r19;
    L81:
        if (r23 != 5) goto L120;
        r12.putObject(r17, r26, Float.valueOf(Float.intBitsToFloat(zzip.zzb(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L120:
        return r19;
    L6:
        if (r23 != 3) goto L91;
        r9 = zzip.zzc(zzE(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        if (r12.getInt(r17, r13) != r22) goto L10;
        Object r110 = r12.getObject(r17, r26);
    L11:
        r10 = r29.zzc;
        if (r110 == null) goto L50;
        r10 = zzkk.zzg(r110, r10);
        goto L50
    L10:
        r110 = null;
        goto L11
    L91:
        return r19;
    L71:
        if (r23 != 1) goto L117;
        r12.putObject(r17, r26, Long.valueOf(zzip.zzn(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L117:
        return r19;
    L86:
        if (r23 != 1) goto L121;
        r12.putObject(r17, r26, Double.valueOf(Double.longBitsToDouble(zzip.zzn(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L121:
        return r19;
    L112:
        return r19;
    }

    private final int zzu(Object r31, byte[] r32, int r33, int r34, zzio r35) throws IOException {
        zzlm<T> this = this;
        r31 = r31;
        r32 = r32;
        r34 = r34;
        r35 = r35;
        Unsafe r9 = zzb;
        int r10 = -1;
        int r8 = 1048575;
        int r0 = r33;
        int r1 = -1;
        int r2 = 0;
        int r6 = 0;
        int r7 = 1048575;
    L3:
        if (r0 >= r34) goto L120;
        int r3 = r0 + 1;
        byte r4 = r32[r0];
        if (r4 >= 0) goto L7;
        int r5 = zzip.zzk(r4, r32, r3, r35);
        int r17 = r35.zza;
    L8:
        int r11 = r17 >>> 3;
        int r12 = r17 & 7;
        if (r11 <= r1) goto L11;
        int r13 = this.zzx(r11, r2 / 3);
    L12:
        int r14 = r13;
        if (r14 != r10) goto L15;
        int r15 = r5;
        int r20 = r11;
        Unsafe r28 = r9;
        int r23 = 0;
    L117:
        r0 = zzip.zzi(r17, r32, r15, r34, zzd(r31), r35);
        r1 = r20;
        r2 = r23;
    L118:
        r9 = r28;
    L119:
        r8 = 1048575;
        r10 = -1;
        goto L3
    L15:
        int[] r16 = this.zzc;
        int r18 = r16[r14 + 1];
        int r19 = zzA(r18);
        Unsafe r110 = r9;
        long r21 = r18 & r8;
        if (r19 > 17) goto L86;
        int r22 = r16[r14 + 2];
        int r24 = 1 << (r22 >>> 20);
        int r25 = r22 & 1048575;
        if (r25 == r7) goto L25;
        if (r7 == 1048575) goto L21;
        long r26 = r7;
        Unsafe r27 = r110;
        r27.putInt(r31, r26, r6);
    L22:
        if (r25 == 1048575) goto L24;
        r6 = r27.getInt(r31, r25);
    L24:
        Unsafe r29 = r27;
        r7 = r25;
    L27:
        switch(r19) {
            case 0: goto L80;
            case 1: goto L77;
            case 2: goto L74;
            case 3: goto L74;
            case 4: goto L69;
            case 5: goto L65;
            case 6: goto L62;
            case 7: goto L55;
            case 8: goto L49;
            case 9: goto L43;
            case 10: goto L38;
            case 11: goto L69;
            case 12: goto L35;
            case 13: goto L62;
            case 14: goto L65;
            case 15: goto L32;
            case 16: goto L29;
            default: goto L28;
        };
    L28:
        int r30 = r5;
        int r111 = r7;
        int r112 = r14;
        r20 = r11;
        Unsafe r36 = r29;
    L85:
        r15 = r30;
        r28 = r36;
        r23 = r112;
        r7 = r111;
        goto L117
    L29:
        if (r12 != 0) goto L31;
        int r113 = zzip.zzm(r32, r5, r35);
        r111 = r7;
        r20 = r11;
        r29.putLong(r31, r21, zzjf.zzc(r35.zzb));
        r6 = r6 | r24;
        r9 = r29;
        r2 = r14;
        r0 = r113;
    L84:
        r7 = r111;
        r1 = r20;
        goto L119
    L31:
        r111 = r7;
        r20 = r11;
        r36 = r29;
        r30 = r5;
        r112 = r14;
        goto L85
    L32:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L68;
        r0 = zzip.zzj(r32, r5, r35);
        int r37 = zzjf.zzb(r35.zza);
    L73:
        r36.putInt(r31, r21, r37);
    L83:
        r6 = r6 | r24;
        r9 = r36;
        r2 = r112;
    L68:
        r30 = r5;
        goto L85
    L35:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L68;
        r0 = zzip.zzj(r32, r5, r35);
    L72:
        r37 = r35.zza;
        goto L73
    L38:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 2) goto L68;
        r0 = zzip.zza(r32, r5, r35);
    L41:
        Object r38 = r35.zzc;
    L42:
        r36.putObject(r31, r21, r38);
        goto L83
    L43:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 2) goto L68;
        r0 = zzip.zzd(this.zzE(r112), r32, r5, r34, r35);
        Object r39 = r36.getObject(r31, r21);
        if (r39 != null) goto L48;
        r38 = r35.zzc;
        goto L42
    L48:
        r38 = zzkk.zzg(r39, r35.zzc);
        goto L42
    L49:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 2) goto L68;
        if ((r18 & 536870912) != 0) goto L54;
        r0 = zzip.zzg(r32, r5, r35);
        goto L41
    L54:
        r0 = zzip.zzh(r32, r5, r35);
        goto L41
    L55:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L68;
        r0 = zzip.zzm(r32, r5, r35);
        if (r35.zzb == 0) goto L60;
        boolean r40 = true;
    L61:
        zzmv.zzm(r31, r21, r40);
        goto L83
    L60:
        r40 = false;
        goto L61
    L62:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 5) goto L68;
        r36.putInt(r31, r21, zzip.zzb(r32, r5));
        r0 = r5 + 4;
        goto L83
    L65:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 1) goto L68;
        r36.putLong(r31, r21, zzip.zzn(r32, r5));
        r0 = r5 + 8;
        goto L83
    L69:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L85;
        r0 = zzip.zzj(r32, r30, r35);
        goto L72
    L74:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L85;
        int r114 = zzip.zzm(r32, r30, r35);
        r36.putLong(r31, r21, r35.zzb);
        r6 = r6 | r24;
        r9 = r36;
        r2 = r112;
        r0 = r114;
        goto L84
    L77:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 5) goto L85;
        zzmv.zzp(r31, r21, Float.intBitsToFloat(zzip.zzb(r32, r30)));
        r0 = r30 + 4;
        goto L83
    L80:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 1) goto L85;
        zzmv.zzo(r31, r21, Double.longBitsToDouble(zzip.zzn(r32, r30)));
        r0 = r30 + 8;
        goto L83
    L21:
        r27 = r110;
        goto L22
    L25:
        r29 = r110;
        goto L27
    L86:
        r20 = r11;
        int r41 = r5;
        int r115 = r7;
        if (r19 == 27) goto L89;
        r23 = r14;
        if (r19 > 49) goto L105;
        int r210 = r6;
        int r211 = r115;
        r28 = r110;
        r0 = zzv(r31, r32, r41, r34, r17, r20, r12, r23, r18, r19, r21, r35);
        if (r0 == r41) goto L104;
    L103:
        r1 = r20;
        r2 = r23;
        r6 = r210;
        r7 = r211;
    L104:
        r15 = r0;
    L113:
        r6 = r210;
        r7 = r211;
        goto L117
    L105:
        int r116 = r41;
        r210 = r6;
        r28 = r110;
        r211 = r115;
        if (r19 == 50) goto L108;
        r0 = zzt(r31, r32, r116, r34, r17, r20, r12, r18, r19, r21, r23, r35);
        if (r0 == r116) goto L104;
    L108:
        if (r12 != 2) goto L112;
        r0 = zzs(r31, r32, r116, r34, r23, r21, r35);
        if (r0 == r116) goto L104;
    L112:
        r15 = r116;
        goto L113
    L89:
        if (r12 != 2) goto L98;
        zzkj r42 = (zzkj) r110.getObject(r31, r21);
        if (r42.zzc() == true) goto L97;
        int r43 = r42.size();
        if (r43 != 0) goto L95;
        int r44 = 10;
    L96:
        r42 = r42.zzd(r44);
        r110.putObject(r31, r21, r42);
        goto L97
    L95:
        r44 = r43 + r43;
    L97:
        r0 = zzip.zze(this.zzE(r14), r17, r32, r41, r34, r42, r35);
        r9 = r110;
        r6 = r6;
        r7 = r115;
        r1 = r20;
        r2 = r14;
        goto L119
    L98:
        r23 = r14;
        r116 = r41;
        r210 = r6;
        r28 = r110;
        r211 = r115;
        goto L112
    L11:
        r13 = this.zzw(r11);
        goto L12
    L7:
        r17 = r4;
        r5 = r3;
        goto L8
    L120:
        int r212 = r6;
        Unsafe r213 = r9;
        if (r7 == 1048575) goto L124;
        r213.putInt(r31, r7, r212);
    L124:
        if (r0 != r34) goto L127;
        return r0;
    L127:
        throw zzkm.zze();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01b4 -> B:94:0x0193). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x01f8 -> B:112:0x01cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x026f -> B:151:0x0256). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0149 -> B:63:0x0124). Please report as a decompilation issue!!! */
    private final int zzv(Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, zzio r29) throws IOException {
        int r4 = r18;
        Unsafe r11 = zzb;
        zzkj r12 = (zzkj) r11.getObject(r16, r27);
        if (r12.zzc() == true) goto L10;
        int r13 = r12.size();
        if (r13 != 0) goto L7;
        int r14 = 10;
    L8:
        r12 = r12.zzd(r14);
        r11.putObject(r16, r27, r12);
        goto L10
    L7:
        r14 = r13 + r13;
    L10:
        switch(r26) {
            case 18: goto L234;
            case 19: goto L217;
            case 20: goto L202;
            case 21: goto L202;
            case 22: goto L196;
            case 23: goto L179;
            case 24: goto L162;
            case 25: goto L136;
            case 26: goto L88;
            case 27: goto L84;
            case 28: goto L57;
            case 29: goto L196;
            case 30: goto L45;
            case 31: goto L162;
            case 32: goto L179;
            case 33: goto L30;
            case 34: goto L15;
            case 35: goto L234;
            case 36: goto L217;
            case 37: goto L202;
            case 38: goto L202;
            case 39: goto L196;
            case 40: goto L179;
            case 41: goto L162;
            case 42: goto L136;
            case 43: goto L196;
            case 44: goto L45;
            case 45: goto L162;
            case 46: goto L179;
            case 47: goto L30;
            case 48: goto L15;
            default: goto L12;
        };
    L15:
        if (r22 != 2) goto L23;
        zzky r15 = (zzky) r12;
        int r1 = zzip.zzj(r17, r4, r29);
        int r2 = r29.zza + r1;
    L17:
        if (r1 >= r2) goto L19;
        r1 = zzip.zzm(r17, r1, r29);
        r15.zzg(zzjf.zzc(r29.zzb));
        goto L17
    L19:
        if (r1 != r2) goto L22;
        return r1;
    L22:
        throw zzkm.zzf();
    L23:
        if (r22 != 0) goto L258;
        zzky r110 = (zzky) r12;
    L25:
        int r3 = zzip.zzm(r17, r4, r29);
        r110.zzg(zzjf.zzc(r29.zzb));
        if (r3 >= r19) goto L29;
        r4 = zzip.zzj(r17, r3, r29);
        if (r20 == r29.zza) goto L25;
    L29:
        return r3;
    L258:
        return r4;
    L30:
        if (r22 != 2) goto L38;
        zzkd r111 = (zzkd) r12;
        int r5 = zzip.zzj(r17, r4, r29);
        int r6 = r29.zza + r5;
    L32:
        if (r5 >= r6) goto L34;
        r5 = zzip.zzj(r17, r5, r29);
        r111.zzh(zzjf.zzb(r29.zza));
        goto L32
    L34:
        if (r5 != r6) goto L37;
        return r5;
    L37:
        throw zzkm.zzf();
    L38:
        if (r22 != 0) goto L258;
        zzkd r112 = (zzkd) r12;
    L40:
        int r7 = zzip.zzj(r17, r4, r29);
        r112.zzh(zzjf.zzb(r29.zza));
        if (r7 >= r19) goto L44;
        r4 = zzip.zzj(r17, r7, r29);
        if (r20 == r29.zza) goto L40;
    L44:
        return r7;
    L45:
        if (r22 != 2) goto L47;
        int r8 = zzip.zzf(r17, r4, r12, r29);
    L49:
        zzkc r9 = (zzkc) r16;
        zzmm r10 = r9.zzc;
        if (r10 != zzmm.zzc()) goto L52;
        r10 = null;
    L52:
        Object r25 = zzlw.zzC(r21, r12, zzD(r23), r10, this.zzn);
        if (r25 == null) goto L313;
        r9.zzc = (zzmm) r25;
        return r8;
    L313:
        return r8;
    L47:
        if (r22 != 0) goto L258;
        r8 = zzip.zzl(r20, r17, r18, r19, r12, r29);
        goto L49
    L57:
        if (r22 != 2) goto L258;
        int r28 = zzip.zzj(r17, r4, r29);
        int r30 = r29.zza;
        if (r30 < 0) goto L83;
        if (r30 > (r17.length - r28)) goto L81;
        if (r30 != 0) goto L64;
    L63:
        r12.add(zzjb.zzb);
    L65:
        if (r28 >= r19) goto L79;
        int r31 = zzip.zzj(r17, r28, r29);
        if (r20 != r29.zza) goto L79;
        r28 = zzip.zzj(r17, r31, r29);
        int r32 = r29.zza;
        if (r32 < 0) goto L78;
        if (r32 > (r17.length - r28)) goto L76;
        if (r32 == 0) goto L63;
    L64:
        r12.add(zzjb.zzl(r17, r28, r32));
        r28 = r28 + r32;
        goto L65
    L76:
        throw zzkm.zzf();
    L78:
        throw zzkm.zzd();
    L79:
        return r28;
    L259:
        r12.add(zzjb.zzl(r17, r28, r30));
        r28 = r28 + r30;
        goto L65
    L81:
        throw zzkm.zzf();
    L83:
        throw zzkm.zzd();
    L84:
        if (r22 != 2) goto L258;
        return zzip.zze(zzE(r23), r20, r17, r18, r19, r12, r29);
    L88:
        if (r22 != 2) goto L258;
        long r33 = r24 & 536870912;
        r4 = zzip.zzj(r17, r4, r29);
        if (r33 != 0) goto L109;
        int r34 = r29.zza;
        if (r34 < 0) goto L108;
        if (r34 != 0) goto L260;
    L94:
        r12.add("");
    L97:
        if (r4 >= r19) goto L258;
        int r35 = zzip.zzj(r17, r4, r29);
        if (r20 != r29.zza) goto L258;
        r4 = zzip.zzj(r17, r35, r29);
        int r36 = r29.zza;
        if (r36 < 0) goto L106;
        if (r36 == 0) goto L94;
        r12.add(new String(r17, r4, r36, zzkk.zzb));
        r4 = r4 + r36;
        goto L97
    L106:
        throw zzkm.zzd();
    L260:
        r12.add(new String(r17, r4, r34, zzkk.zzb));
        r4 = r4 + r34;
        goto L97
    L108:
        throw zzkm.zzd();
    L109:
        int r37 = r29.zza;
        if (r37 < 0) goto L134;
        if (r37 != 0) goto L113;
    L112:
        r12.add("");
    L117:
        if (r4 >= r19) goto L258;
        int r38 = zzip.zzj(r17, r4, r29);
        if (r20 != r29.zza) goto L258;
        r4 = zzip.zzj(r17, r38, r29);
        int r39 = r29.zza;
        if (r39 < 0) goto L130;
        if (r39 == 0) goto L112;
        int r40 = r4 + r39;
        if (zzna.zzf(r17, r4, r40) == false) goto L128;
        r12.add(new String(r17, r4, r39, zzkk.zzb));
        r4 = r40;
        goto L117
    L128:
        throw zzkm.zzc();
    L130:
        throw zzkm.zzd();
    L113:
        int r41 = r4 + r37;
        if (zzna.zzf(r17, r4, r41) == false) goto L132;
        r12.add(new String(r17, r4, r37, zzkk.zzb));
        r4 = r41;
        goto L117
    L132:
        throw zzkm.zzc();
    L134:
        throw zzkm.zzd();
    L162:
        if (r22 != 2) goto L170;
        zzkd r113 = (zzkd) r12;
        int r42 = zzip.zzj(r17, r4, r29);
        int r43 = r29.zza + r42;
    L164:
        if (r42 >= r43) goto L166;
        r113.zzh(zzip.zzb(r17, r42));
        r42 = r42 + 4;
        goto L164
    L166:
        if (r42 != r43) goto L169;
        return r42;
    L169:
        throw zzkm.zzf();
    L170:
        if (r22 != 5) goto L258;
        zzkd r114 = (zzkd) r12;
        int r44 = zzip.zzb(r17, r18);
    L172:
        r114.zzh(r44);
        int r45 = r4 + 4;
        if (r45 >= r19) goto L178;
        r4 = zzip.zzj(r17, r45, r29);
        if (r20 != r29.zza) goto L178;
        r44 = zzip.zzb(r17, r4);
    L178:
        return r45;
    L179:
        if (r22 != 2) goto L187;
        zzky r115 = (zzky) r12;
        int r46 = zzip.zzj(r17, r4, r29);
        int r47 = r29.zza + r46;
    L181:
        if (r46 >= r47) goto L183;
        r115.zzg(zzip.zzn(r17, r46));
        r46 = r46 + 8;
        goto L181
    L183:
        if (r46 != r47) goto L186;
        return r46;
    L186:
        throw zzkm.zzf();
    L187:
        if (r22 != 1) goto L258;
        zzky r116 = (zzky) r12;
        long r48 = zzip.zzn(r17, r18);
    L189:
        r116.zzg(r48);
        int r49 = r4 + 8;
        if (r49 >= r19) goto L195;
        r4 = zzip.zzj(r17, r49, r29);
        if (r20 != r29.zza) goto L195;
        r48 = zzip.zzn(r17, r4);
    L195:
        return r49;
    L196:
        if (r22 == 2) goto L314;
        if (r22 != 0) goto L258;
        return zzip.zzl(r20, r17, r18, r19, r12, r29);
    L314:
        return zzip.zzf(r17, r4, r12, r29);
    L202:
        if (r22 != 2) goto L210;
        zzky r117 = (zzky) r12;
        int r50 = zzip.zzj(r17, r4, r29);
        int r51 = r29.zza + r50;
    L204:
        if (r50 >= r51) goto L206;
        r50 = zzip.zzm(r17, r50, r29);
        r117.zzg(r29.zzb);
        goto L204
    L206:
        if (r50 != r51) goto L209;
        return r50;
    L209:
        throw zzkm.zzf();
    L210:
        if (r22 != 0) goto L258;
        zzky r118 = (zzky) r12;
    L212:
        int r52 = zzip.zzm(r17, r4, r29);
        r118.zzg(r29.zzb);
        if (r52 >= r19) goto L216;
        r4 = zzip.zzj(r17, r52, r29);
        if (r20 == r29.zza) goto L212;
    L216:
        return r52;
    L217:
        if (r22 != 2) goto L225;
        zzjv r119 = (zzjv) r12;
        int r53 = zzip.zzj(r17, r4, r29);
        int r54 = r29.zza + r53;
    L219:
        if (r53 >= r54) goto L221;
        r119.zze(Float.intBitsToFloat(zzip.zzb(r17, r53)));
        r53 = r53 + 4;
        goto L219
    L221:
        if (r53 != r54) goto L224;
        return r53;
    L224:
        throw zzkm.zzf();
    L225:
        if (r22 != 5) goto L258;
        zzjv r120 = (zzjv) r12;
        int r55 = zzip.zzb(r17, r18);
    L227:
        r120.zze(Float.intBitsToFloat(r55));
        int r56 = r4 + 4;
        if (r56 >= r19) goto L233;
        r4 = zzip.zzj(r17, r56, r29);
        if (r20 != r29.zza) goto L233;
        r55 = zzip.zzb(r17, r4);
    L233:
        return r56;
    L234:
        if (r22 != 2) goto L242;
        zzjl r121 = (zzjl) r12;
        int r57 = zzip.zzj(r17, r4, r29);
        int r58 = r29.zza + r57;
    L236:
        if (r57 >= r58) goto L238;
        r121.zze(Double.longBitsToDouble(zzip.zzn(r17, r57)));
        r57 = r57 + 8;
        goto L236
    L238:
        if (r57 != r58) goto L241;
        return r57;
    L241:
        throw zzkm.zzf();
    L242:
        if (r22 != 1) goto L258;
        zzjl r122 = (zzjl) r12;
        long r59 = zzip.zzn(r17, r18);
    L244:
        r122.zze(Double.longBitsToDouble(r59));
        int r60 = r4 + 8;
        if (r60 >= r19) goto L250;
        r4 = zzip.zzj(r17, r60, r29);
        if (r20 != r29.zza) goto L250;
        r59 = zzip.zzn(r17, r4);
    L250:
        return r60;
    L12:
        if (r22 != 3) goto L258;
        zzlu r61 = zzE(r23);
        int r62 = (r20 & (-8)) | 4;
        int r63 = zzip.zzc(r61, r17, r18, r19, r62, r29);
    L14:
        r12.add(r29.zzc);
        if (r63 >= r19) goto L256;
        int r64 = zzip.zzj(r17, r63, r29);
        if (r20 != r29.zza) goto L256;
        r63 = zzip.zzc(r61, r17, r64, r19, r62, r29);
    L256:
        return r63;
    L136:
        if (r22 != 2) goto L148;
        zziq r123 = (zziq) r12;
        r8 = zzip.zzj(r17, r4, r29);
        int r65 = r29.zza + r8;
    L138:
        if (r8 >= r65) goto L144;
        r8 = zzip.zzm(r17, r8, r29);
        if (r29.zzb == 0) goto L142;
        boolean r66 = true;
    L143:
        r123.zze(r66);
        goto L138
    L142:
        r66 = false;
        goto L143
    L144:
        if (r8 == r65) goto L313;
        throw zzkm.zzf();
    L148:
        if (r22 != 0) goto L258;
        zziq r124 = (zziq) r12;
        int r67 = zzip.zzm(r17, r4, r29);
        if (r29.zzb == 0) goto L152;
    L151:
        boolean r68 = true;
    L153:
        r124.zze(r68);
        if (r67 >= r19) goto L161;
        int r69 = zzip.zzj(r17, r67, r29);
        if (r20 != r29.zza) goto L161;
        r67 = zzip.zzm(r17, r69, r29);
        if (r29.zzb != 0) goto L151;
    L152:
        r68 = false;
    L161:
        return r67;
    L262:
        r68 = false;
        goto L153
    }

    private final int zzw(int r2) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzz(r2, 0);
    }

    private final int zzx(int r2, int r3) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzz(r2, r3);
    }

    private final int zzy(int r2) {
        return this.zzc[r2 + 2];
    }

    private final int zzz(int r6, int r7) {
        int r0 = (this.zzc.length / 3) - 1;
    L3:
        if (r7 > r0) goto L10;
        int r2 = (r0 + r7) >>> 1;
        int r3 = r2 * 3;
        int r4 = this.zzc[r3];
        if (r6 == r4) goto L6;
        if (r6 < r4) goto L8;
        r7 = r2 + 1;
        goto L3
    L8:
        r0 = r2 - 1;
        goto L3
    L6:
        return r3;
    L10:
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(Object r2) {
        if (this.zzi == false) goto L6;
        return zzq(r2);
    L6:
        return zzp(r2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(Object r9) {
        int r0 = this.zzc.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L81;
        int r3 = zzB(r1);
        int r4 = this.zzc[r1];
        long r5 = 1048575 & r3;
        int r7 = 37;
        switch(zzA(r3)) {
            case 0: goto L76;
            case 1: goto L74;
            case 2: goto L73;
            case 3: goto L73;
            case 4: goto L72;
            case 5: goto L73;
            case 6: goto L72;
            case 7: goto L70;
            case 8: goto L69;
            case 9: goto L65;
            case 10: goto L64;
            case 11: goto L72;
            case 12: goto L72;
            case 13: goto L72;
            case 14: goto L73;
            case 15: goto L72;
            case 16: goto L73;
            case 17: goto L61;
            case 18: goto L64;
            case 19: goto L64;
            case 20: goto L64;
            case 21: goto L64;
            case 22: goto L64;
            case 23: goto L64;
            case 24: goto L64;
            case 25: goto L64;
            case 26: goto L64;
            case 27: goto L64;
            case 28: goto L64;
            case 29: goto L64;
            case 30: goto L64;
            case 31: goto L64;
            case 32: goto L64;
            case 33: goto L64;
            case 34: goto L64;
            case 35: goto L64;
            case 36: goto L64;
            case 37: goto L64;
            case 38: goto L64;
            case 39: goto L64;
            case 40: goto L64;
            case 41: goto L64;
            case 42: goto L64;
            case 43: goto L64;
            case 44: goto L64;
            case 45: goto L64;
            case 46: goto L64;
            case 47: goto L64;
            case 48: goto L64;
            case 49: goto L64;
            case 50: goto L64;
            case 51: goto L59;
            case 52: goto L56;
            case 53: goto L53;
            case 54: goto L50;
            case 55: goto L47;
            case 56: goto L44;
            case 57: goto L41;
            case 58: goto L38;
            case 59: goto L35;
            case 60: goto L32;
            case 61: goto L29;
            case 62: goto L26;
            case 63: goto L23;
            case 64: goto L20;
            case 65: goto L17;
            case 66: goto L14;
            case 67: goto L11;
            case 68: goto L8;
            default: goto L80;
        };
    L61:
        Object r6 = zzmv.zzf(r9, r5);
        if (r6 != null) goto L67;
    L68:
        r2 = (r2 * 53) + r7;
    L67:
        r7 = r6.hashCode();
    L64:
        int r8 = r2 * 53;
        int r10 = zzmv.zzf(r9, r5).hashCode();
    L79:
        r2 = r8 + r10;
        goto L80
    L65:
        r6 = zzmv.zzf(r9, r5);
        if (r6 == null) goto L68;
    L69:
        r8 = r2 * 53;
        r10 = ((String) zzmv.zzf(r9, r5)).hashCode();
        goto L79
    L70:
        r8 = r2 * 53;
        boolean r11 = zzmv.zzw(r9, r5);
    L71:
        r10 = zzkk.zza(r11);
        goto L79
    L72:
        r8 = r2 * 53;
        r10 = zzmv.zzc(r9, r5);
        goto L79
    L73:
        r8 = r2 * 53;
        long r12 = zzmv.zzd(r9, r5);
    L78:
        r10 = zzkk.zzc(r12);
        goto L79
    L74:
        r8 = r2 * 53;
        float r13 = zzmv.zzb(r9, r5);
    L75:
        r10 = Float.floatToIntBits(r13);
        goto L79
    L76:
        r8 = r2 * 53;
        double r14 = zzmv.zza(r9, r5);
    L77:
        r12 = Double.doubleToLongBits(r14);
        goto L78
    L8:
        if (zzR(r9, r4, r1) == false) goto L80;
    L11:
        if (zzR(r9, r4, r1) == false) goto L80;
    L54:
        r8 = r2 * 53;
        r12 = zzC(r9, r5);
        goto L78
    L14:
        if (zzR(r9, r4, r1) == false) goto L80;
    L48:
        r8 = r2 * 53;
        r10 = zzr(r9, r5);
        goto L79
    L17:
        if (zzR(r9, r4, r1) == false) goto L80;
    L20:
        if (zzR(r9, r4, r1) == false) goto L80;
    L23:
        if (zzR(r9, r4, r1) == false) goto L80;
    L26:
        if (zzR(r9, r4, r1) == false) goto L80;
    L29:
        if (zzR(r9, r4, r1) == false) goto L80;
    L32:
        if (zzR(r9, r4, r1) == false) goto L80;
    L35:
        if (zzR(r9, r4, r1) == false) goto L80;
    L38:
        if (zzR(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r11 = zzS(r9, r5);
        goto L71
    L41:
        if (zzR(r9, r4, r1) == false) goto L80;
    L44:
        if (zzR(r9, r4, r1) == false) goto L80;
    L47:
        if (zzR(r9, r4, r1) == false) goto L80;
    L50:
        if (zzR(r9, r4, r1) == false) goto L80;
    L53:
        if (zzR(r9, r4, r1) == false) goto L80;
    L56:
        if (zzR(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r13 = zzo(r9, r5);
        goto L75
    L59:
        if (zzR(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r14 = zzn(r9, r5);
    L80:
        r1 = r1 + 3;
        goto L3
    L81:
        int r15 = (r2 * 53) + this.zzn.zzc(r9).hashCode();
        if (this.zzh == true) goto L84;
        return r15;
    L84:
        this.zzo.zza(r9);
        throw null;
    }

    final int zzc(Object r30, byte[] r31, int r32, int r33, int r34, zzio r35) throws IOException {
        zzlm<T> r15 = this;
        Object r14 = r30;
        byte[] r12 = r31;
        int r13 = r33;
        r34 = r34;
        zzio r9 = r35;
        Unsafe r10 = zzb;
        int r0 = r32;
        int r1 = 0;
        int r2 = -1;
        int r3 = 0;
        int r5 = 0;
        int r6 = 1048575;
    L4:
        if (r0 >= r13) goto L152;
        int r4 = r0 + 1;
        byte r7 = r12[r0];
        if (r7 >= 0) goto L8;
        int r8 = zzip.zzk(r7, r12, r4, r9);
        int r11 = r9.zza;
        r4 = r8;
    L9:
        int r16 = r11 >>> 3;
        int r17 = r11 & 7;
        if (r16 <= r2) goto L12;
        int r18 = r15.zzx(r16, r3 / 3);
    L14:
        if (r18 == (-1)) goto L15;
        int[] r19 = r15.zzc;
        int r20 = r19[r18 + 1];
        int r110 = zzA(r20);
        int r21 = r4;
        long r22 = r20 & 1048575;
        if (r110 <= 17) goto L18;
        int r111 = r18;
        int r112 = r11;
        if (r110 == 27) goto L107;
        int r23 = r5;
        int r27 = r6;
        if (r110 > 49) goto L124;
        int r36 = r16;
        Unsafe r28 = r10;
        int r24 = r111;
        r0 = zzv(r30, r31, r21, r33, r112, r36, r17, r111, r20, r110, r22, r35);
        if (r0 == r21) goto L123;
    L122:
        r15 = this;
        r14 = r30;
        r12 = r31;
        r2 = r36;
        r13 = r33;
        r34 = r34;
        r9 = r35;
        r1 = r112;
        r3 = r24;
        r5 = r23;
        r6 = r27;
        r10 = r28;
    L123:
        int r25 = r0;
    L132:
        int r26 = r112;
        r6 = r27;
    L136:
        if (r26 != r34) goto L140;
        if (r34 == 0) goto L140;
        zzlm<T> r29 = this;
        Object r113 = r30;
        r0 = r25;
        r1 = r26;
        r5 = r23;
    L154:
        if (r6 == 1048575) goto L156;
        r28.putInt(r113, r6, r5);
    L156:
        int r37 = r29.zzk;
    L158:
        if (r37 >= r29.zzl) goto L168;
        int r38 = r29.zzj[r37];
        int r39 = r29.zzc[r38];
        Object r40 = zzmv.zzf(r113, r29.zzB(r38) & 1048575);
        if (r40 == null) goto L164;
        if (r29.zzD(r38) == null) goto L164;
        zzld r41 = (zzld) r40;
        zzlc r42 = (zzlc) r29.zzF(r38);
        throw null;
    L164:
        r37 = r37 + 1;
        goto L158
    L168:
        if (r34 != 0) goto L173;
        if (r0 != r33) goto L172;
    L175:
        return r0;
    L172:
        throw zzkm.zze();
    L173:
        if (r0 > r33) goto L177;
        if (r1 == r34) goto L175;
    L177:
        throw zzkm.zze();
    L140:
        if (this.zzh == false) goto L149;
        zzio r114 = r35;
        if (r114.zzd == zzjo.zza()) goto L150;
        r36 = r36;
        if (r114.zzd.zzc(this.zzg, r36) != null) goto L146;
        r0 = zzip.zzi(r26, r31, r25, r33, zzd(r30), r35);
        r30 = r30;
    L151:
        r13 = r33;
        r1 = r26;
        r15 = this;
        r9 = r114;
        r2 = r36;
        r14 = r30;
        r3 = r24;
        r5 = r23;
        r10 = r28;
        r12 = r31;
        r34 = r34;
        goto L4
    L146:
        zzjz r43 = (zzjz) r30;
        throw null;
    L150:
        r0 = zzip.zzi(r26, r31, r25, r33, zzd(r30), r35);
        goto L151
    L149:
        r114 = r35;
        goto L150
    L124:
        r36 = r16;
        r28 = r10;
        int r115 = r21;
        r24 = r111;
        if (r110 == 50) goto L127;
        r0 = zzt(r30, r31, r115, r33, r112, r36, r17, r20, r110, r22, r24, r35);
        if (r0 == r115) goto L123;
    L127:
        if (r17 != 2) goto L131;
        r0 = zzs(r30, r31, r115, r33, r24, r22, r35);
        if (r0 == r115) goto L123;
    L131:
        r25 = r115;
        goto L132
    L107:
        if (r17 != 2) goto L117;
        zzkj r44 = (zzkj) r10.getObject(r14, r22);
        if (r44.zzc() == true) goto L115;
        int r45 = r44.size();
        if (r45 != 0) goto L113;
        int r46 = 10;
    L114:
        r44 = r44.zzd(r46);
        r10.putObject(r14, r22, r44);
        goto L115
    L113:
        r46 = r45 + r45;
    L115:
        r1 = r112;
        r6 = r6;
        r0 = zzip.zze(r15.zzE(r111), r1, r31, r21, r33, r44, r35);
        r12 = r31;
        r34 = r34;
        r2 = r16;
        r3 = r111;
        r5 = r5;
    L116:
        r6 = r6;
        r13 = r33;
        goto L4
    L117:
        r23 = r5;
        r27 = r6;
        r36 = r16;
        r28 = r10;
        r115 = r21;
        r24 = r111;
        goto L131
    L18:
        int r47 = r19[r18 + 2];
        boolean r48 = true;
        int r210 = 1 << (r47 >>> 20);
        int r49 = r47 & 1048575;
        int r116 = r11;
        if (r49 == r6) goto L23;
        if (r6 == 1048575) goto L22;
        r10.putInt(r14, r6, r5);
    L22:
        r5 = r10.getInt(r14, r49);
        r6 = r49;
    L24:
        int r50 = r5;
        switch(r110) {
            case 0: goto L93;
            case 1: goto L90;
            case 2: goto L87;
            case 3: goto L87;
            case 4: goto L84;
            case 5: goto L80;
            case 6: goto L73;
            case 7: goto L66;
            case 8: goto L59;
            case 9: goto L52;
            case 10: goto L46;
            case 11: goto L84;
            case 12: goto L38;
            case 13: goto L73;
            case 14: goto L80;
            case 15: goto L34;
            case 16: goto L31;
            default: goto L26;
        };
    L31:
        if (r17 != 0) goto L33;
        int r51 = zzip.zzm(r12, r21, r9);
        int r52 = r18;
        int r117 = r116;
        r10.putLong(r30, r22, zzjf.zzc(r9.zzb));
        r5 = r50 | r210;
        r2 = r16;
        r0 = r51;
    L51:
        r3 = r52;
        r1 = r117;
    L77:
        r34 = r34;
        goto L4
    L33:
        r36 = r16;
        int r118 = r18;
    L103:
        r34 = r34;
        r23 = r50;
        r28 = r10;
        r26 = r116;
        r25 = r21;
        r6 = r6;
        r24 = r118;
        goto L136
    L34:
        r52 = r18;
        r117 = r116;
        r36 = r16;
        int r53 = r21;
        if (r17 != 0) goto L58;
        r0 = zzip.zzj(r12, r53, r9);
        int r54 = zzjf.zzb(r9.zza);
        long r55 = r22;
    L37:
        r10.putInt(r14, r55, r54);
    L50:
        r5 = r50 | r210;
        r2 = r36;
    L58:
        r21 = r53;
        r118 = r52;
    L79:
        r116 = r117;
        goto L103
    L38:
        r52 = r18;
        r117 = r116;
        r36 = r16;
        r53 = r21;
        r55 = r22;
        if (r17 != 0) goto L58;
        r0 = zzip.zzj(r12, r53, r9);
        r54 = r9.zza;
        zzkg r56 = r15.zzD(r52);
        if (r56 == null) goto L37;
        if (r56.zza(r54) == true) goto L37;
        zzd(r30).zzh(r117, Long.valueOf(r54));
        r2 = r36;
        r5 = r50;
        goto L51
    L46:
        r52 = r18;
        r117 = r116;
        r36 = r16;
        r53 = r21;
        long r57 = r22;
        if (r17 != 2) goto L58;
        r0 = zzip.zza(r12, r53, r9);
        Object r58 = r9.zzc;
    L49:
        r10.putObject(r14, r57, r58);
        goto L50
    L52:
        r52 = r18;
        r117 = r116;
        r36 = r16;
        r53 = r21;
        r57 = r22;
        if (r17 != 2) goto L58;
        r0 = zzip.zzd(r15.zzE(r52), r12, r53, r13, r9);
        if ((r50 & r210) != 0) goto L57;
        r58 = r9.zzc;
        goto L49
    L57:
        r58 = zzkk.zzg(r10.getObject(r14, r57), r9.zzc);
        goto L49
    L59:
        r117 = r116;
        r36 = r16;
        int r59 = r21;
        if (r17 != 2) goto L78;
        if ((536870912 & r20) != 0) goto L64;
        r0 = zzip.zzg(r12, r59, r9);
    L65:
        r10.putObject(r14, r22, r9.zzc);
    L76:
        r5 = r50 | r210;
        r3 = r18;
        r1 = r117;
        r2 = r36;
        goto L77
    L64:
        r0 = zzip.zzh(r12, r59, r9);
    L78:
        r118 = r18;
        r21 = r59;
        goto L79
    L66:
        r117 = r116;
        r36 = r16;
        r59 = r21;
        if (r17 != 0) goto L78;
        r0 = zzip.zzm(r12, r59, r9);
        if (r9.zzb != 0) goto L72;
        r48 = false;
    L72:
        zzmv.zzm(r14, r22, r48);
        goto L76
    L73:
        r117 = r116;
        r36 = r16;
        r59 = r21;
        if (r17 != 5) goto L78;
        r10.putInt(r14, r22, zzip.zzb(r12, r59));
        r0 = r59 + 4;
        goto L76
    L26:
        r118 = r18;
        r36 = r16;
        int r119 = r21;
        if (r17 != 3) goto L100;
        r0 = zzip.zzc(r15.zzE(r118), r31, r119, r33, (r36 << 3) | 4, r35);
        if ((r50 & r210) != 0) goto L101;
        Object r60 = r9.zzc;
    L102:
        r10.putObject(r14, r22, r60);
        r5 = r50 | r210;
        r12 = r31;
    L98:
        r2 = r36;
    L99:
        r3 = r118;
        r1 = r116;
        goto L116
    L101:
        r60 = zzkk.zzg(r10.getObject(r14, r22), r9.zzc);
    L100:
        r21 = r119;
        goto L103
    L80:
        r36 = r16;
        if (r17 != 1) goto L83;
        r118 = r18;
        r116 = r116;
        r119 = r21;
        r10.putLong(r30, r22, zzip.zzn(r12, r21));
    L96:
        r0 = r119 + 8;
    L97:
        r5 = r50 | r210;
        goto L98
    L83:
        r118 = r18;
        r116 = r116;
        r21 = r21;
        goto L103
    L84:
        r118 = r18;
        r36 = r16;
        r119 = r21;
        if (r17 != 0) goto L100;
        r0 = zzip.zzj(r12, r119, r9);
        r10.putInt(r14, r22, r9.zza);
        goto L97
    L87:
        r118 = r18;
        r36 = r16;
        r119 = r21;
        if (r17 != 0) goto L100;
        int r61 = zzip.zzm(r12, r119, r9);
        r10.putLong(r30, r22, r9.zzb);
        r5 = r50 | r210;
        r2 = r36;
        r0 = r61;
        goto L99
    L90:
        r118 = r18;
        r36 = r16;
        r119 = r21;
        if (r17 != 5) goto L100;
        zzmv.zzp(r14, r22, Float.intBitsToFloat(zzip.zzb(r12, r119)));
        r0 = r119 + 4;
        goto L97
    L93:
        r118 = r18;
        r36 = r16;
        r119 = r21;
        if (r17 != 1) goto L100;
        zzmv.zzo(r14, r22, Double.longBitsToDouble(zzip.zzn(r12, r119)));
        goto L96
    L23:
        r6 = r6;
        goto L24
    L15:
        r36 = r16;
        r25 = r4;
        r26 = r11;
        r23 = r5;
        r28 = r10;
        r34 = r34;
        r24 = 0;
        goto L136
    L12:
        r18 = r15.zzw(r16);
        goto L14
    L8:
        r11 = r7;
        goto L9
    L152:
        r28 = r10;
        r34 = r34;
        r113 = r14;
        r29 = r15;
        goto L154
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final Object zze() {
        return ((zzkc) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzf(Object r6) {
        int r0 = this.zzk;
    L3:
        int r1 = this.zzl;
        if (r0 >= r1) goto L9;
        long r2 = zzB(this.zzj[r0]) & 1048575;
        Object r3 = zzmv.zzf(r6, r2);
        if (r3 == null) goto L8;
        ((zzld) r3).zzc();
        zzmv.zzs(r6, r2, r3);
    L8:
        r0 = r0 + 1;
        goto L3
    L9:
        int r4 = this.zzj.length;
    L10:
        if (r1 >= r4) goto L12;
        this.zzm.zza(r6, this.zzj[r1]);
        r1 = r1 + 1;
        goto L10
    L12:
        this.zzn.zzg(r6);
        if (this.zzh == false) goto L20;
        this.zzo.zzb(r6);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzg(Object r7, Object r8) {
        r8.getClass();
        int r0 = 0;
    L4:
        if (r0 >= this.zzc.length) goto L68;
        int r1 = zzB(r0);
        long r2 = 1048575 & r1;
        int r4 = this.zzc[r0];
        switch(zzA(r1)) {
            case 0: goto L64;
            case 1: goto L61;
            case 2: goto L58;
            case 3: goto L55;
            case 4: goto L52;
            case 5: goto L49;
            case 6: goto L46;
            case 7: goto L43;
            case 8: goto L40;
            case 9: goto L38;
            case 10: goto L36;
            case 11: goto L33;
            case 12: goto L30;
            case 13: goto L27;
            case 14: goto L24;
            case 15: goto L21;
            case 16: goto L18;
            case 17: goto L38;
            case 18: goto L16;
            case 19: goto L16;
            case 20: goto L16;
            case 21: goto L16;
            case 22: goto L16;
            case 23: goto L16;
            case 24: goto L16;
            case 25: goto L16;
            case 26: goto L16;
            case 27: goto L16;
            case 28: goto L16;
            case 29: goto L16;
            case 30: goto L16;
            case 31: goto L16;
            case 32: goto L16;
            case 33: goto L16;
            case 34: goto L16;
            case 35: goto L16;
            case 36: goto L16;
            case 37: goto L16;
            case 38: goto L16;
            case 39: goto L16;
            case 40: goto L16;
            case 41: goto L16;
            case 42: goto L16;
            case 43: goto L16;
            case 44: goto L16;
            case 45: goto L16;
            case 46: goto L16;
            case 47: goto L16;
            case 48: goto L16;
            case 49: goto L16;
            case 50: goto L15;
            case 51: goto L13;
            case 52: goto L13;
            case 53: goto L13;
            case 54: goto L13;
            case 55: goto L13;
            case 56: goto L13;
            case 57: goto L13;
            case 58: goto L13;
            case 59: goto L13;
            case 60: goto L11;
            case 61: goto L9;
            case 62: goto L9;
            case 63: goto L9;
            case 64: goto L9;
            case 65: goto L9;
            case 66: goto L9;
            case 67: goto L9;
            case 68: goto L11;
            default: goto L67;
        };
    L11:
        zzI(r7, r8, r0);
        goto L67
    L15:
        zzlw.zzaa(this.zzq, r7, r8, r2);
        goto L67
    L16:
        this.zzm.zzb(r7, r8, r2);
        goto L67
    L38:
        zzH(r7, r8, r0);
        goto L67
    L9:
        if (zzR(r8, r4, r0) == false) goto L67;
    L14:
        zzmv.zzs(r7, r2, zzmv.zzf(r8, r2));
        zzK(r7, r4, r0);
        goto L67
    L13:
        if (zzR(r8, r4, r0) == false) goto L67;
    L18:
        if (zzO(r8, r0) == false) goto L67;
    L59:
        zzmv.zzr(r7, r2, zzmv.zzd(r8, r2));
    L66:
        zzJ(r7, r0);
        goto L67
    L21:
        if (zzO(r8, r0) == false) goto L67;
    L53:
        zzmv.zzq(r7, r2, zzmv.zzc(r8, r2));
        goto L66
    L24:
        if (zzO(r8, r0) == false) goto L67;
    L27:
        if (zzO(r8, r0) == false) goto L67;
    L30:
        if (zzO(r8, r0) == false) goto L67;
    L33:
        if (zzO(r8, r0) == false) goto L67;
    L36:
        if (zzO(r8, r0) == false) goto L67;
    L41:
        zzmv.zzs(r7, r2, zzmv.zzf(r8, r2));
        goto L66
    L40:
        if (zzO(r8, r0) == false) goto L67;
    L43:
        if (zzO(r8, r0) == false) goto L67;
        zzmv.zzm(r7, r2, zzmv.zzw(r8, r2));
        goto L66
    L46:
        if (zzO(r8, r0) == false) goto L67;
    L49:
        if (zzO(r8, r0) == false) goto L67;
    L52:
        if (zzO(r8, r0) == false) goto L67;
    L55:
        if (zzO(r8, r0) == false) goto L67;
    L58:
        if (zzO(r8, r0) == false) goto L67;
    L61:
        if (zzO(r8, r0) == false) goto L67;
        zzmv.zzp(r7, r2, zzmv.zzb(r8, r2));
        goto L66
    L64:
        if (zzO(r8, r0) == false) goto L67;
        zzmv.zzo(r7, r2, zzmv.zza(r8, r2));
    L67:
        r0 = r0 + 3;
        goto L4
    L68:
        zzlw.zzF(this.zzn, r7, r8);
        if (this.zzh == false) goto L98;
        zzlw.zzE(this.zzo, r7, r8);
        return;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzh(Object r9, byte[] r10, int r11, int r12, zzio r13) throws IOException {
        if (this.zzi == false) goto L6;
        zzu(r9, r10, r11, r12, r13);
        return;
    L6:
        zzc(r9, r10, r11, r12, 0, r13);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzi(Object r10, zznd r11) throws IOException {
        if (this.zzi == true) goto L5;
        zzL(r10, r11);
        return;
    L5:
        if (this.zzh == true) goto L169;
        int r0 = this.zzc.length;
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L167;
        int r3 = zzB(r2);
        int r4 = this.zzc[r2];
        switch(zzA(r3)) {
            case 0: goto L163;
            case 1: goto L159;
            case 2: goto L155;
            case 3: goto L151;
            case 4: goto L147;
            case 5: goto L143;
            case 6: goto L139;
            case 7: goto L135;
            case 8: goto L132;
            case 9: goto L129;
            case 10: goto L126;
            case 11: goto L122;
            case 12: goto L118;
            case 13: goto L114;
            case 14: goto L110;
            case 15: goto L106;
            case 16: goto L102;
            case 17: goto L99;
            case 18: goto L97;
            case 19: goto L96;
            case 20: goto L95;
            case 21: goto L94;
            case 22: goto L93;
            case 23: goto L92;
            case 24: goto L91;
            case 25: goto L90;
            case 26: goto L89;
            case 27: goto L88;
            case 28: goto L87;
            case 29: goto L86;
            case 30: goto L85;
            case 31: goto L84;
            case 32: goto L83;
            case 33: goto L82;
            case 34: goto L81;
            case 35: goto L80;
            case 36: goto L79;
            case 37: goto L78;
            case 38: goto L77;
            case 39: goto L76;
            case 40: goto L75;
            case 41: goto L74;
            case 42: goto L73;
            case 43: goto L72;
            case 44: goto L71;
            case 45: goto L70;
            case 46: goto L69;
            case 47: goto L68;
            case 48: goto L67;
            case 49: goto L66;
            case 50: goto L65;
            case 51: goto L63;
            case 52: goto L60;
            case 53: goto L57;
            case 54: goto L54;
            case 55: goto L51;
            case 56: goto L48;
            case 57: goto L45;
            case 58: goto L42;
            case 59: goto L39;
            case 60: goto L36;
            case 61: goto L33;
            case 62: goto L30;
            case 63: goto L27;
            case 64: goto L24;
            case 65: goto L21;
            case 66: goto L18;
            case 67: goto L15;
            case 68: goto L12;
            default: goto L166;
        };
    L65:
        zzM(r11, r4, zzmv.zzf(r10, r3 & 1048575), r2);
        goto L166
    L66:
        zzlw.zzO(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, zzE(r2));
        goto L166
    L67:
        zzlw.zzV(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L68:
        zzlw.zzU(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L69:
        zzlw.zzT(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L70:
        zzlw.zzS(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L71:
        zzlw.zzK(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L72:
        zzlw.zzX(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L73:
        zzlw.zzH(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L74:
        zzlw.zzL(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L75:
        zzlw.zzM(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L76:
        zzlw.zzP(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L77:
        zzlw.zzY(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L78:
        zzlw.zzQ(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L79:
        zzlw.zzN(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L80:
        zzlw.zzJ(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, true);
        goto L166
    L81:
        zzlw.zzV(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L82:
        zzlw.zzU(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L83:
        zzlw.zzT(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L84:
        zzlw.zzS(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L85:
        zzlw.zzK(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L86:
        zzlw.zzX(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L87:
        zzlw.zzI(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11);
        goto L166
    L88:
        zzlw.zzR(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, zzE(r2));
        goto L166
    L89:
        zzlw.zzW(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11);
        goto L166
    L90:
        zzlw.zzH(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L91:
        zzlw.zzL(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L92:
        zzlw.zzM(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L93:
        zzlw.zzP(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L94:
        zzlw.zzY(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L95:
        zzlw.zzQ(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L96:
        zzlw.zzN(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L97:
        zzlw.zzJ(r4, (List) zzmv.zzf(r10, r3 & 1048575), r11, false);
        goto L166
    L12:
        if (zzR(r10, r4, r2) == false) goto L166;
    L100:
        r11.zzq(r4, zzmv.zzf(r10, r3 & 1048575), zzE(r2));
        goto L166
    L15:
        if (zzR(r10, r4, r2) == false) goto L166;
        long r5 = zzC(r10, r3 & 1048575);
    L104:
        r11.zzC(r4, r5);
        goto L166
    L18:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r6 = zzr(r10, r3 & 1048575);
    L108:
        r11.zzA(r4, r6);
        goto L166
    L21:
        if (zzR(r10, r4, r2) == false) goto L166;
        long r7 = zzC(r10, r3 & 1048575);
    L112:
        r11.zzy(r4, r7);
        goto L166
    L24:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r8 = zzr(r10, r3 & 1048575);
    L116:
        r11.zzw(r4, r8);
        goto L166
    L27:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r9 = zzr(r10, r3 & 1048575);
    L120:
        r11.zzi(r4, r9);
        goto L166
    L30:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r12 = zzr(r10, r3 & 1048575);
    L124:
        r11.zzH(r4, r12);
        goto L166
    L33:
        if (zzR(r10, r4, r2) == false) goto L166;
    L127:
        r11.zzd(r4, (zzjb) zzmv.zzf(r10, r3 & 1048575));
        goto L166
    L36:
        if (zzR(r10, r4, r2) == false) goto L166;
    L130:
        r11.zzv(r4, zzmv.zzf(r10, r3 & 1048575), zzE(r2));
        goto L166
    L39:
        if (zzR(r10, r4, r2) == false) goto L166;
    L133:
        zzT(r4, zzmv.zzf(r10, r3 & 1048575), r11);
        goto L166
    L42:
        if (zzR(r10, r4, r2) == false) goto L166;
        boolean r13 = zzS(r10, r3 & 1048575);
    L137:
        r11.zzb(r4, r13);
        goto L166
    L45:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r14 = zzr(r10, r3 & 1048575);
    L141:
        r11.zzk(r4, r14);
        goto L166
    L48:
        if (zzR(r10, r4, r2) == false) goto L166;
        long r15 = zzC(r10, r3 & 1048575);
    L145:
        r11.zzm(r4, r15);
        goto L166
    L51:
        if (zzR(r10, r4, r2) == false) goto L166;
        int r16 = zzr(r10, r3 & 1048575);
    L149:
        r11.zzr(r4, r16);
        goto L166
    L54:
        if (zzR(r10, r4, r2) == false) goto L166;
        long r17 = zzC(r10, r3 & 1048575);
    L153:
        r11.zzJ(r4, r17);
        goto L166
    L57:
        if (zzR(r10, r4, r2) == false) goto L166;
        long r18 = zzC(r10, r3 & 1048575);
    L157:
        r11.zzt(r4, r18);
        goto L166
    L60:
        if (zzR(r10, r4, r2) == false) goto L166;
        float r19 = zzo(r10, r3 & 1048575);
    L161:
        r11.zzo(r4, r19);
        goto L166
    L63:
        if (zzR(r10, r4, r2) == false) goto L166;
        double r20 = zzn(r10, r3 & 1048575);
    L165:
        r11.zzf(r4, r20);
        goto L166
    L99:
        if (zzO(r10, r2) == false) goto L166;
    L102:
        if (zzO(r10, r2) == false) goto L166;
        r5 = zzmv.zzd(r10, r3 & 1048575);
        goto L104
    L106:
        if (zzO(r10, r2) == false) goto L166;
        r6 = zzmv.zzc(r10, r3 & 1048575);
        goto L108
    L110:
        if (zzO(r10, r2) == false) goto L166;
        r7 = zzmv.zzd(r10, r3 & 1048575);
        goto L112
    L114:
        if (zzO(r10, r2) == false) goto L166;
        r8 = zzmv.zzc(r10, r3 & 1048575);
        goto L116
    L118:
        if (zzO(r10, r2) == false) goto L166;
        r9 = zzmv.zzc(r10, r3 & 1048575);
        goto L120
    L122:
        if (zzO(r10, r2) == false) goto L166;
        r12 = zzmv.zzc(r10, r3 & 1048575);
        goto L124
    L126:
        if (zzO(r10, r2) == false) goto L166;
    L129:
        if (zzO(r10, r2) == false) goto L166;
    L132:
        if (zzO(r10, r2) == false) goto L166;
    L135:
        if (zzO(r10, r2) == false) goto L166;
        r13 = zzmv.zzw(r10, r3 & 1048575);
        goto L137
    L139:
        if (zzO(r10, r2) == false) goto L166;
        r14 = zzmv.zzc(r10, r3 & 1048575);
        goto L141
    L143:
        if (zzO(r10, r2) == false) goto L166;
        r15 = zzmv.zzd(r10, r3 & 1048575);
        goto L145
    L147:
        if (zzO(r10, r2) == false) goto L166;
        r16 = zzmv.zzc(r10, r3 & 1048575);
        goto L149
    L151:
        if (zzO(r10, r2) == false) goto L166;
        r17 = zzmv.zzd(r10, r3 & 1048575);
        goto L153
    L155:
        if (zzO(r10, r2) == false) goto L166;
        r18 = zzmv.zzd(r10, r3 & 1048575);
        goto L157
    L159:
        if (zzO(r10, r2) == false) goto L166;
        r19 = zzmv.zzb(r10, r3 & 1048575);
        goto L161
    L163:
        if (zzO(r10, r2) == false) goto L166;
        r20 = zzmv.zza(r10, r3 & 1048575);
    L166:
        r2 = r2 + 3;
        goto L7
    L167:
        zzml r1 = this.zzn;
        r1.zzi(r1.zzc(r10), r11);
        return;
    L169:
        this.zzo.zza(r10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzj(Object r9, Object r10) {
        int r0 = this.zzc.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L108;
        int r3 = zzB(r2);
        long r5 = r3 & 1048575;
        switch(zzA(r3)) {
            case 0: goto L101;
            case 1: goto L96;
            case 2: goto L91;
            case 3: goto L86;
            case 4: goto L81;
            case 5: goto L76;
            case 6: goto L71;
            case 7: goto L66;
            case 8: goto L61;
            case 9: goto L56;
            case 10: goto L51;
            case 11: goto L46;
            case 12: goto L41;
            case 13: goto L36;
            case 14: goto L31;
            case 15: goto L26;
            case 16: goto L21;
            case 17: goto L16;
            case 18: goto L13;
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            case 24: goto L13;
            case 25: goto L13;
            case 26: goto L13;
            case 27: goto L13;
            case 28: goto L13;
            case 29: goto L13;
            case 30: goto L13;
            case 31: goto L13;
            case 32: goto L13;
            case 33: goto L13;
            case 34: goto L13;
            case 35: goto L13;
            case 36: goto L13;
            case 37: goto L13;
            case 38: goto L13;
            case 39: goto L13;
            case 40: goto L13;
            case 41: goto L13;
            case 42: goto L13;
            case 43: goto L13;
            case 44: goto L13;
            case 45: goto L13;
            case 46: goto L13;
            case 47: goto L13;
            case 48: goto L13;
            case 49: goto L13;
            case 50: goto L13;
            case 51: goto L7;
            case 52: goto L7;
            case 53: goto L7;
            case 54: goto L7;
            case 55: goto L7;
            case 56: goto L7;
            case 57: goto L7;
            case 58: goto L7;
            case 59: goto L7;
            case 60: goto L7;
            case 61: goto L7;
            case 62: goto L7;
            case 63: goto L7;
            case 64: goto L7;
            case 65: goto L7;
            case 66: goto L7;
            case 67: goto L7;
            case 68: goto L7;
            default: goto L106;
        };
    L7:
        long r4 = zzy(r2) & 1048575;
        if (zzmv.zzc(r9, r4) != zzmv.zzc(r10, r4)) goto L105;
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == true) goto L106;
    L105:
        return false;
    L13:
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == true) goto L106;
    L16:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == false) goto L105;
    L21:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzd(r9, r5) != zzmv.zzd(r10, r5)) goto L105;
    L26:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L31:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzd(r9, r5) != zzmv.zzd(r10, r5)) goto L105;
    L36:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L41:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L46:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L51:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == false) goto L105;
    L56:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == false) goto L105;
    L61:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzlw.zzZ(zzmv.zzf(r9, r5), zzmv.zzf(r10, r5)) == false) goto L105;
    L66:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzw(r9, r5) != zzmv.zzw(r10, r5)) goto L105;
    L71:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L76:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzd(r9, r5) != zzmv.zzd(r10, r5)) goto L105;
    L81:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzc(r9, r5) != zzmv.zzc(r10, r5)) goto L105;
    L86:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzd(r9, r5) != zzmv.zzd(r10, r5)) goto L105;
    L91:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (zzmv.zzd(r9, r5) != zzmv.zzd(r10, r5)) goto L105;
    L96:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (Float.floatToIntBits(zzmv.zzb(r9, r5)) != Float.floatToIntBits(zzmv.zzb(r10, r5))) goto L105;
    L101:
        if (zzN(r9, r10, r2) == false) goto L105;
        if (Double.doubleToLongBits(zzmv.zza(r9, r5)) != Double.doubleToLongBits(zzmv.zza(r10, r5))) goto L105;
    L106:
        r2 = r2 + 3;
        goto L3
    L108:
        if (this.zzn.zzc(r9).equals(this.zzn.zzc(r10)) == true) goto L111;
        return false;
    L111:
        if (this.zzh == true) goto L114;
        return true;
    L114:
        this.zzo.zza(r9);
        this.zzo.zza(r10);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzk(Object r19) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzk) goto L58;
        int r12 = this.zzj[r10];
        int r13 = this.zzc[r12];
        int r14 = zzB(r12);
        int r2 = this.zzc[r12 + 2];
        int r4 = r2 & 1048575;
        int r15 = 1 << (r2 >>> 20);
        if (r4 == r0) goto L10;
        if (r4 == 1048575) goto L9;
        r1 = zzb.getInt(r19, r4);
    L9:
        int r17 = r1;
        int r16 = r4;
    L12:
        if ((268435456 & r14) != 0) goto L14;
    L17:
        int r3 = zzA(r14);
        if (r3 == 9) goto L52;
        if (r3 == 17) goto L52;
        if (r3 != 27) goto L24;
    L42:
        List r5 = (List) zzmv.zzf(r19, r14 & 1048575);
        if (r5.isEmpty() == true) goto L56;
        zzlu r6 = zzE(r12);
        int r7 = 0;
    L46:
        if (r7 >= r5.size()) goto L56;
        if (r6.zzk(r5.get(r7)) == false) goto L49;
        r7 = r7 + 1;
        goto L46
    L49:
        return false;
    L56:
        r10 = r10 + 1;
        r0 = r16;
        r1 = r17;
        goto L4
    L24:
        if (r3 == 60) goto L38;
        if (r3 == 68) goto L38;
        if (r3 == 49) goto L42;
        if (r3 != 50) goto L56;
        if (((zzld) zzmv.zzf(r19, r14 & 1048575)).isEmpty() == true) goto L56;
        zzlc r8 = (zzlc) zzF(r12);
        throw null;
    L38:
        if (zzR(r19, r13, r12) == false) goto L56;
        if (zzQ(r19, r14, zzE(r12)) == true) goto L56;
        return false;
    L52:
        if (zzP(r19, r12, r16, r17, r15) == false) goto L56;
        if (zzQ(r19, r14, zzE(r12)) == true) goto L56;
        return false;
    L14:
        if (zzP(r19, r12, r16, r17, r15) == true) goto L17;
        return false;
    L10:
        r16 = r0;
        r17 = r1;
        goto L12
    L58:
        if (this.zzh == true) goto L60;
        return true;
    L60:
        this.zzo.zza(r19);
        throw null;
    }
}
