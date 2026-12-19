package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzdi<T> implements zzdp<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzdf zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzct zzl;
    private final zzeg zzm;
    private final zzbo zzn;
    private final int zzo;
    private final zzdk zzp;
    private final zzda zzq;

    static {
        zza = new int[0];
        zzb = zzeq.zzg();
    }

    private zzdi(int[] r1, Object[] r2, int r3, int r4, zzdf r5, int r6, boolean r7, int[] r8, int r9, int r10, zzdk r11, zzct r12, zzeg r13, zzbo r14, zzda r15) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
        this.zzf = r4;
        this.zzo = r6;
        boolean r16 = false;
        if (r14 != null) goto L5;
    L7:
        this.zzh = r16;
        this.zzi = r8;
        this.zzj = r9;
        this.zzk = r10;
        this.zzp = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
        this.zzg = r5;
        this.zzq = r15;
        return;
    L5:
        if (r14.zzc(r5) == false) goto L7;
        r16 = true;
        goto L7
    }

    private final zzce zzA(int r2) {
        int r3 = r2 / 3;
        return (zzce) this.zzd[(r3 + r3) + 1];
    }

    private final zzdp zzB(int r4) {
        int r5 = r4 / 3;
        int r6 = r5 + r5;
        zzdp r0 = (zzdp) this.zzd[r6];
        if (r0 == null) goto L5;
        return r0;
    L5:
        zzdp r1 = zzdn.zza().zzb((Class) this.zzd[r6 + 1]);
        this.zzd[r6] = r1;
        return r1;
    }

    private final Object zzC(int r2) {
        int r3 = r2 / 3;
        return this.zzd[r3 + r3];
    }

    private final Object zzD(Object r4, int r5) {
        zzdp r0 = zzB(r5);
        int r1 = zzy(r5) & 1048575;
        if (zzP(r4, r5) == false) goto L5;
        Object r6 = zzb.getObject(r4, r1);
        if (zzS(r6) == false) goto L9;
        return r6;
    L9:
        Object r7 = r0.zze();
        if (r6 == null) goto L12;
        r0.zzg(r7, r6);
    L12:
        return r7;
    L5:
        return r0.zze();
    }

    private final Object zzE(Object r4, int r5, int r6) {
        zzdp r0 = zzB(r6);
        if (zzT(r4, r5, r6) == false) goto L5;
        Object r7 = zzb.getObject(r4, zzy(r6) & 1048575);
        if (zzS(r7) == false) goto L9;
        return r7;
    L9:
        Object r8 = r0.zze();
        if (r7 == null) goto L12;
        r0.zzg(r8, r7);
    L12:
        return r8;
    L5:
        return r0.zze();
    }

    private static Field zzF(Class r5, String r6) {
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

    private static void zzG(Object r2) {
        if (zzS(r2) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r2)));
    }

    private final void zzH(Object r6, Object r7, int r8) {
        if (zzP(r7, r8) == true) goto L5;
        return;
    L5:
        int r0 = zzy(r8) & 1048575;
        Unsafe r1 = zzb;
        long r2 = r0;
        Object r3 = r1.getObject(r7, r2);
        if (r3 == null) goto L21;
        zzdp r9 = zzB(r8);
        if (zzP(r6, r8) == false) goto L10;
        Object r10 = r1.getObject(r6, r2);
        if (zzS(r10) == true) goto L18;
        Object r4 = r9.zze();
        r9.zzg(r4, r10);
        r1.putObject(r6, r2, r4);
        r10 = r4;
    L18:
        r9.zzg(r10, r3);
        return;
    L10:
        if (zzS(r3) == true) goto L12;
        r1.putObject(r6, r2, r3);
    L13:
        zzJ(r6, r8);
        return;
    L12:
        Object r5 = r9.zze();
        r9.zzg(r5, r3);
        r1.putObject(r6, r2, r5);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r8] + " is present but null: " + r7.toString());
    }

    private final void zzI(Object r7, Object r8, int r9) {
        int r0 = this.zzc[r9];
        if (zzT(r8, r0, r9) == true) goto L5;
        return;
    L5:
        int r1 = zzy(r9) & 1048575;
        Unsafe r2 = zzb;
        long r3 = r1;
        Object r4 = r2.getObject(r8, r3);
        if (r4 == null) goto L21;
        zzdp r10 = zzB(r9);
        if (zzT(r7, r0, r9) == false) goto L10;
        Object r11 = r2.getObject(r7, r3);
        if (zzS(r11) == true) goto L18;
        Object r5 = r10.zze();
        r10.zzg(r5, r11);
        r2.putObject(r7, r3, r5);
        r11 = r5;
    L18:
        r10.zzg(r11, r4);
        return;
    L10:
        if (zzS(r4) == true) goto L12;
        r2.putObject(r7, r3, r4);
    L13:
        zzK(r7, r0, r9);
        return;
    L12:
        Object r6 = r10.zze();
        r10.zzg(r6, r4);
        r2.putObject(r7, r3, r6);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r9] + " is present but null: " + r8.toString());
    }

    private final void zzJ(Object r6, int r7) {
        int r8 = zzv(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        zzeq.zzq(r6, r0, (1 << (r8 >>> 20)) | zzeq.zzc(r6, r0));
    }

    private final void zzK(Object r3, int r4, int r5) {
        zzeq.zzq(r3, zzv(r5) & 1048575, r4);
    }

    private final void zzL(Object r4, int r5, Object r6) {
        zzb.putObject(r4, zzy(r5) & 1048575, r6);
        zzJ(r4, r5);
    }

    private final void zzM(Object r4, int r5, int r6, Object r7) {
        zzb.putObject(r4, zzy(r6) & 1048575, r7);
        zzK(r4, r5, r6);
    }

    private final void zzN(zzey r1, int r2, Object r3, int r4) throws IOException {
        if (r3 != null) goto L4;
        return;
    L4:
        zzcy r5 = (zzcy) zzC(r4);
        throw null;
    }

    private final boolean zzO(Object r1, Object r2, int r3) {
        if (zzP(r1, r3) != zzP(r2, r3)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzP(Object r10, int r11) {
        int r0 = zzv(r11);
        long r2 = r0 & 1048575;
        if (r2 != 1048575) goto L89;
        int r12 = zzy(r11);
        long r1 = r12 & 1048575;
        switch(zzx(r12)) {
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
        Object r13 = zzeq.zzf(r10, r1);
        if ((r13 instanceof String) == false) goto L51;
        if (((String) r13).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r13 instanceof zzba) == false) goto L57;
        if (zzba.zzb.equals(r13) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzeq.zzf(r10, r1) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzeq.zzd(r10, r1) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzeq.zzc(r10, r1) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzeq.zzd(r10, r1) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzeq.zzc(r10, r1) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzeq.zzc(r10, r1) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzeq.zzc(r10, r1) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzba.zzb.equals(zzeq.zzf(r10, r1)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzeq.zzf(r10, r1) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzeq.zzw(r10, r1);
    L61:
        if (zzeq.zzc(r10, r1) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzeq.zzd(r10, r1) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzeq.zzc(r10, r1) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzeq.zzd(r10, r1) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzeq.zzd(r10, r1) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzeq.zzb(r10, r1)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzeq.zza(r10, r1)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzeq.zzc(r10, r2) & (1 << (r0 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzQ(Object r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return zzP(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzR(Object r2, int r3, zzdp r4) {
        return r4.zzk(zzeq.zzf(r2, r3 & 1048575));
    }

    private static boolean zzS(Object r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if ((r1 instanceof zzcb) == true) goto L8;
        return true;
    L8:
        return ((zzcb) r1).zzt();
    }

    private final boolean zzT(Object r3, int r4, int r5) {
        if (zzeq.zzc(r3, zzv(r5) & 1048575) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzU(Object r0, long r1) {
        return ((Boolean) zzeq.zzf(r0, r1)).booleanValue();
    }

    private static final void zzV(int r1, Object r2, zzey r3) throws IOException {
        if ((r2 instanceof String) == false) goto L6;
        r3.zzF(r1, (String) r2);
        return;
    L6:
        r3.zzd(r1, (zzba) r2);
    }

    static zzeh zzd(Object r2) {
        zzcb r3 = (zzcb) r2;
        zzeh r0 = r3.zzc;
        if (r0 != zzeh.zzc()) goto L6;
        zzeh r1 = zzeh.zzf();
        r3.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    static zzdi zzl(Class r30, zzdc r31, zzdk r32, zzct r33, zzeg r34, zzbo r35, zzda r36) {
        if ((r31 instanceof zzdo) == false) goto L198;
        zzdo r0 = (zzdo) r31;
        String r1 = r0.zzd();
        int r2 = r1.length();
        char r5 = 55296;
        if (r1.charAt(0) < 55296) goto L10;
        int r4 = 1;
    L7:
        int r7 = r4 + 1;
        if (r1.charAt(r4) < 55296) goto L11;
        r4 = r7;
    L11:
        int r6 = r7 + 1;
        int r8 = r1.charAt(r7);
        if (r8 < 55296) goto L18;
        int r9 = r8 & 8191;
        int r10 = 13;
    L14:
        int r11 = r6 + 1;
        char r12 = r1.charAt(r6);
        if (r12 < 55296) goto L17;
        r9 = r9 | ((r12 & 8191) << r10);
        r10 = r10 + 13;
        r6 = r11;
        goto L14
    L17:
        r8 = r9 | (r12 << r10);
        r6 = r11;
    L18:
        if (r8 != 0) goto L20;
        int[] r17 = zza;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
    L77:
        Unsafe r20 = zzb;
        Object[] r111 = r0.zze();
        Class<?> r112 = r0.zza().getClass();
        int r113 = r110 + r15;
        int r114 = r14 + r14;
        int[] r115 = new int[r14 * 3];
        Object[] r116 = new Object[r114];
        int r22 = r110;
        int r23 = r113;
        int r21 = 0;
        int r24 = 0;
    L78:
        if (r6 >= r2) goto L197;
        int r25 = r6 + 1;
        int r26 = r1.charAt(r6);
        if (r26 < r5) goto L86;
        int r27 = r26 & 8191;
        int r3 = r25;
        int r28 = 13;
    L82:
        int r29 = r3 + 1;
        char r37 = r1.charAt(r3);
        if (r37 < r5) goto L85;
        r27 = r27 | ((r37 & 8191) << r28);
        r28 = r28 + 13;
        r3 = r29;
        goto L82
    L85:
        r26 = r27 | (r37 << r28);
        int r38 = r29;
    L87:
        int r210 = r38 + 1;
        int r39 = r1.charAt(r38);
        if (r39 < r5) goto L94;
        int r40 = r39 & 8191;
        int r41 = r210;
        int r211 = 13;
    L90:
        int r212 = r41 + 1;
        char r42 = r1.charAt(r41);
        if (r42 < r5) goto L93;
        r40 = r40 | ((r42 & 8191) << r211);
        r211 = r211 + 13;
        r41 = r212;
        goto L90
    L93:
        r39 = r40 | (r42 << r211);
        int r43 = r212;
    L96:
        if ((r39 & Segment.SHARE_MINIMUM) == 0) goto L98;
        r17[r21] = r24;
        r21 = r21 + 1;
    L98:
        int r44 = r39 & 255;
        if (r44 < 51) goto L130;
        int r45 = r43 + 1;
        int r46 = r1.charAt(r43);
        char r47 = 55296;
        if (r46 < 55296) goto L107;
        int r48 = r46 & 8191;
        int r213 = 13;
    L103:
        int r214 = r45 + 1;
        char r49 = r1.charAt(r45);
        if (r49 < r47) goto L106;
        r48 = r48 | ((r49 & 8191) << r213);
        r213 = r213 + 13;
        r45 = r214;
        r47 = 55296;
        goto L103
    L106:
        r46 = r48 | (r49 << r213);
        r45 = r214;
    L107:
        int r50 = r44 - 51;
        int r215 = r45;
        if (r50 != 9) goto L110;
    L119:
        int r51 = r24 / 3;
        int r52 = r19 + 1;
        r116[(r51 + r51) + 1] = r111[r19];
    L120:
        r19 = r52;
    L121:
        int r53 = r46 + r46;
        Object r54 = r111[r53];
        if ((r54 instanceof Field) == false) goto L124;
        Field r55 = (Field) r54;
    L125:
        int r56 = r16;
        int r57 = (int) r20.objectFieldOffset(r55);
        int r58 = r53 + 1;
        Object r117 = r111[r58];
        if ((r117 instanceof Field) == false) goto L128;
        Field r118 = (Field) r117;
    L129:
        int r59 = r56;
        int r216 = (int) r20.objectFieldOffset(r118);
        int r217 = r215;
        int r60 = 0;
        r1 = r1;
    L187:
        int r61 = r24 + 1;
        r115[r24] = r26;
        int r62 = r61 + 1;
        if ((r39 & 512) == 0) goto L190;
        int r63 = 536870912;
    L192:
        if ((r39 & 256) == 0) goto L194;
        int r64 = 268435456;
    L195:
        r115[r61] = r57 | ((r64 | r63) | (r44 << 20));
        r24 = r62 + 1;
        r115[r62] = (r60 << 20) | r216;
        r6 = r217;
        r2 = r2;
        r16 = r59;
        r1 = r1;
        r18 = r18;
        r5 = 55296;
        goto L78
    L194:
        r64 = 0;
        goto L195
    L190:
        r63 = 0;
        goto L192
    L128:
        r118 = zzF(r112, (String) r117);
        r111[r58] = r118;
        goto L129
    L124:
        r55 = zzF(r112, (String) r54);
        r111[r53] = r55;
        goto L125
    L110:
        if (r50 == 17) goto L119;
        if (r50 != 12) goto L121;
        if (r0.zzc() != 1) goto L117;
    L118:
        int r65 = r24 / 3;
        r52 = r19 + 1;
        r116[(r65 + r65) + 1] = r111[r19];
        goto L120
    L117:
        if ((r39 & 2048) == 0) goto L121;
    L130:
        r59 = r16;
        int r66 = r19 + 1;
        Field r119 = zzF(r112, (String) r111[r19]);
        if (r44 != 9) goto L133;
    L162:
        r59 = r59;
        int r120 = r24 / 3;
        r116[(r120 + r120) + 1] = r119.getType();
    L163:
        int r121 = (int) r20.objectFieldOffset(r119);
        r216 = 1048575;
        if ((r39 & 4096) != 0) goto L166;
    L180:
        r217 = r43;
        r60 = 0;
    L182:
        if (r44 >= 18) goto L184;
    L186:
        r19 = r66;
        r57 = r121;
        goto L187
    L184:
        if (r44 > 49) goto L186;
        r17[r23] = r121;
        r23 = r23 + 1;
        goto L186
    L166:
        if (r44 > 17) goto L180;
        int r122 = r43 + 1;
        int r67 = r1.charAt(r43);
        if (r67 < 55296) goto L174;
        int r68 = r67 & 8191;
        int r218 = 13;
    L170:
        r217 = r122 + 1;
        char r123 = r1.charAt(r122);
        if (r123 < 55296) goto L173;
        r68 = r68 | ((r123 & 8191) << r218);
        r218 = r218 + 13;
        r122 = r217;
        goto L170
    L173:
        r67 = r68 | (r123 << r218);
    L175:
        int r124 = (r13 + r13) + (r67 / 32);
        Object r69 = r111[r124];
        if ((r69 instanceof Field) == false) goto L178;
        Field r70 = (Field) r69;
    L179:
        r60 = r67 % 32;
        r216 = (int) r20.objectFieldOffset(r70);
        goto L182
    L178:
        r70 = zzF(r112, (String) r69);
        r111[r124] = r70;
        goto L179
    L174:
        r217 = r122;
        goto L175
    L133:
        if (r44 == 17) goto L162;
        if (r44 != 27) goto L138;
    L160:
        r59 = r59;
        int r125 = r24 / 3;
        int r219 = r66 + 1;
        r116[(r125 + r125) + 1] = r111[r66];
    L161:
        r66 = r219;
        goto L163
    L138:
        if (r44 == 49) goto L160;
        if (r44 != 12) goto L143;
    L155:
        r59 = r59;
        if (r0.zzc() != 1) goto L158;
    L159:
        int r126 = r24 / 3;
        r219 = r66 + 1;
        r116[(r126 + r126) + 1] = r111[r66];
        goto L161
    L158:
        if ((r39 & 2048) == 0) goto L163;
    L143:
        if (r44 == 30) goto L155;
        if (r44 == 44) goto L155;
        if (r44 != 50) goto L163;
        int r127 = r22 + 1;
        r17[r22] = r24;
        int r220 = r24 / 3;
        int r221 = r66 + 1;
        int r222 = r220 + r220;
        r116[r222] = r111[r66];
        if ((r39 & 2048) == 0) goto L152;
        r66 = r221 + 1;
        r116[r222 + 1] = r111[r221];
        r22 = r127;
        goto L163
    L152:
        r22 = r127;
        r66 = r221;
        goto L163
    L94:
        r43 = r210;
        goto L96
    L86:
        r38 = r25;
        goto L87
    L197:
        return new zzdi(r115, r116, r16, r18, r0.zza(), r0.zzc(), false, r17, r110, r113, r32, r33, r34, r35, r36);
    L20:
        int r71 = r6 + 1;
        int r72 = r1.charAt(r6);
        if (r72 < 55296) goto L27;
        int r73 = r72 & 8191;
        int r74 = 13;
    L23:
        int r128 = r71 + 1;
        char r75 = r1.charAt(r71);
        if (r75 < 55296) goto L26;
        r73 = r73 | ((r75 & 8191) << r74);
        r74 = r74 + 13;
        r71 = r128;
        goto L23
    L26:
        r72 = r73 | (r75 << r74);
        r71 = r128;
    L27:
        int r76 = r71 + 1;
        int r77 = r1.charAt(r71);
        if (r77 < 55296) goto L34;
        int r78 = r77 & 8191;
        int r129 = 13;
    L30:
        int r130 = r76 + 1;
        char r79 = r1.charAt(r76);
        if (r79 < 55296) goto L33;
        r78 = r78 | ((r79 & 8191) << r129);
        r129 = r129 + 13;
        r76 = r130;
        goto L30
    L33:
        r77 = r78 | (r79 << r129);
        r76 = r130;
    L34:
        int r131 = r76 + 1;
        int r80 = r1.charAt(r76);
        if (r80 < 55296) goto L41;
        int r81 = r80 & 8191;
        int r132 = 13;
    L37:
        int r133 = r131 + 1;
        char r134 = r1.charAt(r131);
        if (r134 < 55296) goto L40;
        r81 = r81 | ((r134 & 8191) << r132);
        r132 = r132 + 13;
        r131 = r133;
        goto L37
    L40:
        r80 = r81 | (r134 << r132);
        r131 = r133;
    L41:
        int r135 = r131 + 1;
        int r136 = r1.charAt(r131);
        if (r136 < 55296) goto L48;
        int r137 = r136 & 8191;
        int r138 = 13;
    L44:
        int r139 = r135 + 1;
        char r140 = r1.charAt(r135);
        if (r140 < 55296) goto L47;
        r137 = r137 | ((r140 & 8191) << r138);
        r138 = r138 + 13;
        r135 = r139;
        goto L44
    L47:
        r136 = r137 | (r140 << r138);
        r135 = r139;
    L48:
        int r141 = r135 + 1;
        r14 = r1.charAt(r135);
        if (r14 < 55296) goto L55;
        int r142 = r14 & 8191;
        int r143 = 13;
    L51:
        int r144 = r141 + 1;
        char r145 = r1.charAt(r141);
        if (r145 < 55296) goto L54;
        r142 = r142 | ((r145 & 8191) << r143);
        r143 = r143 + 13;
        r141 = r144;
        goto L51
    L54:
        r14 = r142 | (r145 << r143);
        r141 = r144;
    L55:
        int r146 = r141 + 1;
        r15 = r1.charAt(r141);
        if (r15 < 55296) goto L62;
        int r147 = r15 & 8191;
        int r148 = 13;
    L58:
        int r149 = r146 + 1;
        char r150 = r1.charAt(r146);
        if (r150 < 55296) goto L61;
        r147 = r147 | ((r150 & 8191) << r148);
        r148 = r148 + 13;
        r146 = r149;
        goto L58
    L61:
        r15 = r147 | (r150 << r148);
        r146 = r149;
    L62:
        int r151 = r146 + 1;
        int r152 = r1.charAt(r146);
        if (r152 < 55296) goto L69;
        int r153 = r152 & 8191;
        int r154 = 13;
    L65:
        int r155 = r151 + 1;
        char r156 = r1.charAt(r151);
        if (r156 < 55296) goto L68;
        r153 = r153 | ((r156 & 8191) << r154);
        r154 = r154 + 13;
        r151 = r155;
        goto L65
    L68:
        r152 = r153 | (r156 << r154);
        r151 = r155;
    L69:
        int r157 = r151 + 1;
        int r158 = r1.charAt(r151);
        if (r158 < 55296) goto L76;
        int r159 = r158 & 8191;
        int r160 = 13;
    L72:
        int r161 = r157 + 1;
        char r162 = r1.charAt(r157);
        if (r162 < 55296) goto L75;
        r159 = r159 | ((r162 & 8191) << r160);
        r160 = r160 + 13;
        r157 = r161;
        goto L72
    L75:
        r158 = r159 | (r162 << r160);
        r157 = r161;
    L76:
        r19 = (r72 + r72) + r77;
        r17 = new int[(r158 + r15) + r152];
        r16 = r80;
        r110 = r158;
        r13 = r72;
        r18 = r136;
        r6 = r157;
        goto L77
    L10:
        r7 = 1;
        goto L11
    L198:
        zzed r82 = (zzed) r31;
        throw null;
    }

    private static double zzm(Object r0, long r1) {
        return ((Double) zzeq.zzf(r0, r1)).doubleValue();
    }

    private static float zzn(Object r0, long r1) {
        return ((Float) zzeq.zzf(r0, r1)).floatValue();
    }

    private final int zzo(Object r17) {
        Unsafe r2 = zzb;
        int r3 = 1048575;
        int r5 = 0;
        int r6 = 0;
        int r7 = 1048575;
        int r8 = 0;
    L4:
        if (r5 >= this.zzc.length) goto L198;
        int r9 = zzy(r5);
        int[] r10 = this.zzc;
        int r11 = r10[r5];
        int r12 = zzx(r9);
        if (r12 > 17) goto L11;
        int r13 = r10[r5 + 2];
        int r14 = r13 & r3;
        int r15 = r13 >>> 20;
        if (r14 == r7) goto L10;
        r8 = r2.getInt(r17, r14);
        r7 = r14;
    L10:
        int r16 = 1 << r15;
    L12:
        long r4 = r9 & r3;
        switch(r12) {
            case 0: goto L195;
            case 1: goto L192;
            case 2: goto L188;
            case 3: goto L185;
            case 4: goto L181;
            case 5: goto L178;
            case 6: goto L175;
            case 7: goto L172;
            case 8: goto L166;
            case 9: goto L163;
            case 10: goto L159;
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
            case 35: goto L115;
            case 36: goto L112;
            case 37: goto L109;
            case 38: goto L106;
            case 39: goto L103;
            case 40: goto L100;
            case 41: goto L97;
            case 42: goto L94;
            case 43: goto L91;
            case 44: goto L88;
            case 45: goto L85;
            case 46: goto L82;
            case 47: goto L79;
            case 48: goto L76;
            case 49: goto L75;
            case 50: goto L74;
            case 51: goto L72;
            case 52: goto L69;
            case 53: goto L66;
            case 54: goto L63;
            case 55: goto L59;
            case 56: goto L56;
            case 57: goto L53;
            case 58: goto L50;
            case 59: goto L44;
            case 60: goto L41;
            case 61: goto L37;
            case 62: goto L34;
            case 63: goto L31;
            case 64: goto L28;
            case 65: goto L25;
            case 66: goto L22;
            case 67: goto L19;
            case 68: goto L16;
            default: goto L197;
        };
    L74:
        zzda.zza(r11, r2.getObject(r17, r4), zzC(r5));
        goto L197
    L75:
        int r18 = zzdr.zzi(r11, (List) r2.getObject(r17, r4), zzB(r5));
    L128:
        r6 = r6 + r18;
        goto L197
    L76:
        int r19 = zzdr.zzs((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L117:
        int r20 = zzbi.zzx(r11 << 3) + zzbi.zzx(r19);
    L118:
        r6 = r6 + (r20 + r19);
        goto L197
    L79:
        r19 = zzdr.zzq((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L82:
        r19 = zzdr.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L85:
        r19 = zzdr.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L88:
        r19 = zzdr.zzd((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L91:
        r19 = zzdr.zzv((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L94:
        List r21 = (List) r2.getObject(r17, r4);
        int r22 = zzdr.zza;
        r19 = r21.size();
        if (r19 <= 0) goto L197;
    L97:
        r19 = zzdr.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L100:
        r19 = zzdr.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L103:
        r19 = zzdr.zzk((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L106:
        r19 = zzdr.zzx((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L109:
        r19 = zzdr.zzm((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L112:
        r19 = zzdr.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L115:
        r19 = zzdr.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L119:
        r18 = zzdr.zzr(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L120:
        r18 = zzdr.zzp(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L121:
        r18 = zzdr.zzg(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L122:
        r18 = zzdr.zze(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L123:
        r18 = zzdr.zzc(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L124:
        r18 = zzdr.zzu(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L125:
        r18 = zzdr.zzb(r11, (List) r2.getObject(r17, r4));
        goto L128
    L126:
        r18 = zzdr.zzo(r11, (List) r2.getObject(r17, r4), zzB(r5));
        goto L128
    L127:
        r18 = zzdr.zzt(r11, (List) r2.getObject(r17, r4));
        goto L128
    L130:
        int r23 = zzdr.zza(r11, (List) r2.getObject(r17, r4), false);
    L136:
        r6 = r6 + r23;
        goto L197
    L131:
        r23 = zzdr.zzj(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L132:
        r23 = zzdr.zzw(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L133:
        r23 = zzdr.zzl(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L134:
        r23 = zzdr.zze(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L135:
        r23 = zzdr.zzg(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L16:
        if (zzT(r17, r11, r5) == false) goto L197;
        r18 = zzbi.zzt(r11, (zzdf) r2.getObject(r17, r4), zzB(r5));
        goto L128
    L19:
        if (zzT(r17, r11, r5) == false) goto L197;
        long r24 = zzz(r17, r4);
        r6 = r6 + (zzbi.zzx(r11 << 3) + zzbi.zzy((r24 >> 63) ^ (r24 + r24)));
        goto L197
    L22:
        if (zzT(r17, r11, r5) == false) goto L197;
        int r25 = zzp(r17, r4);
        r20 = zzbi.zzx(r11 << 3);
        r19 = zzbi.zzx((r25 >> 31) ^ (r25 + r25));
        goto L118
    L25:
        if (zzT(r17, r11, r5) == false) goto L197;
    L73:
        r18 = zzbi.zzx(r11 << 3) + 8;
        goto L128
    L28:
        if (zzT(r17, r11, r5) == false) goto L197;
    L70:
        r18 = zzbi.zzx(r11 << 3) + 4;
        goto L128
    L31:
        if (zzT(r17, r11, r5) == false) goto L197;
    L60:
        int r26 = r11 << 3;
        r19 = zzbi.zzu(zzp(r17, r4));
    L61:
        r20 = zzbi.zzx(r26);
        goto L118
    L34:
        if (zzT(r17, r11, r5) == false) goto L197;
        r26 = r11 << 3;
        r19 = zzbi.zzx(zzp(r17, r4));
        goto L61
    L37:
        if (zzT(r17, r11, r5) == false) goto L197;
        Object r27 = r2.getObject(r17, r4);
    L39:
        int r28 = zzbi.zzb;
        int r29 = ((zzba) r27).zzd();
        r18 = zzbi.zzx(r11 << 3) + (zzbi.zzx(r29) + r29);
        goto L128
    L41:
        if (zzT(r17, r11, r5) == false) goto L197;
        r18 = zzdr.zzn(r11, r2.getObject(r17, r4), zzB(r5));
        goto L128
    L44:
        if (zzT(r17, r11, r5) == false) goto L197;
        r27 = r2.getObject(r17, r4);
        if ((r27 instanceof zzba) == true) goto L39;
        r26 = r11 << 3;
        r19 = zzbi.zzw((String) r27);
        goto L61
    L50:
        if (zzT(r17, r11, r5) == false) goto L197;
        r18 = zzbi.zzx(r11 << 3) + 1;
        goto L128
    L53:
        if (zzT(r17, r11, r5) == false) goto L197;
    L56:
        if (zzT(r17, r11, r5) == false) goto L197;
    L59:
        if (zzT(r17, r11, r5) == false) goto L197;
    L63:
        if (zzT(r17, r11, r5) == false) goto L197;
    L67:
        r19 = zzbi.zzy(zzz(r17, r4));
        r20 = zzbi.zzx(r11 << 3);
        goto L118
    L66:
        if (zzT(r17, r11, r5) == false) goto L197;
    L69:
        if (zzT(r17, r11, r5) == false) goto L197;
    L72:
        if (zzT(r17, r11, r5) == false) goto L197;
    L138:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzbi.zzt(r11, (zzdf) r2.getObject(r17, r4), zzB(r5));
        goto L136
    L141:
        if ((r16 & r8) == 0) goto L197;
        long r30 = r2.getLong(r17, r4);
        r6 = r6 + (zzbi.zzx(r11 << 3) + zzbi.zzy((r30 >> 63) ^ (r30 + r30)));
        goto L197
    L144:
        if ((r8 & r16) == 0) goto L197;
        int r31 = r2.getInt(r17, r4);
        int r32 = zzbi.zzx(r11 << 3);
        int r33 = zzbi.zzx((r31 >> 31) ^ (r31 + r31));
    L190:
        r6 = r6 + (r32 + r33);
        goto L197
    L147:
        if ((r8 & r16) == 0) goto L197;
    L196:
        r23 = zzbi.zzx(r11 << 3) + 8;
        goto L136
    L150:
        if ((r8 & r16) == 0) goto L197;
    L193:
        r23 = zzbi.zzx(r11 << 3) + 4;
        goto L136
    L153:
        if ((r8 & r16) == 0) goto L197;
    L182:
        int r34 = r11 << 3;
        r33 = zzbi.zzu(r2.getInt(r17, r4));
    L183:
        r32 = zzbi.zzx(r34);
        goto L190
    L156:
        if ((r8 & r16) == 0) goto L197;
        r34 = r11 << 3;
        r33 = zzbi.zzx(r2.getInt(r17, r4));
        goto L183
    L159:
        if ((r8 & r16) == 0) goto L197;
        Object r35 = r2.getObject(r17, r4);
    L161:
        int r36 = zzbi.zzb;
        int r37 = ((zzba) r35).zzd();
        r23 = zzbi.zzx(r11 << 3) + (zzbi.zzx(r37) + r37);
        goto L136
    L163:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzdr.zzn(r11, r2.getObject(r17, r4), zzB(r5));
        goto L136
    L166:
        if ((r8 & r16) == 0) goto L197;
        r35 = r2.getObject(r17, r4);
        if ((r35 instanceof zzba) == true) goto L161;
        r34 = r11 << 3;
        r33 = zzbi.zzw((String) r35);
        goto L183
    L172:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzbi.zzx(r11 << 3) + 1;
        goto L136
    L175:
        if ((r8 & r16) == 0) goto L197;
    L178:
        if ((r8 & r16) == 0) goto L197;
    L181:
        if ((r8 & r16) == 0) goto L197;
    L185:
        if ((r8 & r16) == 0) goto L197;
    L189:
        r33 = zzbi.zzy(r2.getLong(r17, r4));
        r32 = zzbi.zzx(r11 << 3);
        goto L190
    L188:
        if ((r8 & r16) == 0) goto L197;
    L192:
        if ((r8 & r16) == 0) goto L197;
    L195:
        if ((r8 & r16) != 0) goto L196;
    L197:
        r5 = r5 + 3;
        r3 = 1048575;
        goto L4
    L11:
        r16 = 0;
        goto L12
    L198:
        zzeg r38 = this.zzm;
        int r39 = r6 + r38.zza(r38.zzd(r17));
        if (this.zzh == true) goto L201;
        return r39;
    L201:
        this.zzn.zza(r17);
        throw null;
    }

    private static int zzp(Object r0, long r1) {
        return ((Integer) zzeq.zzf(r0, r1)).intValue();
    }

    private final int zzq(Object r1, byte[] r2, int r3, int r4, int r5, long r6, zzan r8) throws IOException {
        Unsafe r7 = zzb;
        Object r9 = zzC(r5);
        Object r10 = r7.getObject(r1, r6);
        if (((zzcz) r10).zze() == true) goto L6;
        zzcz r11 = zzcz.zza().zzb();
        zzda.zzb(r11, r10);
        r7.putObject(r1, r6, r11);
    L6:
        zzcy r12 = (zzcy) r9;
        throw null;
    }

    private final int zzr(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, zzan r29) throws IOException {
        Unsafe r11 = zzb;
        long r12 = this.zzc[r28 + 2] & 1048575;
        switch(r25) {
            case 51: goto L67;
            case 52: goto L63;
            case 53: goto L60;
            case 54: goto L60;
            case 55: goto L57;
            case 56: goto L54;
            case 57: goto L50;
            case 58: goto L43;
            case 59: goto L30;
            case 60: goto L27;
            case 61: goto L24;
            case 62: goto L57;
            case 63: goto L15;
            case 64: goto L50;
            case 65: goto L54;
            case 66: goto L12;
            case 67: goto L9;
            case 68: goto L6;
            default: goto L101;
        };
    L9:
        if (r23 != 0) goto L88;
        int r2 = zzao.zzm(r18, r19, r29);
        r11.putObject(r17, r26, Long.valueOf(zzbe.zzc(r29.zzb)));
        r11.putInt(r17, r12, r22);
        return r2;
    L88:
        return r19;
    L12:
        if (r23 != 0) goto L89;
        int r3 = zzao.zzj(r18, r19, r29);
        r11.putObject(r17, r26, Integer.valueOf(zzbe.zzb(r29.zza)));
        r11.putInt(r17, r12, r22);
        return r3;
    L89:
        return r19;
    L15:
        if (r23 != 0) goto L90;
        int r4 = zzao.zzj(r18, r19, r29);
        int r5 = r29.zza;
        zzce r6 = zzA(r28);
        if (r6 != null) goto L19;
    L22:
        r11.putObject(r17, r26, Integer.valueOf(r5));
        r11.putInt(r17, r12, r22);
    L86:
        return r4;
    L19:
        if (r6.zza(r5) == true) goto L22;
        zzd(r17).zzj(r21, Long.valueOf(r5));
        goto L86
    L90:
        return r19;
    L24:
        if (r23 != 2) goto L91;
        int r7 = zzao.zza(r18, r19, r29);
        r11.putObject(r17, r26, r29.zzc);
        r11.putInt(r17, r12, r22);
        return r7;
    L91:
        return r19;
    L27:
        if (r23 != 2) goto L92;
        Object r13 = zzE(r17, r22, r28);
        int r8 = zzao.zzo(r13, zzB(r28), r18, r19, r20, r29);
        zzM(r17, r22, r28, r13);
        return r8;
    L92:
        return r19;
    L30:
        if (r23 != 2) goto L93;
        int r9 = zzao.zzj(r18, r19, r29);
        int r10 = r29.zza;
        if (r10 != 0) goto L35;
        r11.putObject(r17, r26, "");
    L42:
        r11.putInt(r17, r12, r22);
        return r9;
    L35:
        if ((r24 & 536870912) != 0) goto L37;
    L41:
        r11.putObject(r17, r26, new String(r18, r9, r10, zzcg.zzb));
        r9 = r9 + r10;
        goto L42
    L37:
        if (zzev.zze(r18, r9, r9 + r10) == true) goto L41;
        throw zzci.zzc();
    L93:
        return r19;
    L43:
        if (r23 != 0) goto L94;
        int r14 = zzao.zzm(r18, r19, r29);
        if (r29.zzb == 0) goto L47;
        boolean r15 = true;
    L48:
        r11.putObject(r17, r26, Boolean.valueOf(r15));
        r11.putInt(r17, r12, r22);
        return r14;
    L47:
        r15 = false;
        goto L48
    L94:
        return r19;
    L50:
        if (r23 != 5) goto L95;
        r11.putObject(r17, r26, Integer.valueOf(zzao.zzb(r18, r19)));
        int r16 = r19 + 4;
        r11.putInt(r17, r12, r22);
        return r16;
    L95:
        return r19;
    L57:
        if (r23 != 0) goto L97;
        int r27 = zzao.zzj(r18, r19, r29);
        r11.putObject(r17, r26, Integer.valueOf(r29.zza));
        r11.putInt(r17, r12, r22);
        return r27;
    L97:
        return r19;
    L60:
        if (r23 != 0) goto L98;
        int r30 = zzao.zzm(r18, r19, r29);
        r11.putObject(r17, r26, Long.valueOf(r29.zzb));
        r11.putInt(r17, r12, r22);
        return r30;
    L98:
        return r19;
    L63:
        if (r23 != 5) goto L99;
        r11.putObject(r17, r26, Float.valueOf(Float.intBitsToFloat(zzao.zzb(r18, r19))));
        int r31 = r19 + 4;
        r11.putInt(r17, r12, r22);
        return r31;
    L99:
        return r19;
    L6:
        if (r23 != 3) goto L71;
        Object r110 = zzE(r17, r22, r28);
        int r32 = zzao.zzn(r110, zzB(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        zzM(r17, r22, r28, r110);
        return r32;
    L71:
        return r19;
    L54:
        if (r23 != 1) goto L96;
        r11.putObject(r17, r26, Long.valueOf(zzao.zzp(r18, r19)));
        int r33 = r19 + 8;
        r11.putInt(r17, r12, r22);
        return r33;
    L96:
        return r19;
    L67:
        if (r23 != 1) goto L100;
        r11.putObject(r17, r26, Double.valueOf(Double.longBitsToDouble(zzao.zzp(r18, r19))));
        int r34 = r19 + 8;
        r11.putInt(r17, r12, r22);
        return r34;
    L100:
        return r19;
    L101:
        return r19;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x01fe -> B:108:0x01dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0242 -> B:126:0x0219). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x02b7 -> B:164:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0195 -> B:78:0x0170). Please report as a decompilation issue!!! */
    private final int zzs(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, zzan r30) throws IOException {
        int r4 = r19;
        Unsafe r12 = zzb;
        zzcf r13 = (zzcf) r12.getObject(r17, r28);
        if (r13.zzc() == true) goto L10;
        int r14 = r13.size();
        if (r14 != 0) goto L7;
        int r15 = 10;
    L8:
        r13 = r13.zzd(r15);
        r12.putObject(r17, r28, r13);
        goto L10
    L7:
        r15 = r14 + r14;
    L10:
        switch(r27) {
            case 18: goto L246;
            case 19: goto L229;
            case 20: goto L214;
            case 21: goto L214;
            case 22: goto L209;
            case 23: goto L192;
            case 24: goto L175;
            case 25: goto L149;
            case 26: goto L102;
            case 27: goto L99;
            case 28: goto L72;
            case 29: goto L209;
            case 30: goto L45;
            case 31: goto L175;
            case 32: goto L192;
            case 33: goto L30;
            case 34: goto L15;
            case 35: goto L246;
            case 36: goto L229;
            case 37: goto L214;
            case 38: goto L214;
            case 39: goto L209;
            case 40: goto L192;
            case 41: goto L175;
            case 42: goto L149;
            case 43: goto L209;
            case 44: goto L45;
            case 45: goto L175;
            case 46: goto L192;
            case 47: goto L30;
            case 48: goto L15;
            default: goto L12;
        };
    L15:
        if (r23 != 2) goto L23;
        zzcu r16 = (zzcu) r13;
        int r1 = zzao.zzj(r18, r4, r30);
        int r2 = r30.zza + r1;
    L17:
        if (r1 >= r2) goto L19;
        r1 = zzao.zzm(r18, r1, r30);
        r16.zzf(zzbe.zzc(r30.zzb));
        goto L17
    L19:
        if (r1 != r2) goto L22;
        return r1;
    L22:
        throw zzci.zzg();
    L23:
        if (r23 != 0) goto L270;
        zzcu r110 = (zzcu) r13;
    L25:
        int r3 = zzao.zzm(r18, r4, r30);
        r110.zzf(zzbe.zzc(r30.zzb));
        if (r3 >= r20) goto L29;
        r4 = zzao.zzj(r18, r3, r30);
        if (r21 == r30.zza) goto L25;
    L29:
        return r3;
    L270:
        return r4;
    L30:
        if (r23 != 2) goto L38;
        zzcc r111 = (zzcc) r13;
        int r5 = zzao.zzj(r18, r4, r30);
        int r6 = r30.zza + r5;
    L32:
        if (r5 >= r6) goto L34;
        r5 = zzao.zzj(r18, r5, r30);
        r111.zzf(zzbe.zzb(r30.zza));
        goto L32
    L34:
        if (r5 != r6) goto L37;
        return r5;
    L37:
        throw zzci.zzg();
    L38:
        if (r23 != 0) goto L270;
        zzcc r112 = (zzcc) r13;
    L40:
        int r7 = zzao.zzj(r18, r4, r30);
        r112.zzf(zzbe.zzb(r30.zza));
        if (r7 >= r20) goto L44;
        r4 = zzao.zzj(r18, r7, r30);
        if (r21 == r30.zza) goto L40;
    L44:
        return r7;
    L45:
        if (r23 != 2) goto L47;
        int r8 = zzao.zzf(r18, r4, r13, r30);
    L49:
        zzce r9 = zzA(r24);
        zzeg r10 = this.zzm;
        int r11 = zzdr.zza;
        if (r9 == null) goto L333;
        Object r26 = null;
        if ((r13 instanceof RandomAccess) == false) goto L65;
        int r29 = r13.size();
        int r31 = 0;
        int r113 = 0;
    L54:
        if (r113 >= r29) goto L62;
        int r32 = ((Integer) r13.get(r113)).intValue();
        if (r9.zza(r32) == false) goto L60;
        if (r113 == r31) goto L59;
        r13.set(r31, Integer.valueOf(r32));
    L59:
        r31 = r31 + 1;
    L61:
        r113 = r113 + 1;
        goto L54
    L60:
        r26 = zzdr.zzA(r17, r22, r32, r26, r10);
        goto L61
    L62:
        if (r31 == r29) goto L333;
        r13.subList(r31, r29).clear();
        return r8;
    L65:
        Iterator r33 = r13.iterator();
    L67:
        if (r33.hasNext() == false) goto L333;
        int r34 = ((Integer) r33.next()).intValue();
        if (r9.zza(r34) == true) goto L67;
        r26 = zzdr.zzA(r17, r22, r34, r26, r10);
        r33.remove();
    L333:
        return r8;
    L47:
        if (r23 != 0) goto L270;
        r8 = zzao.zzl(r21, r18, r19, r20, r13, r30);
        goto L49
    L72:
        if (r23 != 2) goto L270;
        int r35 = zzao.zzj(r18, r4, r30);
        int r36 = r30.zza;
        if (r36 < 0) goto L98;
        if (r36 > (r18.length - r35)) goto L96;
        if (r36 != 0) goto L79;
    L78:
        r13.add(zzba.zzb);
    L80:
        if (r35 >= r20) goto L94;
        int r37 = zzao.zzj(r18, r35, r30);
        if (r21 != r30.zza) goto L94;
        r35 = zzao.zzj(r18, r37, r30);
        int r38 = r30.zza;
        if (r38 < 0) goto L93;
        if (r38 > (r18.length - r35)) goto L91;
        if (r38 == 0) goto L78;
    L79:
        r13.add(zzba.zzl(r18, r35, r38));
        r35 = r35 + r38;
        goto L80
    L91:
        throw zzci.zzg();
    L93:
        throw zzci.zzd();
    L94:
        return r35;
    L271:
        r13.add(zzba.zzl(r18, r35, r36));
        r35 = r35 + r36;
        goto L80
    L96:
        throw zzci.zzg();
    L98:
        throw zzci.zzd();
    L99:
        if (r23 != 2) goto L270;
        return zzao.zze(zzB(r24), r21, r18, r19, r20, r13, r30);
    L102:
        if (r23 != 2) goto L270;
        long r39 = r25 & 536870912;
        r4 = zzao.zzj(r18, r4, r30);
        if (r39 != 0) goto L123;
        int r40 = r30.zza;
        if (r40 < 0) goto L122;
        if (r40 != 0) goto L272;
    L108:
        r13.add("");
    L111:
        if (r4 >= r20) goto L270;
        int r41 = zzao.zzj(r18, r4, r30);
        if (r21 != r30.zza) goto L270;
        r4 = zzao.zzj(r18, r41, r30);
        int r42 = r30.zza;
        if (r42 < 0) goto L120;
        if (r42 == 0) goto L108;
        r13.add(new String(r18, r4, r42, zzcg.zzb));
        r4 = r4 + r42;
        goto L111
    L120:
        throw zzci.zzd();
    L272:
        r13.add(new String(r18, r4, r40, zzcg.zzb));
        r4 = r4 + r40;
        goto L111
    L122:
        throw zzci.zzd();
    L123:
        int r43 = r30.zza;
        if (r43 < 0) goto L148;
        if (r43 != 0) goto L127;
    L126:
        r13.add("");
    L131:
        if (r4 >= r20) goto L270;
        int r44 = zzao.zzj(r18, r4, r30);
        if (r21 != r30.zza) goto L270;
        r4 = zzao.zzj(r18, r44, r30);
        int r45 = r30.zza;
        if (r45 < 0) goto L144;
        if (r45 == 0) goto L126;
        int r46 = r4 + r45;
        if (zzev.zze(r18, r4, r46) == false) goto L142;
        r13.add(new String(r18, r4, r45, zzcg.zzb));
        r4 = r46;
        goto L131
    L142:
        throw zzci.zzc();
    L144:
        throw zzci.zzd();
    L127:
        int r47 = r4 + r43;
        if (zzev.zze(r18, r4, r47) == false) goto L146;
        r13.add(new String(r18, r4, r43, zzcg.zzb));
        r4 = r47;
        goto L131
    L146:
        throw zzci.zzc();
    L148:
        throw zzci.zzd();
    L149:
        if (r23 != 2) goto L161;
        zzap r114 = (zzap) r13;
        int r48 = zzao.zzj(r18, r4, r30);
        int r49 = r30.zza + r48;
    L151:
        if (r48 >= r49) goto L157;
        r48 = zzao.zzm(r18, r48, r30);
        if (r30.zzb == 0) goto L155;
        boolean r50 = true;
    L156:
        r114.zze(r50);
        goto L151
    L155:
        r50 = false;
        goto L156
    L157:
        if (r48 != r49) goto L160;
        return r48;
    L160:
        throw zzci.zzg();
    L161:
        if (r23 != 0) goto L270;
        zzap r115 = (zzap) r13;
        int r51 = zzao.zzm(r18, r4, r30);
        if (r30.zzb == 0) goto L165;
    L164:
        boolean r52 = true;
    L166:
        r115.zze(r52);
        if (r51 >= r20) goto L174;
        int r53 = zzao.zzj(r18, r51, r30);
        if (r21 != r30.zza) goto L174;
        r51 = zzao.zzm(r18, r53, r30);
        if (r30.zzb != 0) goto L164;
    L165:
        r52 = false;
    L174:
        return r51;
    L274:
        r52 = false;
        goto L166
    L175:
        if (r23 != 2) goto L183;
        zzcc r116 = (zzcc) r13;
        int r54 = zzao.zzj(r18, r4, r30);
        int r55 = r30.zza + r54;
    L177:
        if (r54 >= r55) goto L179;
        r116.zzf(zzao.zzb(r18, r54));
        r54 = r54 + 4;
        goto L177
    L179:
        if (r54 != r55) goto L182;
        return r54;
    L182:
        throw zzci.zzg();
    L183:
        if (r23 != 5) goto L270;
        zzcc r117 = (zzcc) r13;
        int r56 = zzao.zzb(r18, r19);
    L185:
        r117.zzf(r56);
        int r57 = r4 + 4;
        if (r57 >= r20) goto L191;
        r4 = zzao.zzj(r18, r57, r30);
        if (r21 != r30.zza) goto L191;
        r56 = zzao.zzb(r18, r4);
    L191:
        return r57;
    L192:
        if (r23 != 2) goto L200;
        zzcu r118 = (zzcu) r13;
        int r58 = zzao.zzj(r18, r4, r30);
        int r59 = r30.zza + r58;
    L194:
        if (r58 >= r59) goto L196;
        r118.zzf(zzao.zzp(r18, r58));
        r58 = r58 + 8;
        goto L194
    L196:
        if (r58 != r59) goto L199;
        return r58;
    L199:
        throw zzci.zzg();
    L200:
        if (r23 != 1) goto L270;
        zzcu r119 = (zzcu) r13;
        long r60 = zzao.zzp(r18, r19);
    L202:
        r119.zzf(r60);
        int r61 = r4 + 8;
        if (r61 >= r20) goto L208;
        r4 = zzao.zzj(r18, r61, r30);
        if (r21 != r30.zza) goto L208;
        r60 = zzao.zzp(r18, r4);
    L208:
        return r61;
    L209:
        if (r23 == 2) goto L334;
        if (r23 != 0) goto L270;
        return zzao.zzl(r21, r18, r19, r20, r13, r30);
    L334:
        return zzao.zzf(r18, r4, r13, r30);
    L214:
        if (r23 != 2) goto L222;
        zzcu r120 = (zzcu) r13;
        int r62 = zzao.zzj(r18, r4, r30);
        int r63 = r30.zza + r62;
    L216:
        if (r62 >= r63) goto L218;
        r62 = zzao.zzm(r18, r62, r30);
        r120.zzf(r30.zzb);
        goto L216
    L218:
        if (r62 != r63) goto L221;
        return r62;
    L221:
        throw zzci.zzg();
    L222:
        if (r23 != 0) goto L270;
        zzcu r121 = (zzcu) r13;
    L224:
        int r64 = zzao.zzm(r18, r4, r30);
        r121.zzf(r30.zzb);
        if (r64 >= r20) goto L228;
        r4 = zzao.zzj(r18, r64, r30);
        if (r21 == r30.zza) goto L224;
    L228:
        return r64;
    L229:
        if (r23 != 2) goto L237;
        zzbu r122 = (zzbu) r13;
        int r65 = zzao.zzj(r18, r4, r30);
        int r66 = r30.zza + r65;
    L231:
        if (r65 >= r66) goto L233;
        r122.zze(Float.intBitsToFloat(zzao.zzb(r18, r65)));
        r65 = r65 + 4;
        goto L231
    L233:
        if (r65 != r66) goto L236;
        return r65;
    L236:
        throw zzci.zzg();
    L237:
        if (r23 != 5) goto L270;
        zzbu r123 = (zzbu) r13;
        int r67 = zzao.zzb(r18, r19);
    L239:
        r123.zze(Float.intBitsToFloat(r67));
        int r68 = r4 + 4;
        if (r68 >= r20) goto L245;
        r4 = zzao.zzj(r18, r68, r30);
        if (r21 != r30.zza) goto L245;
        r67 = zzao.zzb(r18, r4);
    L245:
        return r68;
    L246:
        if (r23 != 2) goto L254;
        zzbk r124 = (zzbk) r13;
        int r69 = zzao.zzj(r18, r4, r30);
        int r70 = r30.zza + r69;
    L248:
        if (r69 >= r70) goto L250;
        r124.zze(Double.longBitsToDouble(zzao.zzp(r18, r69)));
        r69 = r69 + 8;
        goto L248
    L250:
        if (r69 != r70) goto L253;
        return r69;
    L253:
        throw zzci.zzg();
    L254:
        if (r23 != 1) goto L270;
        zzbk r125 = (zzbk) r13;
        long r71 = zzao.zzp(r18, r19);
    L256:
        r125.zze(Double.longBitsToDouble(r71));
        int r72 = r4 + 8;
        if (r72 >= r20) goto L262;
        r4 = zzao.zzj(r18, r72, r30);
        if (r21 != r30.zza) goto L262;
        r71 = zzao.zzp(r18, r4);
    L262:
        return r72;
    L12:
        if (r23 != 3) goto L270;
        zzdp r73 = zzB(r24);
        int r74 = (r21 & (-8)) | 4;
        int r75 = zzao.zzc(r73, r18, r19, r20, r74, r30);
    L14:
        r13.add(r30.zzc);
        if (r75 >= r20) goto L268;
        int r76 = zzao.zzj(r18, r75, r30);
        if (r21 != r30.zza) goto L268;
        r75 = zzao.zzc(r73, r18, r76, r20, r74, r30);
    L268:
        return r75;
    }

    private final int zzt(int r2) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzw(r2, 0);
    }

    private final int zzu(int r2, int r3) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzw(r2, r3);
    }

    private final int zzv(int r2) {
        return this.zzc[r2 + 2];
    }

    private final int zzw(int r6, int r7) {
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

    private static int zzx(int r0) {
        return (r0 >>> 20) & 255;
    }

    private final int zzy(int r2) {
        return this.zzc[r2 + 1];
    }

    private static long zzz(Object r0, long r1) {
        return ((Long) zzeq.zzf(r0, r1)).longValue();
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final int zza(Object r12) {
        zzew r0 = zzew.zza;
        if ((this.zzo - 1) == 0) goto L198;
        Unsafe r1 = zzb;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r2 >= this.zzc.length) goto L195;
        int r4 = zzy(r2);
        int r5 = zzx(r4);
        int r6 = this.zzc[r2];
        int r7 = r4 & 1048575;
        if (r5 >= zzbt.zzJ.zza()) goto L10;
    L12:
        long r8 = r7;
        switch(r5) {
            case 0: goto L192;
            case 1: goto L189;
            case 2: goto L184;
            case 3: goto L181;
            case 4: goto L176;
            case 5: goto L173;
            case 6: goto L170;
            case 7: goto L167;
            case 8: goto L161;
            case 9: goto L158;
            case 10: goto L154;
            case 11: goto L150;
            case 12: goto L147;
            case 13: goto L144;
            case 14: goto L141;
            case 15: goto L137;
            case 16: goto L133;
            case 17: goto L130;
            case 18: goto L127;
            case 19: goto L126;
            case 20: goto L125;
            case 21: goto L124;
            case 22: goto L123;
            case 23: goto L127;
            case 24: goto L126;
            case 25: goto L122;
            case 26: goto L121;
            case 27: goto L120;
            case 28: goto L119;
            case 29: goto L118;
            case 30: goto L117;
            case 31: goto L126;
            case 32: goto L127;
            case 33: goto L116;
            case 34: goto L115;
            case 35: goto L112;
            case 36: goto L109;
            case 37: goto L106;
            case 38: goto L103;
            case 39: goto L100;
            case 40: goto L97;
            case 41: goto L94;
            case 42: goto L91;
            case 43: goto L88;
            case 44: goto L85;
            case 45: goto L82;
            case 46: goto L79;
            case 47: goto L76;
            case 48: goto L73;
            case 49: goto L72;
            case 50: goto L71;
            case 51: goto L69;
            case 52: goto L66;
            case 53: goto L63;
            case 54: goto L60;
            case 55: goto L57;
            case 56: goto L54;
            case 57: goto L51;
            case 58: goto L48;
            case 59: goto L43;
            case 60: goto L40;
            case 61: goto L37;
            case 62: goto L34;
            case 63: goto L31;
            case 64: goto L28;
            case 65: goto L25;
            case 66: goto L22;
            case 67: goto L19;
            case 68: goto L16;
            default: goto L194;
        };
    L71:
        zzda.zza(r6, zzeq.zzf(r12, r8), zzC(r2));
        goto L194
    L72:
        int r9 = zzdr.zzi(r6, (List) zzeq.zzf(r12, r8), zzB(r2));
    L128:
        r3 = r3 + r9;
        goto L194
    L73:
        int r10 = zzdr.zzs((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L114:
        int r11 = r6 << 3;
        int r13 = zzbi.zzx(r11) + zzbi.zzx(r10);
    L187:
        r3 = r3 + (r13 + r10);
        goto L194
    L76:
        r10 = zzdr.zzq((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L79:
        r10 = zzdr.zzh((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L82:
        r10 = zzdr.zzf((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L85:
        r10 = zzdr.zzd((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L88:
        r10 = zzdr.zzv((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L91:
        List r14 = (List) r1.getObject(r12, r8);
        int r15 = zzdr.zza;
        r10 = r14.size();
        if (r10 <= 0) goto L194;
    L94:
        r10 = zzdr.zzf((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L97:
        r10 = zzdr.zzh((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L100:
        r10 = zzdr.zzk((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L103:
        r10 = zzdr.zzx((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L106:
        r10 = zzdr.zzm((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L109:
        r10 = zzdr.zzf((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L112:
        r10 = zzdr.zzh((List) r1.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L115:
        r9 = zzdr.zzr(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L116:
        r9 = zzdr.zzp(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L117:
        r9 = zzdr.zzc(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L118:
        r9 = zzdr.zzu(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L119:
        r9 = zzdr.zzb(r6, (List) zzeq.zzf(r12, r8));
        goto L128
    L120:
        r9 = zzdr.zzo(r6, (List) zzeq.zzf(r12, r8), zzB(r2));
        goto L128
    L121:
        r9 = zzdr.zzt(r6, (List) zzeq.zzf(r12, r8));
        goto L128
    L122:
        r9 = zzdr.zza(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L123:
        r9 = zzdr.zzj(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L124:
        r9 = zzdr.zzw(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L125:
        r9 = zzdr.zzl(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L126:
        r9 = zzdr.zze(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L127:
        r9 = zzdr.zzg(r6, (List) zzeq.zzf(r12, r8), false);
        goto L128
    L16:
        if (zzT(r12, r6, r2) == false) goto L194;
    L131:
        r9 = zzbi.zzt(r6, (zzdf) zzeq.zzf(r12, r8), zzB(r2));
        goto L128
    L19:
        if (zzT(r12, r6, r2) == false) goto L194;
        long r16 = zzz(r12, r8);
    L135:
        r9 = zzbi.zzx(r6 << 3) + zzbi.zzy((r16 + r16) ^ (r16 >> 63));
        goto L128
    L22:
        if (zzT(r12, r6, r2) == false) goto L194;
        int r17 = zzp(r12, r8);
    L139:
        int r18 = r6 << 3;
        r13 = zzbi.zzx(r18);
        r10 = zzbi.zzx((r17 >> 31) ^ (r17 + r17));
        goto L187
    L25:
        if (zzT(r12, r6, r2) == false) goto L194;
    L193:
        r9 = zzbi.zzx(r6 << 3) + 8;
        goto L128
    L28:
        if (zzT(r12, r6, r2) == false) goto L194;
    L190:
        r9 = zzbi.zzx(r6 << 3) + 4;
        goto L128
    L31:
        if (zzT(r12, r6, r2) == false) goto L194;
    L58:
        int r19 = zzp(r12, r8);
    L178:
        int r20 = r6 << 3;
        r10 = zzbi.zzu(r19);
    L179:
        r13 = zzbi.zzx(r20);
        goto L187
    L34:
        if (zzT(r12, r6, r2) == false) goto L194;
        int r21 = zzp(r12, r8);
    L152:
        r20 = r6 << 3;
        r10 = zzbi.zzx(r21);
        goto L179
    L37:
        if (zzT(r12, r6, r2) == false) goto L194;
    L155:
        Object r22 = zzeq.zzf(r12, r8);
    L156:
        int r23 = r6 << 3;
        int r24 = zzbi.zzb;
        int r25 = ((zzba) r22).zzd();
        r9 = zzbi.zzx(r23) + (zzbi.zzx(r25) + r25);
        goto L128
    L40:
        if (zzT(r12, r6, r2) == false) goto L194;
    L159:
        r9 = zzdr.zzn(r6, zzeq.zzf(r12, r8), zzB(r2));
        goto L128
    L43:
        if (zzT(r12, r6, r2) == false) goto L194;
        r22 = zzeq.zzf(r12, r8);
        if ((r22 instanceof zzba) == true) goto L156;
    L165:
        r20 = r6 << 3;
        r10 = zzbi.zzw((String) r22);
        goto L179
    L48:
        if (zzT(r12, r6, r2) == false) goto L194;
    L168:
        r9 = zzbi.zzx(r6 << 3) + 1;
        goto L128
    L51:
        if (zzT(r12, r6, r2) == false) goto L194;
    L54:
        if (zzT(r12, r6, r2) == false) goto L194;
    L57:
        if (zzT(r12, r6, r2) == false) goto L194;
    L60:
        if (zzT(r12, r6, r2) == false) goto L194;
    L64:
        long r26 = zzz(r12, r8);
    L186:
        r10 = zzbi.zzy(r26);
        r13 = zzbi.zzx(r6 << 3);
        goto L187
    L63:
        if (zzT(r12, r6, r2) == false) goto L194;
    L66:
        if (zzT(r12, r6, r2) == false) goto L194;
    L69:
        if (zzT(r12, r6, r2) == false) goto L194;
    L130:
        if (zzP(r12, r2) == false) goto L194;
    L133:
        if (zzP(r12, r2) == false) goto L194;
        r16 = zzeq.zzd(r12, r8);
        goto L135
    L137:
        if (zzP(r12, r2) == false) goto L194;
        r17 = zzeq.zzc(r12, r8);
        goto L139
    L141:
        if (zzP(r12, r2) == false) goto L194;
    L144:
        if (zzP(r12, r2) == false) goto L194;
    L147:
        if (zzP(r12, r2) == false) goto L194;
    L177:
        r19 = zzeq.zzc(r12, r8);
        goto L178
    L150:
        if (zzP(r12, r2) == false) goto L194;
        r21 = zzeq.zzc(r12, r8);
        goto L152
    L154:
        if (zzP(r12, r2) == false) goto L194;
    L158:
        if (zzP(r12, r2) == false) goto L194;
    L161:
        if (zzP(r12, r2) == false) goto L194;
        r22 = zzeq.zzf(r12, r8);
        if ((r22 instanceof zzba) == false) goto L165;
    L167:
        if (zzP(r12, r2) == false) goto L194;
    L170:
        if (zzP(r12, r2) == false) goto L194;
    L173:
        if (zzP(r12, r2) == false) goto L194;
    L176:
        if (zzP(r12, r2) == false) goto L194;
    L181:
        if (zzP(r12, r2) == false) goto L194;
    L185:
        r26 = zzeq.zzd(r12, r8);
        goto L186
    L184:
        if (zzP(r12, r2) == false) goto L194;
    L189:
        if (zzP(r12, r2) == false) goto L194;
    L192:
        if (zzP(r12, r2) == true) goto L193;
    L194:
        r2 = r2 + 3;
        goto L6
    L10:
        if (r5 > zzbt.zzW.zza()) goto L12;
        int r27 = this.zzc[r2 + 2];
        goto L12
    L195:
        zzeg r28 = this.zzm;
        return r3 + r28.zza(r28.zzd(r12));
    L198:
        return zzo(r12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final int zzb(Object r10) {
        int r0 = this.zzc.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L82;
        int r3 = zzy(r1);
        int r4 = this.zzc[r1];
        long r5 = 1048575 & r3;
        int r7 = 37;
        switch(zzx(r3)) {
            case 0: goto L78;
            case 1: goto L75;
            case 2: goto L74;
            case 3: goto L74;
            case 4: goto L73;
            case 5: goto L74;
            case 6: goto L73;
            case 7: goto L71;
            case 8: goto L70;
            case 9: goto L66;
            case 10: goto L64;
            case 11: goto L73;
            case 12: goto L73;
            case 13: goto L73;
            case 14: goto L74;
            case 15: goto L73;
            case 16: goto L74;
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
            default: goto L81;
        };
    L61:
        Object r6 = zzeq.zzf(r10, r5);
        if (r6 != null) goto L68;
    L69:
        r2 = (r2 * 53) + r7;
    L68:
        r7 = r6.hashCode();
    L64:
        int r8 = r2 * 53;
        Object r9 = zzeq.zzf(r10, r5);
    L65:
        int r11 = r9.hashCode();
    L77:
        r2 = r8 + r11;
        goto L81
    L66:
        r6 = zzeq.zzf(r10, r5);
        if (r6 == null) goto L69;
    L70:
        r8 = r2 * 53;
        r11 = ((String) zzeq.zzf(r10, r5)).hashCode();
        goto L77
    L71:
        r8 = r2 * 53;
        boolean r12 = zzeq.zzw(r10, r5);
    L72:
        r11 = zzcg.zza(r12);
        goto L77
    L73:
        r8 = r2 * 53;
        r11 = zzeq.zzc(r10, r5);
        goto L77
    L74:
        int r13 = r2 * 53;
        long r14 = zzeq.zzd(r10, r5);
    L80:
        byte[] r15 = zzcg.zzd;
        r2 = r13 + ((int) (r14 ^ (r14 >>> 32)));
        goto L81
    L75:
        r8 = r2 * 53;
        float r16 = zzeq.zzb(r10, r5);
    L76:
        r11 = Float.floatToIntBits(r16);
        goto L77
    L78:
        r13 = r2 * 53;
        double r17 = zzeq.zza(r10, r5);
    L79:
        r14 = Double.doubleToLongBits(r17);
        goto L80
    L8:
        if (zzT(r10, r4, r1) == false) goto L81;
    L33:
        r9 = zzeq.zzf(r10, r5);
        r8 = r2 * 53;
        goto L65
    L11:
        if (zzT(r10, r4, r1) == false) goto L81;
    L54:
        r13 = r2 * 53;
        r14 = zzz(r10, r5);
        goto L80
    L14:
        if (zzT(r10, r4, r1) == false) goto L81;
    L48:
        r8 = r2 * 53;
        r11 = zzp(r10, r5);
        goto L77
    L17:
        if (zzT(r10, r4, r1) == false) goto L81;
    L20:
        if (zzT(r10, r4, r1) == false) goto L81;
    L23:
        if (zzT(r10, r4, r1) == false) goto L81;
    L26:
        if (zzT(r10, r4, r1) == false) goto L81;
    L29:
        if (zzT(r10, r4, r1) == false) goto L81;
    L32:
        if (zzT(r10, r4, r1) == false) goto L81;
    L35:
        if (zzT(r10, r4, r1) == false) goto L81;
    L38:
        if (zzT(r10, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r12 = zzU(r10, r5);
        goto L72
    L41:
        if (zzT(r10, r4, r1) == false) goto L81;
    L44:
        if (zzT(r10, r4, r1) == false) goto L81;
    L47:
        if (zzT(r10, r4, r1) == false) goto L81;
    L50:
        if (zzT(r10, r4, r1) == false) goto L81;
    L53:
        if (zzT(r10, r4, r1) == false) goto L81;
    L56:
        if (zzT(r10, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r16 = zzn(r10, r5);
        goto L76
    L59:
        if (zzT(r10, r4, r1) == false) goto L81;
        r13 = r2 * 53;
        r17 = zzm(r10, r5);
    L81:
        r1 = r1 + 3;
        goto L3
    L82:
        int r18 = (r2 * 53) + this.zzm.zzd(r10).hashCode();
        if (this.zzh == true) goto L85;
        return r18;
    L85:
        this.zzn.zza(r10);
        throw null;
    }

    final int zzc(Object r29, byte[] r30, int r31, int r32, int r33, zzan r34) throws IOException {
        zzdi<T> r15 = this;
        Object r14 = r29;
        byte[] r12 = r30;
        r32 = r32;
        int r11 = r33;
        zzan r9 = r34;
        zzG(r29);
        Unsafe r10 = zzb;
        int r8 = -1;
        int r0 = r31;
        int r1 = -1;
        int r2 = 0;
        int r3 = 0;
        int r5 = 0;
        int r6 = 1048575;
    L4:
        if (r0 >= r32) goto L139;
        int r4 = r0 + 1;
        byte r7 = r12[r0];
        if (r7 >= 0) goto L8;
        int r13 = zzao.zzk(r7, r12, r4, r9);
        int r16 = r9.zza;
        r4 = r13;
    L9:
        int r17 = r16 >>> 3;
        if (r17 <= r1) goto L12;
        int r18 = r15.zzu(r17, r2 / 3);
    L13:
        int r19 = r18;
        if (r19 == r8) goto L15;
        int r20 = r16 & 7;
        int[] r21 = r15.zzc;
        int r22 = r21[r19 + 1];
        int r110 = zzx(r22);
        int r23 = r4;
        int r24 = r16;
        long r25 = r22 & 1048575;
        if (r110 <= 17) goto L18;
        if (r110 == 27) goto L96;
        int r26 = r5;
        int r27 = r6;
        if (r110 > 49) goto L112;
        int r35 = r17;
        Unsafe r28 = r10;
        int r210 = r19;
        r0 = zzs(r29, r30, r23, r32, r24, r17, r20, r19, r22, r110, r25, r34);
        if (r0 == r23) goto L111;
    L110:
        r15 = this;
        r14 = r29;
        r12 = r30;
        r1 = r35;
        r32 = r32;
        r11 = r33;
        r9 = r34;
        r5 = r26;
        r3 = r24;
        r2 = r210;
        r6 = r27;
        r10 = r28;
        r8 = -1;
    L111:
        int r36 = r0;
        int r37 = r24;
        r6 = r27;
        int r38 = r33;
    L123:
        if (r37 != r38) goto L126;
        if (r38 == 0) goto L126;
        zzdi<T> r39 = this;
        Object r111 = r29;
        int r40 = r38;
        r0 = r36;
        r3 = r37;
        r5 = r26;
    L141:
        if (r6 == 1048575) goto L143;
        r28.putInt(r111, r6, r5);
    L143:
        int r41 = r39.zzj;
    L145:
        if (r41 >= r39.zzk) goto L155;
        int r42 = r39.zzi[r41];
        int r43 = r39.zzc[r42];
        Object r44 = zzeq.zzf(r111, r39.zzy(r42) & 1048575);
        if (r44 == null) goto L151;
        if (r39.zzA(r42) == null) goto L151;
        zzcz r45 = (zzcz) r44;
        zzcy r46 = (zzcy) r39.zzC(r42);
        throw null;
    L151:
        r41 = r41 + 1;
        goto L145
    L155:
        if (r40 != 0) goto L160;
        if (r0 != r32) goto L159;
    L162:
        return r0;
    L159:
        throw zzci.zze();
    L160:
        if (r0 > r32) goto L164;
        if (r3 == r40) goto L162;
    L164:
        throw zzci.zze();
    L126:
        int r47 = r38;
        if (this.zzh == false) goto L136;
        zzan r112 = r34;
        zzbn r48 = r112.zzd;
        if (r48 == zzbn.zza) goto L137;
        r35 = r35;
        if (r48.zzb(this.zzg, r35) != null) goto L133;
        r0 = zzao.zzi(r37, r30, r36, r32, zzd(r29), r34);
        r29 = r29;
    L138:
        r32 = r32;
        r3 = r37;
        r15 = this;
        r1 = r35;
        r14 = r29;
        r5 = r26;
        r2 = r210;
        r8 = -1;
        r12 = r30;
        r11 = r47;
        r9 = r112;
        r10 = r28;
        goto L4
    L133:
        zzby r49 = (zzby) r29;
        throw null;
    L137:
        r0 = zzao.zzi(r37, r30, r36, r32, zzd(r29), r34);
        goto L138
    L136:
        r112 = r34;
        goto L137
    L112:
        r35 = r17;
        r28 = r10;
        r210 = r19;
        int r113 = r23;
        if (r110 == 50) goto L115;
        r0 = zzr(r29, r30, r113, r32, r24, r35, r20, r22, r110, r25, r210, r34);
        if (r0 == r113) goto L111;
    L115:
        if (r20 != 2) goto L119;
        r0 = zzq(r29, r30, r113, r32, r210, r25, r34);
        if (r0 == r113) goto L111;
    L119:
        r38 = r33;
        r36 = r113;
        r37 = r24;
        r6 = r27;
        goto L123
    L96:
        if (r20 != 2) goto L105;
        zzcf r50 = (zzcf) r10.getObject(r14, r25);
        if (r50.zzc() == true) goto L104;
        int r51 = r50.size();
        if (r51 != 0) goto L102;
        int r52 = 10;
    L103:
        r50 = r50.zzd(r52);
        r10.putObject(r14, r25, r50);
        goto L104
    L102:
        r52 = r51 + r51;
    L104:
        r0 = zzao.zze(r15.zzB(r19), r24, r30, r23, r32, r50, r34);
        r32 = r32;
        r11 = r33;
        r1 = r17;
        r2 = r19;
        r5 = r5;
        r3 = r24;
        r6 = r6;
        r8 = -1;
        r12 = r30;
        goto L4
    L105:
        r26 = r5;
        r27 = r6;
        r35 = r17;
        r28 = r10;
        r210 = r19;
        r113 = r23;
        goto L119
    L18:
        int r53 = r21[r19 + 2];
        int r54 = 1 << (r53 >>> 20);
        int r55 = r53 & 1048575;
        if (r55 == r6) goto L23;
        if (r6 == 1048575) goto L22;
        r10.putInt(r14, r6, r5);
    L22:
        r6 = r55;
        int r56 = r10.getInt(r14, r55);
    L25:
        switch(r110) {
            case 0: goto L85;
            case 1: goto L82;
            case 2: goto L78;
            case 3: goto L78;
            case 4: goto L75;
            case 5: goto L71;
            case 6: goto L68;
            case 7: goto L61;
            case 8: goto L54;
            case 9: goto L50;
            case 10: goto L44;
            case 11: goto L75;
            case 12: goto L36;
            case 13: goto L68;
            case 14: goto L71;
            case 15: goto L32;
            case 16: goto L29;
            default: goto L26;
        };
    L26:
        int r57 = r19;
        int r114 = r17;
        int r115 = r23;
        if (r20 != 3) goto L91;
        Object r58 = r15.zzD(r14, r57);
        r0 = zzao.zzn(r58, r15.zzB(r57), r30, r115, r32, (r114 << 3) | 4, r34);
        r15.zzL(r14, r57, r58);
        r5 = r56 | r54;
        r1 = r114;
        r2 = r57;
        r3 = r24;
        r8 = -1;
        r12 = r30;
    L90:
        r11 = r33;
    L91:
        int r116 = r57;
    L92:
        r38 = r33;
        r26 = r56;
        r28 = r10;
        r35 = r114;
        r210 = r116;
        r36 = r115;
        r37 = r24;
        r6 = r6;
        goto L123
    L29:
        if (r20 != 0) goto L31;
        int r59 = zzao.zzm(r12, r23, r9);
        r10.putLong(r29, r25, zzbe.zzc(r9.zzb));
        r5 = r56 | r54;
        r2 = r19;
        r1 = r17;
        r3 = r24;
        r0 = r59;
    L81:
        r8 = -1;
        goto L90
    L31:
        r114 = r17;
        r116 = r19;
        r115 = r23;
        goto L92
    L32:
        int r60 = r19;
        r114 = r17;
        int r117 = r24;
        int r61 = r23;
        if (r20 != 0) goto L49;
        r0 = zzao.zzj(r12, r61, r9);
        int r62 = zzbe.zzb(r9.zza);
    L35:
        r10.putInt(r14, r25, r62);
    L47:
        r5 = r56 | r54;
        r2 = r60;
    L48:
        r1 = r114;
        r3 = r117;
    L49:
        r116 = r60;
        r24 = r117;
        r115 = r61;
        goto L92
    L36:
        r60 = r19;
        r114 = r17;
        r117 = r24;
        r61 = r23;
        if (r20 != 0) goto L49;
        r0 = zzao.zzj(r12, r61, r9);
        r62 = r9.zza;
        zzce r63 = r15.zzA(r60);
        if (r63 == null) goto L35;
        if (r63.zza(r62) == true) goto L35;
        zzd(r29).zzj(r117, Long.valueOf(r62));
        r2 = r60;
        r5 = r56;
        goto L48
    L44:
        r60 = r19;
        r114 = r17;
        r117 = r24;
        r61 = r23;
        if (r20 != 2) goto L49;
        r0 = zzao.zza(r12, r61, r9);
        r10.putObject(r14, r25, r9.zzc);
        goto L47
    L50:
        r57 = r19;
        r114 = r17;
        int r64 = r23;
        if (r20 != 2) goto L53;
        Object r65 = r15.zzD(r14, r57);
        r24 = r24;
        r0 = zzao.zzo(r65, r15.zzB(r57), r30, r64, r32, r34);
        r15.zzL(r14, r57, r65);
    L89:
        r5 = r56 | r54;
        r2 = r57;
        r1 = r114;
        r3 = r24;
        r8 = -1;
        goto L90
    L53:
        r24 = r24;
    L74:
        r115 = r64;
        goto L91
    L54:
        r57 = r19;
        r114 = r17;
        r64 = r23;
        if (r20 != 2) goto L74;
        if ((r22 & 536870912) != 0) goto L59;
        r0 = zzao.zzg(r12, r64, r9);
    L60:
        r10.putObject(r14, r25, r9.zzc);
        goto L89
    L59:
        r0 = zzao.zzh(r12, r64, r9);
        goto L60
    L61:
        r57 = r19;
        r114 = r17;
        r64 = r23;
        if (r20 != 0) goto L74;
        r0 = zzao.zzm(r12, r64, r9);
        if (r9.zzb == 0) goto L66;
        boolean r118 = true;
    L67:
        zzeq.zzm(r14, r25, r118);
        goto L89
    L66:
        r118 = false;
        goto L67
    L68:
        r57 = r19;
        r114 = r17;
        r64 = r23;
        if (r20 != 5) goto L74;
        r10.putInt(r14, r25, zzao.zzb(r12, r64));
        r0 = r64 + 4;
        goto L89
    L71:
        r57 = r19;
        r114 = r17;
        r64 = r23;
        if (r20 != 1) goto L74;
        r115 = r64;
        r10.putLong(r29, r25, zzao.zzp(r12, r64));
    L88:
        r0 = r115 + 8;
        goto L89
    L75:
        r57 = r19;
        r114 = r17;
        r115 = r23;
        if (r20 != 0) goto L91;
        r0 = zzao.zzj(r12, r115, r9);
        r10.putInt(r14, r25, r9.zza);
        goto L89
    L78:
        r57 = r19;
        r114 = r17;
        r115 = r23;
        if (r20 != 0) goto L91;
        int r119 = zzao.zzm(r12, r115, r9);
        r10.putLong(r29, r25, r9.zzb);
        r5 = r56 | r54;
        r2 = r57;
        r1 = r114;
        r0 = r119;
        r3 = r24;
        goto L81
    L82:
        r57 = r19;
        r114 = r17;
        r115 = r23;
        if (r20 != 5) goto L91;
        zzeq.zzp(r14, r25, Float.intBitsToFloat(zzao.zzb(r12, r115)));
        r0 = r115 + 4;
        goto L89
    L85:
        r57 = r19;
        r114 = r17;
        r115 = r23;
        if (r20 != 1) goto L91;
        zzeq.zzo(r14, r25, Double.longBitsToDouble(zzao.zzp(r12, r115)));
        goto L88
    L23:
        r56 = r5;
        r6 = r6;
        goto L25
    L15:
        r35 = r17;
        r36 = r4;
        r37 = r16;
        r26 = r5;
        r28 = r10;
        r38 = r11;
        r210 = 0;
        goto L123
    L12:
        r18 = r15.zzt(r17);
        goto L13
    L8:
        r16 = r7;
        goto L9
    L139:
        r28 = r10;
        r40 = r11;
        r111 = r14;
        r39 = r15;
        goto L141
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final Object zze() {
        return ((zzcb) this.zzg).zzi();
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzf(Object r8) {
        if (zzS(r8) == true) goto L5;
        return;
    L5:
        int r1 = 0;
        if ((r8 instanceof zzcb) == false) goto L8;
        zzcb r0 = (zzcb) r8;
        r0.zzq(Integer.MAX_VALUE);
        r0.zza = 0;
        r0.zzo();
    L8:
        int r2 = this.zzc.length;
    L9:
        if (r1 >= r2) goto L29;
        int r3 = zzy(r1);
        int r4 = 1048575 & r3;
        int r5 = zzx(r3);
        long r6 = r4;
        if (r5 == 9) goto L26;
        if (r5 == 60) goto L23;
        if (r5 == 68) goto L23;
        switch(r5) {
            case 17: goto L26;
            case 18: goto L21;
            case 19: goto L21;
            case 20: goto L21;
            case 21: goto L21;
            case 22: goto L21;
            case 23: goto L21;
            case 24: goto L21;
            case 25: goto L21;
            case 26: goto L21;
            case 27: goto L21;
            case 28: goto L21;
            case 29: goto L21;
            case 30: goto L21;
            case 31: goto L21;
            case 32: goto L21;
            case 33: goto L21;
            case 34: goto L21;
            case 35: goto L21;
            case 36: goto L21;
            case 37: goto L21;
            case 38: goto L21;
            case 39: goto L21;
            case 40: goto L21;
            case 41: goto L21;
            case 42: goto L21;
            case 43: goto L21;
            case 44: goto L21;
            case 45: goto L21;
            case 46: goto L21;
            case 47: goto L21;
            case 48: goto L21;
            case 49: goto L21;
            case 50: goto L18;
            default: goto L28;
        };
    L18:
        Unsafe r7 = zzb;
        Object r9 = r7.getObject(r8, r6);
        if (r9 == null) goto L28;
        ((zzcz) r9).zzc();
        r7.putObject(r8, r6, r9);
        goto L28
    L21:
        this.zzl.zza(r8, r6);
    L28:
        r1 = r1 + 3;
    L23:
        if (zzT(r8, this.zzc[r1], r1) == false) goto L28;
    L27:
        zzB(r1).zzf(zzb.getObject(r8, r6));
    L26:
        if (zzP(r8, r1) == false) goto L28;
    L29:
        this.zzm.zzg(r8);
        if (this.zzh == false) goto L41;
        this.zzn.zzb(r8);
        return;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzg(Object r7, Object r8) {
        zzG(r7);
        r8.getClass();
        int r0 = 0;
    L4:
        if (r0 >= this.zzc.length) goto L68;
        int r1 = zzy(r0);
        int r3 = this.zzc[r0];
        long r4 = 1048575 & r1;
        switch(zzx(r1)) {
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
        int r2 = zzdr.zza;
        zzeq.zzs(r7, r4, zzda.zzb(zzeq.zzf(r7, r4), zzeq.zzf(r8, r4)));
        goto L67
    L16:
        this.zzl.zzb(r7, r8, r4);
        goto L67
    L38:
        zzH(r7, r8, r0);
        goto L67
    L9:
        if (zzT(r8, r3, r0) == false) goto L67;
    L14:
        zzeq.zzs(r7, r4, zzeq.zzf(r8, r4));
        zzK(r7, r3, r0);
        goto L67
    L13:
        if (zzT(r8, r3, r0) == false) goto L67;
    L18:
        if (zzP(r8, r0) == false) goto L67;
    L59:
        zzeq.zzr(r7, r4, zzeq.zzd(r8, r4));
    L66:
        zzJ(r7, r0);
        goto L67
    L21:
        if (zzP(r8, r0) == false) goto L67;
    L53:
        zzeq.zzq(r7, r4, zzeq.zzc(r8, r4));
        goto L66
    L24:
        if (zzP(r8, r0) == false) goto L67;
    L27:
        if (zzP(r8, r0) == false) goto L67;
    L30:
        if (zzP(r8, r0) == false) goto L67;
    L33:
        if (zzP(r8, r0) == false) goto L67;
    L36:
        if (zzP(r8, r0) == false) goto L67;
    L41:
        zzeq.zzs(r7, r4, zzeq.zzf(r8, r4));
        goto L66
    L40:
        if (zzP(r8, r0) == false) goto L67;
    L43:
        if (zzP(r8, r0) == false) goto L67;
        zzeq.zzm(r7, r4, zzeq.zzw(r8, r4));
        goto L66
    L46:
        if (zzP(r8, r0) == false) goto L67;
    L49:
        if (zzP(r8, r0) == false) goto L67;
    L52:
        if (zzP(r8, r0) == false) goto L67;
    L55:
        if (zzP(r8, r0) == false) goto L67;
    L58:
        if (zzP(r8, r0) == false) goto L67;
    L61:
        if (zzP(r8, r0) == false) goto L67;
        zzeq.zzp(r7, r4, zzeq.zzb(r8, r4));
        goto L66
    L64:
        if (zzP(r8, r0) == false) goto L67;
        zzeq.zzo(r7, r4, zzeq.zza(r8, r4));
    L67:
        r0 = r0 + 3;
        goto L4
    L68:
        zzdr.zzB(this.zzm, r7, r8);
        if (this.zzh == true) goto L71;
        return;
    L71:
        this.zzn.zza(r8);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzh(Object r29, byte[] r30, int r31, int r32, zzan r33) throws IOException {
        zzdi<T> this = this;
        r29 = r29;
        r30 = r30;
        r32 = r32;
        r33 = r33;
        zzew r0 = zzew.zza;
        int r9 = -1;
        if ((this.zzo - 1) == 0) goto L124;
        zzG(r29);
        Unsafe r10 = zzb;
        int r8 = 1048575;
        int r1 = r31;
        int r2 = -1;
        int r3 = 0;
        int r6 = 0;
        int r7 = 1048575;
    L5:
        if (r1 >= r32) goto L116;
        int r4 = r1 + 1;
        byte r5 = r30[r1];
        if (r5 >= 0) goto L9;
        int r11 = zzao.zzk(r5, r30, r4, r33);
        int r17 = r33.zza;
    L10:
        int r12 = r17 >>> 3;
        if (r12 <= r2) goto L13;
        int r13 = this.zzu(r12, r3 / 3);
    L14:
        int r14 = r13;
        if (r14 == r9) goto L16;
        int r15 = r17 & 7;
        int[] r16 = this.zzc;
        int r18 = r16[r14 + 1];
        int r19 = zzx(r18);
        long r20 = r18 & r8;
        if (r19 > 17) goto L82;
        int r21 = r16[r14 + 2];
        int r22 = 1 << (r21 >>> 20);
        int r23 = r21 & 1048575;
        if (r23 == r7) goto L27;
        if (r7 == 1048575) goto L23;
        r10.putInt(r29, r7, r6);
    L23:
        if (r23 == 1048575) goto L25;
        r6 = r10.getInt(r29, r23);
    L25:
        r7 = r23;
    L27:
        switch(r19) {
            case 0: goto L76;
            case 1: goto L73;
            case 2: goto L70;
            case 3: goto L70;
            case 4: goto L65;
            case 5: goto L61;
            case 6: goto L58;
            case 7: goto L51;
            case 8: goto L45;
            case 9: goto L42;
            case 10: goto L38;
            case 11: goto L65;
            case 12: goto L35;
            case 13: goto L58;
            case 14: goto L61;
            case 15: goto L32;
            case 16: goto L29;
            default: goto L28;
        };
    L29:
        if (r15 != 0) goto L31;
        int r110 = zzao.zzm(r30, r11, r33);
        int r111 = r12;
        r10.putLong(r29, r20, zzbe.zzc(r33.zzb));
        r6 = r6 | r22;
        r3 = r14;
        r1 = r110;
    L80:
        r2 = r111;
        r8 = 1048575;
        r9 = -1;
        r32 = r32;
        goto L5
    L31:
        r111 = r12;
        int r24 = r11;
        int r112 = r14;
    L81:
        int r25 = r24;
        Unsafe r27 = r10;
        int r26 = r112;
    L113:
        r1 = zzao.zzi(r17, r30, r25, r32, zzd(r29), r33);
        r2 = r111;
        r3 = r26;
    L114:
        r10 = r27;
    L115:
        r8 = 1048575;
        r9 = -1;
        goto L5
    L32:
        r112 = r14;
        r111 = r12;
        if (r15 != 0) goto L64;
        r1 = zzao.zzj(r30, r11, r33);
        int r28 = zzbe.zzb(r33.zza);
    L69:
        r10.putInt(r29, r20, r28);
    L79:
        r6 = r6 | r22;
        r3 = r112;
    L64:
        r24 = r11;
        goto L81
    L35:
        r112 = r14;
        r111 = r12;
        if (r15 != 0) goto L64;
        r1 = zzao.zzj(r30, r11, r33);
    L68:
        r28 = r33.zza;
        goto L69
    L38:
        r112 = r14;
        r111 = r12;
        if (r15 != 2) goto L64;
        r1 = zzao.zza(r30, r11, r33);
    L41:
        r10.putObject(r29, r20, r33.zzc);
        goto L79
    L42:
        r112 = r14;
        r111 = r12;
        if (r15 != 2) goto L64;
        Object r34 = this.zzD(r29, r112);
        r1 = zzao.zzo(r34, this.zzB(r112), r30, r11, r32, r33);
        this.zzL(r29, r112, r34);
        goto L79
    L45:
        r112 = r14;
        r111 = r12;
        if (r15 != 2) goto L64;
        if ((r18 & 536870912) != 0) goto L50;
        r1 = zzao.zzg(r30, r11, r33);
        goto L41
    L50:
        r1 = zzao.zzh(r30, r11, r33);
        goto L41
    L51:
        r112 = r14;
        r111 = r12;
        if (r15 != 0) goto L64;
        r1 = zzao.zzm(r30, r11, r33);
        if (r33.zzb == 0) goto L56;
        boolean r35 = true;
    L57:
        zzeq.zzm(r29, r20, r35);
        goto L79
    L56:
        r35 = false;
        goto L57
    L58:
        r112 = r14;
        r111 = r12;
        if (r15 != 5) goto L64;
        r10.putInt(r29, r20, zzao.zzb(r30, r11));
        r1 = r11 + 4;
        goto L79
    L61:
        r112 = r14;
        r111 = r12;
        if (r15 != 1) goto L64;
        r10.putLong(r29, r20, zzao.zzp(r30, r11));
        r1 = r11 + 8;
        goto L79
    L65:
        r24 = r11;
        r112 = r14;
        r111 = r12;
        if (r15 != 0) goto L81;
        r1 = zzao.zzj(r30, r24, r33);
        goto L68
    L70:
        r24 = r11;
        r112 = r14;
        r111 = r12;
        if (r15 != 0) goto L81;
        int r113 = zzao.zzm(r30, r24, r33);
        r10.putLong(r29, r20, r33.zzb);
        r6 = r6 | r22;
        r3 = r112;
        r1 = r113;
        goto L80
    L73:
        r24 = r11;
        r112 = r14;
        r111 = r12;
        if (r15 != 5) goto L81;
        zzeq.zzp(r29, r20, Float.intBitsToFloat(zzao.zzb(r30, r24)));
        r1 = r24 + 4;
        goto L79
    L76:
        r24 = r11;
        r112 = r14;
        r111 = r12;
        if (r15 != 1) goto L81;
        zzeq.zzo(r29, r20, Double.longBitsToDouble(zzao.zzp(r30, r24)));
        r1 = r24 + 8;
        goto L79
    L28:
        r24 = r11;
        r112 = r14;
        r111 = r12;
        goto L81
    L82:
        r111 = r12;
        int r36 = r11;
        if (r19 == 27) goto L85;
        r26 = r14;
        if (r19 > 49) goto L101;
        int r210 = r6;
        int r211 = r7;
        r27 = r10;
        r1 = zzs(r29, r30, r36, r32, r17, r111, r15, r26, r18, r19, r20, r33);
        if (r1 == r36) goto L100;
    L99:
        r2 = r111;
        r3 = r26;
        r6 = r210;
        r7 = r211;
    L100:
        r25 = r1;
    L109:
        r6 = r210;
        r7 = r211;
        goto L113
    L101:
        int r114 = r36;
        r210 = r6;
        r211 = r7;
        r27 = r10;
        if (r19 == 50) goto L104;
        r1 = zzr(r29, r30, r114, r32, r17, r111, r15, r18, r19, r20, r26, r33);
        if (r1 == r114) goto L100;
    L104:
        if (r15 != 2) goto L108;
        r1 = zzq(r29, r30, r114, r32, r26, r20, r33);
        if (r1 == r114) goto L100;
    L108:
        r25 = r114;
        goto L109
    L85:
        if (r15 != 2) goto L94;
        zzcf r37 = (zzcf) r10.getObject(r29, r20);
        if (r37.zzc() == true) goto L93;
        int r38 = r37.size();
        if (r38 != 0) goto L91;
        int r39 = 10;
    L92:
        r37 = r37.zzd(r39);
        r10.putObject(r29, r20, r37);
        goto L93
    L91:
        r39 = r38 + r38;
    L93:
        r1 = zzao.zze(this.zzB(r14), r17, r30, r36, r32, r37, r33);
        r32 = r32;
        r6 = r6;
        r2 = r111;
        r3 = r14;
        goto L115
    L94:
        r26 = r14;
        r114 = r36;
        r210 = r6;
        r211 = r7;
        r27 = r10;
        goto L108
    L16:
        r25 = r11;
        r111 = r12;
        r27 = r10;
        r26 = 0;
        goto L113
    L13:
        r13 = this.zzt(r12);
        goto L14
    L9:
        r17 = r5;
        r11 = r4;
        goto L10
    L116:
        int r212 = r6;
        Unsafe r213 = r10;
        if (r7 == 1048575) goto L120;
        r213.putInt(r29, r7, r212);
    L120:
        if (r1 != r32) goto L123;
        return;
    L123:
        throw zzci.zze();
    L124:
        zzc(r29, r30, r31, r32, 0, r33);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final void zzi(Object r17, zzey r18) throws IOException {
        zzew r3 = zzew.zza;
        int r7 = 1048575;
        if ((this.zzo - 1) == 0) goto L172;
        if (this.zzh == true) goto L169;
        int r4 = this.zzc.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L167;
        int r8 = zzy(r5);
        int r9 = this.zzc[r5];
        switch(zzx(r8)) {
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
        zzN(r18, r9, zzeq.zzf(r17, r8 & 1048575), r5);
        goto L166
    L66:
        zzdr.zzK(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, zzB(r5));
        goto L166
    L67:
        zzdr.zzR(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L68:
        zzdr.zzQ(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L69:
        zzdr.zzP(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L70:
        zzdr.zzO(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L71:
        zzdr.zzG(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L72:
        zzdr.zzT(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L73:
        zzdr.zzD(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L74:
        zzdr.zzH(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L75:
        zzdr.zzI(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L76:
        zzdr.zzL(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L77:
        zzdr.zzU(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L78:
        zzdr.zzM(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L79:
        zzdr.zzJ(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L80:
        zzdr.zzF(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L81:
        zzdr.zzR(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L82:
        zzdr.zzQ(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L83:
        zzdr.zzP(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L84:
        zzdr.zzO(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L85:
        zzdr.zzG(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L86:
        zzdr.zzT(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L87:
        zzdr.zzE(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18);
        goto L166
    L88:
        zzdr.zzN(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, zzB(r5));
        goto L166
    L89:
        zzdr.zzS(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18);
        goto L166
    L90:
        zzdr.zzD(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L91:
        zzdr.zzH(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L92:
        zzdr.zzI(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L93:
        zzdr.zzL(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L94:
        zzdr.zzU(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L95:
        zzdr.zzM(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L96:
        zzdr.zzJ(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L97:
        zzdr.zzF(r9, (List) zzeq.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L12:
        if (zzT(r17, r9, r5) == false) goto L166;
    L100:
        r18.zzq(r9, zzeq.zzf(r17, r8 & 1048575), zzB(r5));
        goto L166
    L15:
        if (zzT(r17, r9, r5) == false) goto L166;
        long r10 = zzz(r17, r8 & 1048575);
    L104:
        r18.zzC(r9, r10);
        goto L166
    L18:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r11 = zzp(r17, r8 & 1048575);
    L108:
        r18.zzA(r9, r11);
        goto L166
    L21:
        if (zzT(r17, r9, r5) == false) goto L166;
        long r12 = zzz(r17, r8 & 1048575);
    L112:
        r18.zzy(r9, r12);
        goto L166
    L24:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r13 = zzp(r17, r8 & 1048575);
    L116:
        r18.zzw(r9, r13);
        goto L166
    L27:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r14 = zzp(r17, r8 & 1048575);
    L120:
        r18.zzi(r9, r14);
        goto L166
    L30:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r15 = zzp(r17, r8 & 1048575);
    L124:
        r18.zzH(r9, r15);
        goto L166
    L33:
        if (zzT(r17, r9, r5) == false) goto L166;
    L127:
        r18.zzd(r9, (zzba) zzeq.zzf(r17, r8 & 1048575));
        goto L166
    L36:
        if (zzT(r17, r9, r5) == false) goto L166;
    L130:
        r18.zzv(r9, zzeq.zzf(r17, r8 & 1048575), zzB(r5));
        goto L166
    L39:
        if (zzT(r17, r9, r5) == false) goto L166;
    L133:
        zzV(r9, zzeq.zzf(r17, r8 & 1048575), r18);
        goto L166
    L42:
        if (zzT(r17, r9, r5) == false) goto L166;
        boolean r16 = zzU(r17, r8 & 1048575);
    L137:
        r18.zzb(r9, r16);
        goto L166
    L45:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r19 = zzp(r17, r8 & 1048575);
    L141:
        r18.zzk(r9, r19);
        goto L166
    L48:
        if (zzT(r17, r9, r5) == false) goto L166;
        long r110 = zzz(r17, r8 & 1048575);
    L145:
        r18.zzm(r9, r110);
        goto L166
    L51:
        if (zzT(r17, r9, r5) == false) goto L166;
        int r20 = zzp(r17, r8 & 1048575);
    L149:
        r18.zzr(r9, r20);
        goto L166
    L54:
        if (zzT(r17, r9, r5) == false) goto L166;
        long r111 = zzz(r17, r8 & 1048575);
    L153:
        r18.zzJ(r9, r111);
        goto L166
    L57:
        if (zzT(r17, r9, r5) == false) goto L166;
        long r112 = zzz(r17, r8 & 1048575);
    L157:
        r18.zzt(r9, r112);
        goto L166
    L60:
        if (zzT(r17, r9, r5) == false) goto L166;
        float r21 = zzn(r17, r8 & 1048575);
    L161:
        r18.zzo(r9, r21);
        goto L166
    L63:
        if (zzT(r17, r9, r5) == false) goto L166;
        double r113 = zzm(r17, r8 & 1048575);
    L165:
        r18.zzf(r9, r113);
        goto L166
    L99:
        if (zzP(r17, r5) == false) goto L166;
    L102:
        if (zzP(r17, r5) == false) goto L166;
        r10 = zzeq.zzd(r17, r8 & 1048575);
        goto L104
    L106:
        if (zzP(r17, r5) == false) goto L166;
        r11 = zzeq.zzc(r17, r8 & 1048575);
        goto L108
    L110:
        if (zzP(r17, r5) == false) goto L166;
        r12 = zzeq.zzd(r17, r8 & 1048575);
        goto L112
    L114:
        if (zzP(r17, r5) == false) goto L166;
        r13 = zzeq.zzc(r17, r8 & 1048575);
        goto L116
    L118:
        if (zzP(r17, r5) == false) goto L166;
        r14 = zzeq.zzc(r17, r8 & 1048575);
        goto L120
    L122:
        if (zzP(r17, r5) == false) goto L166;
        r15 = zzeq.zzc(r17, r8 & 1048575);
        goto L124
    L126:
        if (zzP(r17, r5) == false) goto L166;
    L129:
        if (zzP(r17, r5) == false) goto L166;
    L132:
        if (zzP(r17, r5) == false) goto L166;
    L135:
        if (zzP(r17, r5) == false) goto L166;
        r16 = zzeq.zzw(r17, r8 & 1048575);
        goto L137
    L139:
        if (zzP(r17, r5) == false) goto L166;
        r19 = zzeq.zzc(r17, r8 & 1048575);
        goto L141
    L143:
        if (zzP(r17, r5) == false) goto L166;
        r110 = zzeq.zzd(r17, r8 & 1048575);
        goto L145
    L147:
        if (zzP(r17, r5) == false) goto L166;
        r20 = zzeq.zzc(r17, r8 & 1048575);
        goto L149
    L151:
        if (zzP(r17, r5) == false) goto L166;
        r111 = zzeq.zzd(r17, r8 & 1048575);
        goto L153
    L155:
        if (zzP(r17, r5) == false) goto L166;
        r112 = zzeq.zzd(r17, r8 & 1048575);
        goto L157
    L159:
        if (zzP(r17, r5) == false) goto L166;
        r21 = zzeq.zzb(r17, r8 & 1048575);
        goto L161
    L163:
        if (zzP(r17, r5) == false) goto L166;
        r113 = zzeq.zza(r17, r8 & 1048575);
    L166:
        r5 = r5 + 3;
    L167:
        zzeg r6 = this.zzm;
        r6.zzi(r6.zzd(r17), r18);
        return;
    L169:
        this.zzn.zza(r17);
        throw null;
    L172:
        if (this.zzh == true) goto L327;
        int r22 = this.zzc.length;
        Unsafe r23 = zzb;
        int r24 = 0;
        int r25 = 1048575;
        int r114 = 0;
    L174:
        if (r24 >= r22) goto L167;
        int r115 = zzy(r24);
        int[] r116 = this.zzc;
        int r117 = r116[r24];
        int r118 = zzx(r115);
        if (r118 > 17) goto L181;
        int r119 = r116[r24 + 2];
        int r120 = r119 & r7;
        if (r120 == r25) goto L180;
        r114 = r23.getInt(r17, r120);
        r25 = r120;
    L180:
        int r121 = 1 << (r119 >>> 20);
    L182:
        long r26 = r115 & r7;
        switch(r118) {
            case 0: goto L324;
            case 1: goto L321;
            case 2: goto L318;
            case 3: goto L315;
            case 4: goto L312;
            case 5: goto L309;
            case 6: goto L306;
            case 7: goto L303;
            case 8: goto L300;
            case 9: goto L297;
            case 10: goto L294;
            case 11: goto L291;
            case 12: goto L288;
            case 13: goto L285;
            case 14: goto L282;
            case 15: goto L279;
            case 16: goto L276;
            case 17: goto L273;
            case 18: goto L271;
            case 19: goto L270;
            case 20: goto L269;
            case 21: goto L268;
            case 22: goto L267;
            case 23: goto L266;
            case 24: goto L265;
            case 25: goto L264;
            case 26: goto L263;
            case 27: goto L262;
            case 28: goto L261;
            case 29: goto L260;
            case 30: goto L259;
            case 31: goto L258;
            case 32: goto L257;
            case 33: goto L256;
            case 34: goto L255;
            case 35: goto L254;
            case 36: goto L253;
            case 37: goto L252;
            case 38: goto L251;
            case 39: goto L250;
            case 40: goto L249;
            case 41: goto L248;
            case 42: goto L247;
            case 43: goto L246;
            case 44: goto L245;
            case 45: goto L244;
            case 46: goto L243;
            case 47: goto L242;
            case 48: goto L241;
            case 49: goto L240;
            case 50: goto L239;
            case 51: goto L237;
            case 52: goto L234;
            case 53: goto L231;
            case 54: goto L228;
            case 55: goto L225;
            case 56: goto L222;
            case 57: goto L219;
            case 58: goto L216;
            case 59: goto L213;
            case 60: goto L210;
            case 61: goto L207;
            case 62: goto L204;
            case 63: goto L201;
            case 64: goto L198;
            case 65: goto L195;
            case 66: goto L192;
            case 67: goto L189;
            case 68: goto L186;
            default: goto L326;
        };
    L239:
        zzN(r18, r117, r23.getObject(r17, r26), r24);
        goto L326
    L240:
        zzdr.zzK(this.zzc[r24], (List) r23.getObject(r17, r26), r18, zzB(r24));
        goto L326
    L241:
        zzdr.zzR(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L242:
        zzdr.zzQ(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L243:
        zzdr.zzP(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L244:
        zzdr.zzO(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L245:
        zzdr.zzG(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L246:
        zzdr.zzT(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L247:
        zzdr.zzD(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L248:
        zzdr.zzH(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L249:
        zzdr.zzI(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L250:
        zzdr.zzL(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L251:
        zzdr.zzU(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L252:
        zzdr.zzM(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L253:
        zzdr.zzJ(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L254:
        zzdr.zzF(this.zzc[r24], (List) r23.getObject(r17, r26), r18, true);
        goto L326
    L255:
        zzdr.zzR(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L256:
        zzdr.zzQ(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L257:
        zzdr.zzP(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L258:
        zzdr.zzO(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L259:
        zzdr.zzG(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L260:
        zzdr.zzT(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L261:
        zzdr.zzE(this.zzc[r24], (List) r23.getObject(r17, r26), r18);
        goto L326
    L262:
        zzdr.zzN(this.zzc[r24], (List) r23.getObject(r17, r26), r18, zzB(r24));
        goto L326
    L263:
        zzdr.zzS(this.zzc[r24], (List) r23.getObject(r17, r26), r18);
        goto L326
    L264:
        zzdr.zzD(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L265:
        zzdr.zzH(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L266:
        zzdr.zzI(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L267:
        zzdr.zzL(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L268:
        zzdr.zzU(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L269:
        zzdr.zzM(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L270:
        zzdr.zzJ(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
        goto L326
    L271:
        zzdr.zzF(this.zzc[r24], (List) r23.getObject(r17, r26), r18, false);
    L326:
        r24 = r24 + 3;
        r7 = 1048575;
        goto L174
    L186:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzq(r117, r23.getObject(r17, r26), zzB(r24));
        goto L326
    L189:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzC(r117, zzz(r17, r26));
        goto L326
    L192:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzA(r117, zzp(r17, r26));
        goto L326
    L195:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzy(r117, zzz(r17, r26));
        goto L326
    L198:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzw(r117, zzp(r17, r26));
        goto L326
    L201:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzi(r117, zzp(r17, r26));
        goto L326
    L204:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzH(r117, zzp(r17, r26));
        goto L326
    L207:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzd(r117, (zzba) r23.getObject(r17, r26));
        goto L326
    L210:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzv(r117, r23.getObject(r17, r26), zzB(r24));
        goto L326
    L213:
        if (zzT(r17, r117, r24) == false) goto L326;
        zzV(r117, r23.getObject(r17, r26), r18);
        goto L326
    L216:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzb(r117, zzU(r17, r26));
        goto L326
    L219:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzk(r117, zzp(r17, r26));
        goto L326
    L222:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzm(r117, zzz(r17, r26));
        goto L326
    L225:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzr(r117, zzp(r17, r26));
        goto L326
    L228:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzJ(r117, zzz(r17, r26));
        goto L326
    L231:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzt(r117, zzz(r17, r26));
        goto L326
    L234:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzo(r117, zzn(r17, r26));
        goto L326
    L237:
        if (zzT(r17, r117, r24) == false) goto L326;
        r18.zzf(r117, zzm(r17, r26));
        goto L326
    L273:
        if ((r114 & r121) == 0) goto L326;
        r18.zzq(r117, r23.getObject(r17, r26), zzB(r24));
        goto L326
    L276:
        if ((r114 & r121) == 0) goto L326;
        r18.zzC(r117, r23.getLong(r17, r26));
        goto L326
    L279:
        if ((r114 & r121) == 0) goto L326;
        r18.zzA(r117, r23.getInt(r17, r26));
        goto L326
    L282:
        if ((r114 & r121) == 0) goto L326;
        r18.zzy(r117, r23.getLong(r17, r26));
        goto L326
    L285:
        if ((r114 & r121) == 0) goto L326;
        r18.zzw(r117, r23.getInt(r17, r26));
        goto L326
    L288:
        if ((r114 & r121) == 0) goto L326;
        r18.zzi(r117, r23.getInt(r17, r26));
        goto L326
    L291:
        if ((r114 & r121) == 0) goto L326;
        r18.zzH(r117, r23.getInt(r17, r26));
        goto L326
    L294:
        if ((r114 & r121) == 0) goto L326;
        r18.zzd(r117, (zzba) r23.getObject(r17, r26));
        goto L326
    L297:
        if ((r114 & r121) == 0) goto L326;
        r18.zzv(r117, r23.getObject(r17, r26), zzB(r24));
        goto L326
    L300:
        if ((r114 & r121) == 0) goto L326;
        zzV(r117, r23.getObject(r17, r26), r18);
        goto L326
    L303:
        if ((r114 & r121) == 0) goto L326;
        r18.zzb(r117, zzeq.zzw(r17, r26));
        goto L326
    L306:
        if ((r114 & r121) == 0) goto L326;
        r18.zzk(r117, r23.getInt(r17, r26));
        goto L326
    L309:
        if ((r114 & r121) == 0) goto L326;
        r18.zzm(r117, r23.getLong(r17, r26));
        goto L326
    L312:
        if ((r114 & r121) == 0) goto L326;
        r18.zzr(r117, r23.getInt(r17, r26));
        goto L326
    L315:
        if ((r114 & r121) == 0) goto L326;
        r18.zzJ(r117, r23.getLong(r17, r26));
        goto L326
    L318:
        if ((r114 & r121) == 0) goto L326;
        r18.zzt(r117, r23.getLong(r17, r26));
        goto L326
    L321:
        if ((r114 & r121) == 0) goto L326;
        r18.zzo(r117, zzeq.zzb(r17, r26));
        goto L326
    L324:
        if ((r114 & r121) == 0) goto L326;
        r18.zzf(r117, zzeq.zza(r17, r26));
        goto L326
    L181:
        r121 = 0;
        goto L182
    L327:
        this.zzn.zza(r17);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final boolean zzj(Object r9, Object r10) {
        int r0 = this.zzc.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L108;
        int r3 = zzy(r2);
        long r5 = r3 & 1048575;
        switch(zzx(r3)) {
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
        long r4 = zzv(r2) & 1048575;
        if (zzeq.zzc(r9, r4) != zzeq.zzc(r10, r4)) goto L105;
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == true) goto L106;
    L105:
        return false;
    L13:
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == true) goto L106;
    L16:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == false) goto L105;
    L21:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzd(r9, r5) != zzeq.zzd(r10, r5)) goto L105;
    L26:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L31:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzd(r9, r5) != zzeq.zzd(r10, r5)) goto L105;
    L36:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L41:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L46:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L51:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == false) goto L105;
    L56:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == false) goto L105;
    L61:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzdr.zzV(zzeq.zzf(r9, r5), zzeq.zzf(r10, r5)) == false) goto L105;
    L66:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzw(r9, r5) != zzeq.zzw(r10, r5)) goto L105;
    L71:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L76:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzd(r9, r5) != zzeq.zzd(r10, r5)) goto L105;
    L81:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzc(r9, r5) != zzeq.zzc(r10, r5)) goto L105;
    L86:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzd(r9, r5) != zzeq.zzd(r10, r5)) goto L105;
    L91:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (zzeq.zzd(r9, r5) != zzeq.zzd(r10, r5)) goto L105;
    L96:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (Float.floatToIntBits(zzeq.zzb(r9, r5)) != Float.floatToIntBits(zzeq.zzb(r10, r5))) goto L105;
    L101:
        if (zzO(r9, r10, r2) == false) goto L105;
        if (Double.doubleToLongBits(zzeq.zza(r9, r5)) != Double.doubleToLongBits(zzeq.zza(r10, r5))) goto L105;
    L106:
        r2 = r2 + 3;
        goto L3
    L108:
        if (this.zzm.zzd(r9).equals(this.zzm.zzd(r10)) == true) goto L111;
        return false;
    L111:
        if (this.zzh == true) goto L114;
        return true;
    L114:
        this.zzn.zza(r9);
        this.zzn.zza(r10);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdp
    public final boolean zzk(Object r19) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzj) goto L58;
        int r12 = this.zzi[r10];
        int r13 = this.zzc[r12];
        int r14 = zzy(r12);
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
        int r3 = zzx(r14);
        if (r3 == 9) goto L52;
        if (r3 == 17) goto L52;
        if (r3 != 27) goto L24;
    L42:
        List r5 = (List) zzeq.zzf(r19, r14 & 1048575);
        if (r5.isEmpty() == true) goto L56;
        zzdp r6 = zzB(r12);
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
        if (((zzcz) zzeq.zzf(r19, r14 & 1048575)).isEmpty() == true) goto L56;
        zzcy r8 = (zzcy) zzC(r12);
        throw null;
    L38:
        if (zzT(r19, r13, r12) == false) goto L56;
        if (zzR(r19, r14, zzB(r12)) == true) goto L56;
        return false;
    L52:
        if (zzQ(r19, r12, r16, r17, r15) == false) goto L56;
        if (zzR(r19, r14, zzB(r12)) == true) goto L56;
        return false;
    L14:
        if (zzQ(r19, r12, r16, r17, r15) == true) goto L17;
        return false;
    L10:
        r16 = r0;
        r17 = r1;
        goto L12
    L58:
        if (this.zzh == true) goto L60;
        return true;
    L60:
        this.zzn.zza(r19);
        throw null;
    }
}
