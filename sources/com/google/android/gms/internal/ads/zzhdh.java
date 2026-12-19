package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdh<T> implements zzhdz<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhde zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzhcs zzm;
    private final zzheq zzn;
    private final zzhaz zzo;
    private final zzhdk zzp;
    private final zzhcz zzq;

    static {
        zza = new int[0];
        zzb = zzhfa.zzi();
    }

    private zzhdh(int[] r1, Object[] r2, int r3, int r4, zzhde r5, int r6, boolean r7, int[] r8, int r9, int r10, zzhdk r11, zzhcs r12, zzheq r13, zzhaz r14, zzhcz r15) {
        this.zzc = r1;
        this.zzd = r2;
        this.zze = r3;
        this.zzf = r4;
        this.zzi = r5 instanceof zzhbo;
        boolean r16 = false;
        if (r14 != null) goto L5;
    L7:
        this.zzh = r16;
        this.zzj = r8;
        this.zzk = r9;
        this.zzl = r10;
        this.zzp = r11;
        this.zzm = r12;
        this.zzn = r13;
        this.zzo = r14;
        this.zzg = r5;
        this.zzq = r15;
        return;
    L5:
        if (r14.zzj(r5) == false) goto L7;
        r16 = true;
        goto L7
    }

    private final Object zzA(Object r4, int r5) {
        zzhdz r0 = zzx(r5);
        int r1 = zzu(r5) & 1048575;
        if (zzN(r4, r5) == false) goto L5;
        Object r6 = zzb.getObject(r4, r1);
        if (zzQ(r6) == false) goto L9;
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

    private final Object zzB(Object r4, int r5, int r6) {
        zzhdz r0 = zzx(r6);
        if (zzR(r4, r5, r6) == false) goto L5;
        Object r7 = zzb.getObject(r4, zzu(r6) & 1048575);
        if (zzQ(r7) == false) goto L9;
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

    private static Field zzC(Class r5, String r6) {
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

    private static void zzD(Object r2) {
        if (zzQ(r2) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r2)));
    }

    private final void zzE(Object r6, Object r7, int r8) {
        if (zzN(r7, r8) == true) goto L5;
        return;
    L5:
        int r0 = zzu(r8) & 1048575;
        Unsafe r1 = zzb;
        long r2 = r0;
        Object r3 = r1.getObject(r7, r2);
        if (r3 == null) goto L21;
        zzhdz r9 = zzx(r8);
        if (zzN(r6, r8) == false) goto L10;
        Object r10 = r1.getObject(r6, r2);
        if (zzQ(r10) == true) goto L18;
        Object r4 = r9.zze();
        r9.zzg(r4, r10);
        r1.putObject(r6, r2, r4);
        r10 = r4;
    L18:
        r9.zzg(r10, r3);
        return;
    L10:
        if (zzQ(r3) == true) goto L12;
        r1.putObject(r6, r2, r3);
    L13:
        zzH(r6, r8);
        return;
    L12:
        Object r5 = r9.zze();
        r9.zzg(r5, r3);
        r1.putObject(r6, r2, r5);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r8] + " is present but null: " + r7.toString());
    }

    private final void zzF(Object r7, Object r8, int r9) {
        int r0 = this.zzc[r9];
        if (zzR(r8, r0, r9) == true) goto L5;
        return;
    L5:
        int r1 = zzu(r9) & 1048575;
        Unsafe r2 = zzb;
        long r3 = r1;
        Object r4 = r2.getObject(r8, r3);
        if (r4 == null) goto L21;
        zzhdz r10 = zzx(r9);
        if (zzR(r7, r0, r9) == false) goto L10;
        Object r11 = r2.getObject(r7, r3);
        if (zzQ(r11) == true) goto L18;
        Object r5 = r10.zze();
        r10.zzg(r5, r11);
        r2.putObject(r7, r3, r5);
        r11 = r5;
    L18:
        r10.zzg(r11, r4);
        return;
    L10:
        if (zzQ(r4) == true) goto L12;
        r2.putObject(r7, r3, r4);
    L13:
        zzI(r7, r0, r9);
        return;
    L12:
        Object r6 = r10.zze();
        r10.zzg(r6, r4);
        r2.putObject(r7, r3, r6);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r9] + " is present but null: " + r8.toString());
    }

    private final void zzG(Object r4, int r5, zzhdr r6) throws IOException {
        long r1 = r5 & 1048575;
        if (zzM(r5) == false) goto L8;
        Object r7 = r6.zzu();
    L5:
        zzhfa.zzv(r4, r1, r7);
        return;
    L8:
        if (this.zzi == false) goto L10;
        r7 = r6.zzt();
        goto L5
    L10:
        r7 = r6.zzp();
        goto L5
    }

    private final void zzH(Object r6, int r7) {
        int r8 = zzr(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        zzhfa.zzt(r6, r0, (1 << (r8 >>> 20)) | zzhfa.zzd(r6, r0));
    }

    private final void zzI(Object r3, int r4, int r5) {
        zzhfa.zzt(r3, zzr(r5) & 1048575, r4);
    }

    private final void zzJ(Object r4, int r5, Object r6) {
        zzb.putObject(r4, zzu(r5) & 1048575, r6);
        zzH(r4, r5);
    }

    private final void zzK(Object r4, int r5, int r6, Object r7) {
        zzb.putObject(r4, zzu(r6) & 1048575, r7);
        zzI(r4, r5, r6);
    }

    private final boolean zzL(Object r1, Object r2, int r3) {
        if (zzN(r1, r3) != zzN(r2, r3)) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzM(int r1) {
        if ((r1 & 536870912) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzN(Object r10, int r11) {
        int r0 = zzr(r11);
        long r2 = r0 & 1048575;
        if (r2 != 1048575) goto L89;
        int r12 = zzu(r11);
        long r1 = r12 & 1048575;
        switch(zzt(r12)) {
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
        Object r13 = zzhfa.zzh(r10, r1);
        if ((r13 instanceof String) == false) goto L51;
        if (((String) r13).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r13 instanceof zzhac) == false) goto L57;
        if (zzhac.zzb.equals(r13) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzhfa.zzh(r10, r1) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzhfa.zzf(r10, r1) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzhfa.zzd(r10, r1) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzhfa.zzf(r10, r1) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzhfa.zzd(r10, r1) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzhfa.zzd(r10, r1) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzhfa.zzd(r10, r1) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzhac.zzb.equals(zzhfa.zzh(r10, r1)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzhfa.zzh(r10, r1) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzhfa.zzz(r10, r1);
    L61:
        if (zzhfa.zzd(r10, r1) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzhfa.zzf(r10, r1) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzhfa.zzd(r10, r1) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzhfa.zzf(r10, r1) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzhfa.zzf(r10, r1) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzhfa.zzc(r10, r1)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzhfa.zzb(r10, r1)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzhfa.zzd(r10, r2) & (1 << (r0 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzO(Object r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return zzN(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzP(Object r2, int r3, zzhdz r4) {
        return r4.zzl(zzhfa.zzh(r2, r3 & 1048575));
    }

    private static boolean zzQ(Object r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if ((r1 instanceof zzhbo) == true) goto L8;
        return true;
    L8:
        return ((zzhbo) r1).zzce();
    }

    private final boolean zzR(Object r3, int r4, int r5) {
        if (zzhfa.zzd(r3, zzr(r5) & 1048575) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzS(Object r0, long r1) {
        return ((Boolean) zzhfa.zzh(r0, r1)).booleanValue();
    }

    private static final void zzT(int r1, Object r2, zzhfi r3) throws IOException {
        if ((r2 instanceof String) == false) goto L6;
        r3.zzG(r1, (String) r2);
        return;
    L6:
        r3.zzd(r1, (zzhac) r2);
    }

    static zzher zzd(Object r2) {
        zzhbo r3 = (zzhbo) r2;
        zzher r0 = r3.zzt;
        if (r0 != zzher.zzc()) goto L6;
        zzher r1 = zzher.zzf();
        r3.zzt = r1;
        return r1;
    L6:
        return r0;
    }

    static zzhdh zzm(Class r33, zzhdb r34, zzhdk r35, zzhcs r36, zzheq r37, zzhaz r38, zzhcz r39) {
        if ((r34 instanceof zzhdq) == false) goto L204;
        zzhdq r0 = (zzhdq) r34;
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
        if (r6 >= r2) goto L202;
        int r25 = r6 + 1;
        int r26 = r1.charAt(r6);
        if (r26 < r5) goto L86;
        int r27 = r26 & 8191;
        int r3 = r25;
        int r28 = 13;
    L82:
        int r29 = r3 + 1;
        char r30 = r1.charAt(r3);
        if (r30 < r5) goto L85;
        r27 = r27 | ((r30 & 8191) << r28);
        r28 = r28 + 13;
        r3 = r29;
        goto L82
    L85:
        r26 = r27 | (r30 << r28);
        int r31 = r29;
    L87:
        int r210 = r31 + 1;
        int r32 = r1.charAt(r31);
        if (r32 < r5) goto L94;
        int r40 = r32 & 8191;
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
        r32 = r40 | (r42 << r211);
        int r43 = r212;
    L96:
        if ((r32 & Segment.SHARE_MINIMUM) == 0) goto L98;
        r17[r21] = r24;
        r21 = r21 + 1;
    L98:
        int r44 = r32 & 255;
        int r45 = r32 & 2048;
        int r213 = r2;
        if (r44 < 51) goto L132;
        int r46 = r43 + 1;
        int r47 = r1.charAt(r43);
        char r48 = 55296;
        if (r47 < 55296) goto L107;
        int r310 = 13;
        int r214 = r47 & 8191;
        int r49 = r46;
    L103:
        int r311 = r49 + 1;
        char r50 = r1.charAt(r49);
        if (r50 < r48) goto L106;
        r214 = r214 | ((r50 & 8191) << r310);
        r310 = r310 + 13;
        r49 = r311;
        r48 = 55296;
        goto L103
    L106:
        r47 = r214 | (r50 << r310);
        int r51 = r311;
    L108:
        int r215 = r51;
        int r52 = r44 - 51;
        if (r52 != 9) goto L111;
    L121:
        int r53 = r19 + 1;
        int r216 = r24 / 3;
        r116[(r216 + r216) + 1] = r111[r19];
    L122:
        r19 = r53;
    L123:
        int r54 = r47 + r47;
        Object r55 = r111[r54];
        if ((r55 instanceof Field) == false) goto L126;
        Field r56 = (Field) r55;
    L127:
        int r57 = (int) r20.objectFieldOffset(r56);
        int r58 = r54 + 1;
        Object r117 = r111[r58];
        if ((r117 instanceof Field) == false) goto L130;
        Field r118 = (Field) r117;
    L131:
        r1 = r1;
        int r217 = (int) r20.objectFieldOffset(r118);
        int r218 = r215;
        int r59 = 0;
        r0 = r0;
    L190:
        int r60 = r24 + 1;
        r115[r24] = r26;
        int r61 = r60 + 1;
        if ((r32 & 512) == 0) goto L193;
        int r62 = 536870912;
    L195:
        if ((r32 & 256) == 0) goto L197;
        int r63 = 268435456;
    L198:
        if (r45 == 0) goto L200;
        int r64 = Integer.MIN_VALUE;
    L201:
        r115[r60] = r57 | (((r63 | r62) | r64) | (r44 << 20));
        r24 = r61 + 1;
        r115[r61] = (r59 << 20) | r217;
        r6 = r218;
        r2 = r213;
        r0 = r0;
        r1 = r1;
        r18 = r18;
        r16 = r16;
        r5 = 55296;
        goto L78
    L200:
        r64 = 0;
        goto L201
    L197:
        r63 = 0;
        goto L198
    L193:
        r62 = 0;
        goto L195
    L130:
        r118 = zzC(r112, (String) r117);
        r111[r58] = r118;
        goto L131
    L126:
        r56 = zzC(r112, (String) r55);
        r111[r54] = r56;
        goto L127
    L111:
        if (r52 == 17) goto L121;
        if (r52 != 12) goto L123;
        if (r0.zzc() == 1) goto L120;
        if (r45 != 0) goto L120;
        r45 = 0;
    L120:
        r53 = r19 + 1;
        int r219 = r24 / 3;
        r116[(r219 + r219) + 1] = r111[r19];
        goto L122
    L107:
        r51 = r46;
        goto L108
    L132:
        int r65 = r19 + 1;
        Field r119 = zzC(r112, (String) r111[r19]);
        if (r44 != 9) goto L135;
    L165:
        r0 = r0;
        int r120 = r24 / 3;
        r116[(r120 + r120) + 1] = r119.getType();
    L166:
        int r121 = (int) r20.objectFieldOffset(r119);
        r217 = 1048575;
        if ((r32 & 4096) != 0) goto L169;
    L183:
        r218 = r43;
        r59 = 0;
    L185:
        if (r44 >= 18) goto L187;
    L189:
        r19 = r65;
        r57 = r121;
        goto L190
    L187:
        if (r44 > 49) goto L189;
        r17[r23] = r121;
        r23 = r23 + 1;
        goto L189
    L169:
        if (r44 > 17) goto L183;
        int r122 = r43 + 1;
        int r66 = r1.charAt(r43);
        if (r66 < 55296) goto L177;
        int r67 = r66 & 8191;
        int r220 = 13;
    L173:
        r218 = r122 + 1;
        char r123 = r1.charAt(r122);
        if (r123 < 55296) goto L176;
        r67 = r67 | ((r123 & 8191) << r220);
        r220 = r220 + 13;
        r122 = r218;
        goto L173
    L176:
        r66 = r67 | (r123 << r220);
    L178:
        int r124 = (r13 + r13) + (r66 / 32);
        Object r68 = r111[r124];
        if ((r68 instanceof Field) == false) goto L181;
        Field r69 = (Field) r68;
    L182:
        r59 = r66 % 32;
        r217 = (int) r20.objectFieldOffset(r69);
        goto L185
    L181:
        r69 = zzC(r112, (String) r68);
        r111[r124] = r69;
        goto L182
    L177:
        r218 = r122;
        goto L178
    L135:
        if (r44 == 17) goto L165;
        if (r44 != 27) goto L140;
        int r125 = r65 + 1;
    L163:
        int r221 = r24 / 3;
        r116[(r221 + r221) + 1] = r111[r65];
    L164:
        r65 = r125;
        goto L166
    L140:
        if (r44 != 49) goto L143;
        r125 = r65 + 1;
        goto L163
    L143:
        if (r44 != 12) goto L145;
    L156:
        r0 = r0;
        if (r0.zzc() == 1) goto L161;
        if (r45 != 0) goto L161;
        r45 = 0;
    L161:
        r125 = r65 + 1;
        int r222 = r24 / 3;
        r116[(r222 + r222) + 1] = r111[r65];
        goto L164
    L145:
        if (r44 == 30) goto L156;
        if (r44 == 44) goto L156;
        if (r44 != 50) goto L155;
        int r126 = r65 + 1;
        int r223 = r22 + 1;
        r17[r22] = r24;
        int r224 = r24 / 3;
        int r225 = r224 + r224;
        r116[r225] = r111[r65];
        if (r45 == 0) goto L154;
        r65 = r126 + 1;
        r116[r225 + 1] = r111[r126];
        r22 = r223;
        goto L155
    L154:
        r65 = r126;
        r22 = r223;
        r45 = 0;
    L155:
        r0 = r0;
        goto L166
    L94:
        r43 = r210;
        goto L96
    L86:
        r31 = r25;
        goto L87
    L202:
        zzhdq r226 = r0;
        return new zzhdh(r115, r116, r16, r18, r226.zza(), r226.zzc(), false, r17, r110, r113, r35, r36, r37, r38, r39);
    L20:
        int r70 = r6 + 1;
        int r71 = r1.charAt(r6);
        if (r71 < 55296) goto L27;
        int r72 = r71 & 8191;
        int r73 = 13;
    L23:
        int r127 = r70 + 1;
        char r74 = r1.charAt(r70);
        if (r74 < 55296) goto L26;
        r72 = r72 | ((r74 & 8191) << r73);
        r73 = r73 + 13;
        r70 = r127;
        goto L23
    L26:
        r71 = r72 | (r74 << r73);
        r70 = r127;
    L27:
        int r75 = r70 + 1;
        int r76 = r1.charAt(r70);
        if (r76 < 55296) goto L34;
        int r77 = r76 & 8191;
        int r128 = 13;
    L30:
        int r129 = r75 + 1;
        char r78 = r1.charAt(r75);
        if (r78 < 55296) goto L33;
        r77 = r77 | ((r78 & 8191) << r128);
        r128 = r128 + 13;
        r75 = r129;
        goto L30
    L33:
        r76 = r77 | (r78 << r128);
        r75 = r129;
    L34:
        int r130 = r75 + 1;
        int r79 = r1.charAt(r75);
        if (r79 < 55296) goto L41;
        int r80 = r79 & 8191;
        int r131 = 13;
    L37:
        int r132 = r130 + 1;
        char r133 = r1.charAt(r130);
        if (r133 < 55296) goto L40;
        r80 = r80 | ((r133 & 8191) << r131);
        r131 = r131 + 13;
        r130 = r132;
        goto L37
    L40:
        r79 = r80 | (r133 << r131);
        r130 = r132;
    L41:
        int r134 = r130 + 1;
        int r135 = r1.charAt(r130);
        if (r135 < 55296) goto L48;
        int r136 = r135 & 8191;
        int r137 = 13;
    L44:
        int r138 = r134 + 1;
        char r139 = r1.charAt(r134);
        if (r139 < 55296) goto L47;
        r136 = r136 | ((r139 & 8191) << r137);
        r137 = r137 + 13;
        r134 = r138;
        goto L44
    L47:
        r135 = r136 | (r139 << r137);
        r134 = r138;
    L48:
        int r140 = r134 + 1;
        r14 = r1.charAt(r134);
        if (r14 < 55296) goto L55;
        int r141 = r14 & 8191;
        int r142 = 13;
    L51:
        int r143 = r140 + 1;
        char r144 = r1.charAt(r140);
        if (r144 < 55296) goto L54;
        r141 = r141 | ((r144 & 8191) << r142);
        r142 = r142 + 13;
        r140 = r143;
        goto L51
    L54:
        r14 = r141 | (r144 << r142);
        r140 = r143;
    L55:
        int r145 = r140 + 1;
        r15 = r1.charAt(r140);
        if (r15 < 55296) goto L62;
        int r146 = r15 & 8191;
        int r147 = 13;
    L58:
        int r148 = r145 + 1;
        char r149 = r1.charAt(r145);
        if (r149 < 55296) goto L61;
        r146 = r146 | ((r149 & 8191) << r147);
        r147 = r147 + 13;
        r145 = r148;
        goto L58
    L61:
        r15 = r146 | (r149 << r147);
        r145 = r148;
    L62:
        int r150 = r145 + 1;
        int r151 = r1.charAt(r145);
        if (r151 < 55296) goto L69;
        int r152 = r151 & 8191;
        int r153 = 13;
    L65:
        int r154 = r150 + 1;
        char r155 = r1.charAt(r150);
        if (r155 < 55296) goto L68;
        r152 = r152 | ((r155 & 8191) << r153);
        r153 = r153 + 13;
        r150 = r154;
        goto L65
    L68:
        r151 = r152 | (r155 << r153);
        r150 = r154;
    L69:
        int r156 = r150 + 1;
        int r157 = r1.charAt(r150);
        if (r157 < 55296) goto L76;
        int r158 = r157 & 8191;
        int r159 = 13;
    L72:
        int r160 = r156 + 1;
        char r161 = r1.charAt(r156);
        if (r161 < 55296) goto L75;
        r158 = r158 | ((r161 & 8191) << r159);
        r159 = r159 + 13;
        r156 = r160;
        goto L72
    L75:
        r157 = r158 | (r161 << r159);
        r156 = r160;
    L76:
        r19 = (r71 + r71) + r76;
        r17 = new int[(r157 + r15) + r151];
        r16 = r79;
        r110 = r157;
        r13 = r71;
        r18 = r135;
        r6 = r156;
        goto L77
    L10:
        r7 = 1;
        goto L11
    L204:
        zzhen r81 = (zzhen) r34;
        throw null;
    }

    private static double zzn(Object r0, long r1) {
        return ((Double) zzhfa.zzh(r0, r1)).doubleValue();
    }

    private static float zzo(Object r0, long r1) {
        return ((Float) zzhfa.zzh(r0, r1)).floatValue();
    }

    private static int zzp(Object r0, long r1) {
        return ((Integer) zzhfa.zzh(r0, r1)).intValue();
    }

    private final int zzq(int r2) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzs(r2, 0);
    }

    private final int zzr(int r2) {
        return this.zzc[r2 + 2];
    }

    private final int zzs(int r6, int r7) {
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

    private static int zzt(int r0) {
        return (r0 >>> 20) & 255;
    }

    private final int zzu(int r2) {
        return this.zzc[r2 + 1];
    }

    private static long zzv(Object r0, long r1) {
        return ((Long) zzhfa.zzh(r0, r1)).longValue();
    }

    private final zzhbu zzw(int r2) {
        int r3 = r2 / 3;
        return (zzhbu) this.zzd[(r3 + r3) + 1];
    }

    private final zzhdz zzx(int r4) {
        Object[] r0 = this.zzd;
        int r5 = r4 / 3;
        int r6 = r5 + r5;
        zzhdz r1 = (zzhdz) r0[r6];
        if (r1 == null) goto L5;
        return r1;
    L5:
        zzhdz r2 = zzhdo.zza().zzb((Class) r0[r6 + 1]);
        this.zzd[r6] = r2;
        return r2;
    }

    private final Object zzy(Object r1, int r2, Object r3, zzheq r4, Object r5) {
        int r6 = this.zzc[r2];
        Object r7 = zzhfa.zzh(r1, zzu(r2) & 1048575);
        if (r7 != null) goto L6;
    L7:
        return r3;
    L6:
        if (zzw(r2) == null) goto L7;
        zzhcy r8 = (zzhcy) r7;
        zzhcx r9 = (zzhcx) zzz(r2);
        throw null;
    }

    private final Object zzz(int r2) {
        int r3 = r2 / 3;
        return this.zzd[r3 + r3];
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zza(Object r20) {
        Unsafe r8 = zzb;
        int r9 = 1048575;
        boolean r10 = false;
        int r0 = 1048575;
        int r1 = 0;
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r11 >= this.zzc.length) goto L276;
        int r2 = zzu(r11);
        int r3 = zzt(r2);
        int[] r4 = this.zzc;
        int r13 = r4[r11];
        int r5 = r4[r11 + 2];
        int r6 = r5 & r9;
        if (r3 > 17) goto L13;
        if (r6 == r0) goto L12;
        if (r6 != r9) goto L10;
        int r7 = 0;
    L11:
        r1 = r7;
        r0 = r6;
        goto L12
    L10:
        r7 = r8.getInt(r20, r6);
    L12:
        int r14 = r0;
        int r16 = r1;
        int r15 = 1 << (r5 >>> 20);
    L14:
        int r17 = r2 & r9;
        if (r3 < zzhbe.zzJ.zza()) goto L17;
        zzhbe.zzW.zza();
    L17:
        long r18 = r17;
        switch(r3) {
            case 0: goto L273;
            case 1: goto L270;
            case 2: goto L264;
            case 3: goto L261;
            case 4: goto L257;
            case 5: goto L254;
            case 6: goto L251;
            case 7: goto L248;
            case 8: goto L242;
            case 9: goto L238;
            case 10: goto L234;
            case 11: goto L229;
            case 12: goto L226;
            case 13: goto L223;
            case 14: goto L220;
            case 15: goto L216;
            case 16: goto L212;
            case 17: goto L208;
            case 18: goto L205;
            case 19: goto L204;
            case 20: goto L199;
            case 21: goto L195;
            case 22: goto L191;
            case 23: goto L205;
            case 24: goto L204;
            case 25: goto L187;
            case 26: goto L168;
            case 27: goto L157;
            case 28: goto L150;
            case 29: goto L146;
            case 30: goto L142;
            case 31: goto L204;
            case 32: goto L205;
            case 33: goto L138;
            case 34: goto L133;
            case 35: goto L129;
            case 36: goto L126;
            case 37: goto L123;
            case 38: goto L120;
            case 39: goto L117;
            case 40: goto L114;
            case 41: goto L111;
            case 42: goto L108;
            case 43: goto L105;
            case 44: goto L102;
            case 45: goto L99;
            case 46: goto L96;
            case 47: goto L93;
            case 48: goto L90;
            case 49: goto L83;
            case 50: goto L76;
            case 51: goto L74;
            case 52: goto L71;
            case 53: goto L68;
            case 54: goto L65;
            case 55: goto L62;
            case 56: goto L59;
            case 57: goto L56;
            case 58: goto L53;
            case 59: goto L48;
            case 60: goto L45;
            case 61: goto L42;
            case 62: goto L39;
            case 63: goto L36;
            case 64: goto L33;
            case 65: goto L30;
            case 66: goto L27;
            case 67: goto L24;
            case 68: goto L21;
            default: goto L275;
        };
    L76:
        zzhcy r19 = (zzhcy) r8.getObject(r20, r18);
        zzhcx r21 = (zzhcx) zzz(r11);
        if (r19.isEmpty() == true) goto L275;
        Iterator r22 = r19.entrySet().iterator();
        if (r22.hasNext() == false) goto L275;
        Map.Entry r23 = (Map.Entry) r22.next();
        r23.getKey();
        r23.getValue();
        throw null;
    L83:
        List r24 = (List) r8.getObject(r20, r18);
        zzhdz r25 = zzx(r11);
        int r26 = zzheb.zza;
        int r27 = r24.size();
        if (r27 != 0) goto L86;
        int r28 = 0;
    L89:
        r12 = r12 + r28;
        goto L275
    L86:
        int r29 = 0;
        r28 = 0;
    L87:
        if (r29 >= r27) goto L89;
        r28 = r28 + zzhat.zzy(r13, (zzhde) r24.get(r29), r25);
        r29 = r29 + 1;
        goto L87
    L90:
        int r30 = zzheb.zzj((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L131:
        int r31 = (zzhat.zzD(r13 << 3) + zzhat.zzD(r30)) + r30;
    L132:
        r12 = r12 + r31;
        goto L275
    L93:
        r30 = zzheb.zzi((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L96:
        r30 = zzheb.zze((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L99:
        r30 = zzheb.zzc((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L102:
        r30 = zzheb.zza((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L105:
        r30 = zzheb.zzk((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L108:
        List r32 = (List) r8.getObject(r20, r18);
        int r33 = zzheb.zza;
        r30 = r32.size();
        if (r30 <= 0) goto L275;
    L111:
        r30 = zzheb.zzc((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L114:
        r30 = zzheb.zze((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L117:
        r30 = zzheb.zzf((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L120:
        r30 = zzheb.zzl((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L123:
        r30 = zzheb.zzg((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L126:
        r30 = zzheb.zzc((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L129:
        r30 = zzheb.zze((List) r8.getObject(r20, r18));
        if (r30 <= 0) goto L275;
    L133:
        List r34 = (List) r8.getObject(r20, r18);
        int r35 = zzheb.zza;
        int r36 = r34.size();
        if (r36 != 0) goto L136;
    L135:
        int r37 = 0;
    L206:
        r12 = r12 + r37;
        goto L275
    L136:
        int r38 = r13 << 3;
        int r39 = zzheb.zzj(r34);
    L137:
        int r40 = r36 * zzhat.zzD(r38);
    L268:
        r37 = r39 + r40;
        goto L206
    L138:
        List r41 = (List) r8.getObject(r20, r18);
        int r42 = zzheb.zza;
        r36 = r41.size();
        if (r36 == 0) goto L135;
        r38 = r13 << 3;
        r39 = zzheb.zzi(r41);
        goto L137
    L142:
        List r43 = (List) r8.getObject(r20, r18);
        int r44 = zzheb.zza;
        r36 = r43.size();
        if (r36 == 0) goto L135;
        r38 = r13 << 3;
        r39 = zzheb.zza(r43);
        goto L137
    L146:
        List r45 = (List) r8.getObject(r20, r18);
        int r46 = zzheb.zza;
        r36 = r45.size();
        if (r36 == 0) goto L135;
        r38 = r13 << 3;
        r39 = zzheb.zzk(r45);
        goto L137
    L150:
        List r47 = (List) r8.getObject(r20, r18);
        int r48 = zzheb.zza;
        int r49 = r47.size();
        if (r49 != 0) goto L153;
        r31 = 0;
        goto L132
    L153:
        r31 = r49 * zzhat.zzD(r13 << 3);
        int r50 = 0;
    L155:
        if (r50 >= r47.size()) goto L132;
        int r51 = ((zzhac) r47.get(r50)).zzd();
        r31 = r31 + (zzhat.zzD(r51) + r51);
        r50 = r50 + 1;
        goto L155
    L157:
        List r52 = (List) r8.getObject(r20, r18);
        zzhdz r53 = zzx(r11);
        int r54 = zzheb.zza;
        int r55 = r52.size();
        if (r55 != 0) goto L160;
        int r56 = 0;
    L167:
        r12 = r12 + r56;
        goto L275
    L160:
        r56 = zzhat.zzD(r13 << 3) * r55;
        int r57 = 0;
    L161:
        if (r57 >= r55) goto L167;
        Object r58 = r52.get(r57);
        if ((r58 instanceof zzhck) == false) goto L165;
        int r59 = ((zzhck) r58).zza();
        r56 = r56 + (zzhat.zzD(r59) + r59);
    L166:
        r57 = r57 + 1;
        goto L161
    L165:
        r56 = r56 + zzhat.zzA((zzhde) r58, r53);
        goto L166
    L168:
        List r60 = (List) r8.getObject(r20, r18);
        int r61 = zzheb.zza;
        int r62 = r60.size();
        if (r62 == 0) goto L201;
        int r63 = zzhat.zzD(r13 << 3) * r62;
        if ((r60 instanceof zzhcm) == false) goto L180;
        zzhcm r64 = (zzhcm) r60;
        int r65 = 0;
    L174:
        if (r65 >= r62) goto L203;
        Object r66 = r64.zze(r65);
        if ((r66 instanceof zzhac) == false) goto L178;
        int r67 = ((zzhac) r66).zzd();
        r63 = r63 + (zzhat.zzD(r67) + r67);
    L179:
        r65 = r65 + 1;
        goto L174
    L178:
        r63 = r63 + zzhat.zzC((String) r66);
    L203:
        r12 = r12 + r63;
        goto L275
    L180:
        int r68 = 0;
    L181:
        if (r68 >= r62) goto L203;
        Object r69 = r60.get(r68);
        if ((r69 instanceof zzhac) == false) goto L185;
        int r70 = ((zzhac) r69).zzd();
        r63 = r63 + (zzhat.zzD(r70) + r70);
    L186:
        r68 = r68 + 1;
        goto L181
    L185:
        r63 = r63 + zzhat.zzC((String) r69);
    L201:
        r63 = 0;
        goto L203
    L187:
        List r71 = (List) r8.getObject(r20, r18);
        int r72 = zzheb.zza;
        int r73 = r71.size();
        if (r73 == 0) goto L135;
        r37 = r73 * (zzhat.zzD(r13 << 3) + 1);
        goto L206
    L191:
        List r74 = (List) r8.getObject(r20, r18);
        int r75 = zzheb.zza;
        r36 = r74.size();
        if (r36 == 0) goto L135;
        r38 = r13 << 3;
        r39 = zzheb.zzf(r74);
        goto L137
    L195:
        List r76 = (List) r8.getObject(r20, r18);
        int r77 = zzheb.zza;
        r36 = r76.size();
        if (r36 == 0) goto L135;
        r38 = r13 << 3;
        r39 = zzheb.zzl(r76);
        goto L137
    L199:
        List r78 = (List) r8.getObject(r20, r18);
        int r79 = zzheb.zza;
        if (r78.size() == 0) goto L201;
        r63 = zzheb.zzg(r78) + (r78.size() * zzhat.zzD(r13 << 3));
        goto L203
    L204:
        r37 = zzheb.zzb(r13, (List) r8.getObject(r20, r18), r10);
        goto L206
    L205:
        r37 = zzheb.zzd(r13, (List) r8.getObject(r20, r18), r10);
        goto L206
    L21:
        if (zzR(r20, r13, r11) == false) goto L275;
        Object r80 = r8.getObject(r20, r18);
    L210:
        r37 = zzhat.zzy(r13, (zzhde) r80, zzx(r11));
        goto L206
    L24:
        if (zzR(r20, r13, r11) == false) goto L275;
        int r81 = r13 << 3;
        long r82 = zzv(r20, r18);
    L214:
        r39 = zzhat.zzD(r81);
        long r83 = (r82 >> 63) ^ (r82 + r82);
    L267:
        r40 = zzhat.zzE(r83);
        goto L268
    L27:
        if (zzR(r20, r13, r11) == false) goto L275;
        int r84 = r13 << 3;
        int r85 = zzp(r20, r18);
    L218:
        r39 = zzhat.zzD(r84);
        int r86 = (r85 >> 31) ^ (r85 + r85);
    L232:
        r40 = zzhat.zzD(r86);
        goto L268
    L30:
        if (zzR(r20, r13, r11) == false) goto L275;
    L274:
        r37 = zzhat.zzD(r13 << 3) + 8;
        goto L206
    L33:
        if (zzR(r20, r13, r11) == false) goto L275;
    L271:
        r37 = zzhat.zzD(r13 << 3) + 4;
        goto L206
    L36:
        if (zzR(r20, r13, r11) == false) goto L275;
    L63:
        int r87 = r13 << 3;
        int r88 = zzp(r20, r18);
    L259:
        r83 = r88;
    L266:
        r39 = zzhat.zzD(r87);
        goto L267
    L39:
        if (zzR(r20, r13, r11) == false) goto L275;
        int r89 = r13 << 3;
        r86 = zzp(r20, r18);
    L231:
        r39 = zzhat.zzD(r89);
        goto L232
    L42:
        if (zzR(r20, r13, r11) == false) goto L275;
        int r90 = r13 << 3;
        Object r91 = r8.getObject(r20, r18);
    L236:
        int r92 = zzhat.zzD(r90);
        int r93 = ((zzhac) r91).zzd();
        r37 = r92 + (zzhat.zzD(r93) + r93);
        goto L206
    L45:
        if (zzR(r20, r13, r11) == false) goto L275;
        Object r94 = r8.getObject(r20, r18);
    L240:
        r37 = zzheb.zzh(r13, r94, zzx(r11));
        goto L206
    L48:
        if (zzR(r20, r13, r11) == false) goto L275;
        r90 = r13 << 3;
        r91 = r8.getObject(r20, r18);
        if ((r91 instanceof zzhac) == true) goto L236;
    L246:
        r39 = zzhat.zzD(r90);
        r40 = zzhat.zzC((String) r91);
        goto L268
    L53:
        if (zzR(r20, r13, r11) == false) goto L275;
    L249:
        r37 = zzhat.zzD(r13 << 3) + 1;
        goto L206
    L56:
        if (zzR(r20, r13, r11) == false) goto L275;
    L59:
        if (zzR(r20, r13, r11) == false) goto L275;
    L62:
        if (zzR(r20, r13, r11) == false) goto L275;
    L65:
        if (zzR(r20, r13, r11) == false) goto L275;
    L69:
        r87 = r13 << 3;
        r83 = zzv(r20, r18);
        goto L266
    L68:
        if (zzR(r20, r13, r11) == false) goto L275;
    L71:
        if (zzR(r20, r13, r11) == false) goto L275;
    L74:
        if (zzR(r20, r13, r11) == false) goto L275;
    L208:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r80 = r8.getObject(r20, r18);
        goto L210
    L212:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r81 = r13 << 3;
        r82 = r8.getLong(r20, r18);
        goto L214
    L216:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r84 = r13 << 3;
        r85 = r8.getInt(r20, r18);
        goto L218
    L220:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L223:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L226:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L258:
        r87 = r13 << 3;
        r88 = r8.getInt(r20, r18);
        goto L259
    L229:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r89 = r13 << 3;
        r86 = r8.getInt(r20, r18);
        goto L231
    L234:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r90 = r13 << 3;
        r91 = r8.getObject(r20, r18);
        goto L236
    L238:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r94 = r8.getObject(r20, r18);
        goto L240
    L242:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
        r90 = r13 << 3;
        r91 = r8.getObject(r20, r18);
        if ((r91 instanceof zzhac) == false) goto L246;
    L248:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L251:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L254:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L257:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L261:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L265:
        r87 = r13 << 3;
        r83 = r8.getLong(r20, r18);
        goto L266
    L264:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L270:
        if (zzO(r20, r11, r14, r16, r15) == false) goto L275;
    L273:
        if (zzO(r20, r11, r14, r16, r15) == true) goto L274;
    L275:
        r11 = r11 + 3;
        r0 = r14;
        r1 = r16;
        r9 = 1048575;
        r10 = false;
        goto L4
    L13:
        r14 = r0;
        r16 = r1;
        r15 = 0;
        goto L14
    L276:
        zzheq r95 = this.zzn;
        int r110 = r12 + r95.zza(r95.zzd(r20));
        if (this.zzh == false) goto L361;
        zzhbd r96 = this.zzo.zzb(r20);
        int r111 = 0;
        int r112 = 0;
    L280:
        if (r111 >= r96.zza.zzb()) goto L282;
        Map.Entry r97 = r96.zza.zzg(r111);
        r112 = r112 + zzhbd.zzc((zzhbc) r97.getKey(), r97.getValue());
        r111 = r111 + 1;
        goto L280
    L282:
        Iterator<T> r98 = r96.zza.zzc().iterator();
    L284:
        if (r98.hasNext() == false) goto L287;
        Map.Entry r99 = (Map.Entry) r98.next();
        r112 = r112 + zzhbd.zzc((zzhbc) r99.getKey(), r99.getValue());
        goto L284
    L287:
        return r110 + r112;
    L361:
        return r110;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final int zzb(Object r9) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.zzc.length) goto L82;
        int r2 = zzu(r0);
        int[] r3 = this.zzc;
        int r4 = 1048575 & r2;
        int r5 = zzt(r2);
        int r6 = r3[r0];
        long r7 = r4;
        int r8 = 37;
        switch(r5) {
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
            case 10: goto L65;
            case 11: goto L73;
            case 12: goto L73;
            case 13: goto L73;
            case 14: goto L74;
            case 15: goto L73;
            case 16: goto L74;
            case 17: goto L62;
            case 18: goto L65;
            case 19: goto L65;
            case 20: goto L65;
            case 21: goto L65;
            case 22: goto L65;
            case 23: goto L65;
            case 24: goto L65;
            case 25: goto L65;
            case 26: goto L65;
            case 27: goto L65;
            case 28: goto L65;
            case 29: goto L65;
            case 30: goto L65;
            case 31: goto L65;
            case 32: goto L65;
            case 33: goto L65;
            case 34: goto L65;
            case 35: goto L65;
            case 36: goto L65;
            case 37: goto L65;
            case 38: goto L65;
            case 39: goto L65;
            case 40: goto L65;
            case 41: goto L65;
            case 42: goto L65;
            case 43: goto L65;
            case 44: goto L65;
            case 45: goto L65;
            case 46: goto L65;
            case 47: goto L65;
            case 48: goto L65;
            case 49: goto L65;
            case 50: goto L65;
            case 51: goto L60;
            case 52: goto L57;
            case 53: goto L54;
            case 54: goto L51;
            case 55: goto L48;
            case 56: goto L45;
            case 57: goto L42;
            case 58: goto L39;
            case 59: goto L36;
            case 60: goto L33;
            case 61: goto L30;
            case 62: goto L27;
            case 63: goto L24;
            case 64: goto L21;
            case 65: goto L18;
            case 66: goto L15;
            case 67: goto L12;
            case 68: goto L9;
            default: goto L81;
        };
    L62:
        int r10 = r1 * 53;
        Object r11 = zzhfa.zzh(r9, r7);
        if (r11 != null) goto L68;
    L69:
        r1 = r10 + r8;
    L68:
        r8 = r11.hashCode();
    L65:
        int r12 = r1 * 53;
        int r13 = zzhfa.zzh(r9, r7).hashCode();
    L77:
        r1 = r12 + r13;
        goto L81
    L66:
        r10 = r1 * 53;
        r11 = zzhfa.zzh(r9, r7);
        if (r11 == null) goto L69;
    L70:
        r12 = r1 * 53;
        r13 = ((String) zzhfa.zzh(r9, r7)).hashCode();
        goto L77
    L71:
        r12 = r1 * 53;
        boolean r14 = zzhfa.zzz(r9, r7);
    L72:
        r13 = zzhcb.zza(r14);
        goto L77
    L73:
        r12 = r1 * 53;
        r13 = zzhfa.zzd(r9, r7);
        goto L77
    L74:
        int r15 = r1 * 53;
        long r16 = zzhfa.zzf(r9, r7);
    L80:
        byte[] r17 = zzhcb.zzd;
        r1 = r15 + ((int) (r16 ^ (r16 >>> 32)));
        goto L81
    L75:
        r12 = r1 * 53;
        float r18 = zzhfa.zzc(r9, r7);
    L76:
        r13 = Float.floatToIntBits(r18);
        goto L77
    L78:
        r15 = r1 * 53;
        double r19 = zzhfa.zzb(r9, r7);
    L79:
        r16 = Double.doubleToLongBits(r19);
        goto L80
    L9:
        if (zzR(r9, r6, r0) == false) goto L81;
    L12:
        if (zzR(r9, r6, r0) == false) goto L81;
    L55:
        r15 = r1 * 53;
        r16 = zzv(r9, r7);
        goto L80
    L15:
        if (zzR(r9, r6, r0) == false) goto L81;
    L49:
        r12 = r1 * 53;
        r13 = zzp(r9, r7);
        goto L77
    L18:
        if (zzR(r9, r6, r0) == false) goto L81;
    L21:
        if (zzR(r9, r6, r0) == false) goto L81;
    L24:
        if (zzR(r9, r6, r0) == false) goto L81;
    L27:
        if (zzR(r9, r6, r0) == false) goto L81;
    L30:
        if (zzR(r9, r6, r0) == false) goto L81;
    L33:
        if (zzR(r9, r6, r0) == false) goto L81;
    L36:
        if (zzR(r9, r6, r0) == false) goto L81;
    L39:
        if (zzR(r9, r6, r0) == false) goto L81;
        r12 = r1 * 53;
        r14 = zzS(r9, r7);
        goto L72
    L42:
        if (zzR(r9, r6, r0) == false) goto L81;
    L45:
        if (zzR(r9, r6, r0) == false) goto L81;
    L48:
        if (zzR(r9, r6, r0) == false) goto L81;
    L51:
        if (zzR(r9, r6, r0) == false) goto L81;
    L54:
        if (zzR(r9, r6, r0) == false) goto L81;
    L57:
        if (zzR(r9, r6, r0) == false) goto L81;
        r12 = r1 * 53;
        r18 = zzo(r9, r7);
        goto L76
    L60:
        if (zzR(r9, r6, r0) == false) goto L81;
        r15 = r1 * 53;
        r19 = zzn(r9, r7);
    L81:
        r0 = r0 + 3;
        goto L4
    L82:
        int r20 = (r1 * 53) + this.zzn.zzd(r9).hashCode();
        if (this.zzh == true) goto L85;
        return r20;
    L85:
        return (r20 * 53) + this.zzo.zzb(r9).zza.hashCode();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:201:0x04b4 -> B:192:0x0490). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:232:0x0541 -> B:224:0x0520). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:252:0x058b -> B:242:0x0562). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:289:0x060f -> B:282:0x05f7). Please report as a decompilation issue!!! */
    final int zzc(Object r34, byte[] r35, int r36, int r37, int r38, zzgzn r39) throws IOException {
        zzhdh<T> r6 = this;
        Object r7 = r34;
        r37 = r37;
        r38 = r38;
        zzgzn r12 = r39;
        zzD(r34);
        Unsafe r11 = zzb;
        int r10 = -1;
        int r0 = r36;
        int r1 = -1;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
        int r5 = 1048575;
    L3:
        if (r0 >= r37) goto L490;
        int r8 = r0 + 1;
        int r9 = r35[r0];
        if (r9 >= 0) goto L7;
        int r13 = zzgzo.zzi(r9, r35, r8, r12);
        int r14 = r12.zza;
        r8 = r13;
    L8:
        int r15 = r14 >>> 3;
        if (r15 <= r1) goto L16;
        int r16 = r2 / 3;
        if (r15 >= r6.zze) goto L13;
    L15:
        int r17 = -1;
    L17:
        int r18 = r17;
        if (r18 == r10) goto L19;
        int r19 = r14 & 7;
        int[] r110 = r6.zzc;
        int r20 = r110[r18 + 1];
        int r21 = r15;
        int r22 = zzt(r20);
        long r111 = r20 & 1048575;
        int r23 = r14;
        if (r22 <= 17) goto L22;
        int r112 = r4;
        int r24 = r5;
        Unsafe r25 = r11;
        int r26 = r37;
        if (r22 == 27) goto L117;
        Unsafe r27 = r25;
        if (r22 > 49) goto L386;
        long r113 = r20;
        Unsafe r28 = zzb;
        zzhca r29 = (zzhca) r28.getObject(r7, r111);
        if (r29.zzc() == true) goto L136;
        int r210 = r29.size();
        if (r210 != 0) goto L134;
        int r114 = 10;
    L135:
        r29 = r29.zzf(r114);
        r28.putObject(r7, r111, r29);
    L137:
        zzhca r115 = r29;
        switch(r22) {
            case 18: goto L361;
            case 19: goto L345;
            case 20: goto L329;
            case 21: goto L329;
            case 22: goto L323;
            case 23: goto L307;
            case 24: goto L291;
            case 25: goto L266;
            case 26: goto L216;
            case 27: goto L212;
            case 28: goto L185;
            case 29: goto L323;
            case 30: goto L177;
            case 31: goto L291;
            case 32: goto L307;
            case 33: goto L160;
            case 34: goto L144;
            case 35: goto L361;
            case 36: goto L345;
            case 37: goto L329;
            case 38: goto L329;
            case 39: goto L323;
            case 40: goto L307;
            case 41: goto L291;
            case 42: goto L266;
            case 43: goto L323;
            case 44: goto L177;
            case 45: goto L291;
            case 46: goto L307;
            case 47: goto L160;
            case 48: goto L144;
            default: goto L139;
        };
    L139:
        int r30 = r23;
        r8 = r8;
        int r116 = r18;
        Unsafe r117 = r27;
        int r31 = r21;
        int r32 = r26;
        if (r19 != 3) goto L382;
        int r211 = (r30 & (-8)) | 4;
        zzhdz r212 = r6.zzx(r116);
        r0 = zzgzo.zzc(r212, r35, r8, r37, r211, r39);
    L142:
        r115.add(r12.zzc);
        if (r0 >= r32) goto L383;
        int r33 = zzgzo.zzh(r35, r0, r12);
        if (r30 != r12.zza) goto L383;
        r0 = zzgzo.zzc(r212, r35, r33, r37, r211, r39);
    L383:
        if (r0 == r8) goto L385;
        r38 = r38;
        r3 = r30;
        r1 = r31;
        r2 = r116;
        r11 = r117;
        r4 = r112;
        r5 = r24;
        r10 = -1;
        r7 = r34;
        r37 = r32;
        goto L3
    L385:
        int r40 = r0;
        r3 = r30;
        int r118 = r31;
        int r41 = r116;
        zzgzn r42 = r12;
        r27 = r117;
        r7 = r34;
        int r119 = r32;
        int r43 = r38;
    L476:
        if (r3 != r43) goto L480;
        if (r43 == 0) goto L480;
        int r44 = 1048575;
        zzhdh<T> r120 = this;
        int r45 = r40;
        int r46 = r3;
        r4 = r112;
        Unsafe r121 = r27;
        r5 = r24;
    L491:
        if (r5 == r44) goto L493;
        r121.putInt(r7, r5, r4);
    L493:
        int r122 = r120.zzk;
    L495:
        if (r122 >= r120.zzl) goto L497;
        int[] r47 = r120.zzj;
        zzy(r34, r47[r122], null, r120.zzn, r34);
        r122 = r122 + 1;
        goto L495
    L497:
        if (r43 != 0) goto L502;
        if (r45 != r119) goto L501;
    L504:
        return r45;
    L501:
        throw zzhcd.zzg();
    L502:
        if (r45 > r119) goto L506;
        if (r46 == r43) goto L504;
    L506:
        throw zzhcd.zzg();
    L480:
        if (this.zzh == false) goto L488;
        zzhay r48 = r42.zzd;
        if (r48 == zzhay.zza) goto L488;
        if (r48.zzc(this.zzg, r118) != null) goto L486;
        int r123 = r3;
        r0 = zzgzo.zzg(r3, r35, r40, r37, zzd(r34), r39);
    L489:
        r2 = r41;
        r1 = r118;
        r6 = this;
        r3 = r123;
        r11 = r27;
        r4 = r112;
        r5 = r24;
        r12 = r42;
        r38 = r43;
        r37 = r119;
    L111:
        r10 = -1;
        goto L3
    L486:
        zzhbk r49 = (zzhbk) r7;
        throw null;
    L488:
        r123 = r3;
        r0 = zzgzo.zzg(r123, r35, r40, r37, zzd(r34), r39);
    L382:
        r0 = r8;
        goto L383
    L185:
        int r124 = r23;
        r8 = r8;
        r26 = r26;
        r27 = r27;
        if (r19 != 2) goto L215;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r50 = r12.zza;
        if (r50 < 0) goto L211;
        if (r50 > (r35.length - r0)) goto L209;
        if (r50 != 0) goto L193;
    L192:
        r115.add(zzhac.zzb);
    L194:
        if (r0 >= r26) goto L207;
        int r51 = zzgzo.zzh(r35, r0, r12);
        if (r124 != r12.zza) goto L207;
        r0 = zzgzo.zzh(r35, r51, r12);
        int r52 = r12.zza;
        if (r52 < 0) goto L206;
        if (r52 > (r35.length - r0)) goto L204;
        if (r52 == 0) goto L192;
    L193:
        r115.add(zzhac.zzv(r35, r0, r52));
        r0 = r0 + r52;
        goto L194
    L204:
        throw zzhcd.zzj();
    L206:
        throw zzhcd.zzf();
    L207:
        r30 = r124;
    L183:
        r117 = r27;
        r31 = r21;
        int r310 = r26;
        r116 = r18;
        r32 = r310;
        goto L383
    L507:
        r115.add(zzhac.zzv(r35, r0, r50));
        r0 = r0 + r50;
        goto L194
    L209:
        throw zzhcd.zzj();
    L211:
        throw zzhcd.zzf();
    L215:
        r30 = r124;
        r117 = r27;
        r31 = r21;
        int r311 = r26;
        r116 = r18;
        r32 = r311;
        goto L382
    L212:
        r124 = r23;
        r8 = r8;
        r26 = r26;
        r27 = r27;
        if (r19 != 2) goto L215;
        r30 = r124;
        int r53 = zzgzo.zze(r6.zzx(r18), r124, r35, r8, r37, r115, r39);
        r12 = r12;
        r32 = r26;
        r116 = r18;
        r117 = r27;
        r0 = r53;
        r31 = r21;
        goto L383
    L216:
        r30 = r23;
        int r54 = r8;
        int r55 = r26;
        int r56 = r18;
        Unsafe r57 = r27;
        int r58 = r21;
        if (r19 == 2) goto L219;
    L265:
        r8 = r54;
        r31 = r58;
        r32 = r55;
        r116 = r56;
        r117 = r57;
        goto L382
    L219:
        if ((r113 & 536870912) != 0) goto L239;
        int r59 = zzgzo.zzh(r35, r54, r12);
        int r60 = r12.zza;
        if (r60 < 0) goto L238;
        if (r60 != 0) goto L508;
    L224:
        r115.add("");
    L227:
        if (r59 >= r55) goto L326;
        int r61 = zzgzo.zzh(r35, r59, r12);
        if (r30 != r12.zza) goto L326;
        r59 = zzgzo.zzh(r35, r61, r12);
        int r62 = r12.zza;
        if (r62 < 0) goto L236;
        if (r62 == 0) goto L224;
        r115.add(new String(r35, r59, r62, zzhcb.zzb));
        r59 = r59 + r62;
        goto L227
    L236:
        throw zzhcd.zzf();
    L326:
        r8 = r54;
        r0 = r59;
        r31 = r58;
        r32 = r55;
        r116 = r56;
        r117 = r57;
        goto L383
    L508:
        r115.add(new String(r35, r59, r60, zzhcb.zzb));
        r59 = r59 + r60;
        goto L227
    L238:
        throw zzhcd.zzf();
    L239:
        r59 = zzgzo.zzh(r35, r54, r12);
        int r63 = r12.zza;
        if (r63 < 0) goto L264;
        if (r63 != 0) goto L243;
    L242:
        r115.add("");
    L247:
        if (r59 >= r55) goto L326;
        int r64 = zzgzo.zzh(r35, r59, r12);
        if (r30 != r12.zza) goto L326;
        r59 = zzgzo.zzh(r35, r64, r12);
        int r65 = r12.zza;
        if (r65 < 0) goto L260;
        if (r65 == 0) goto L242;
        int r125 = r59 + r65;
        if (zzhff.zzj(r35, r59, r125) == false) goto L258;
        r115.add(new String(r35, r59, r65, zzhcb.zzb));
        r59 = r125;
        goto L247
    L258:
        throw zzhcd.zzd();
    L260:
        throw zzhcd.zzf();
    L243:
        int r126 = r59 + r63;
        if (zzhff.zzj(r35, r59, r126) == false) goto L262;
        r115.add(new String(r35, r59, r63, zzhcb.zzb));
        r59 = r126;
        goto L247
    L262:
        throw zzhcd.zzd();
    L264:
        throw zzhcd.zzf();
    L266:
        r30 = r23;
        r54 = r8;
        r55 = r26;
        r56 = r18;
        r57 = r27;
        r58 = r21;
        if (r19 != 2) goto L279;
        zzgzp r127 = (zzgzp) r115;
        r59 = zzgzo.zzh(r35, r54, r12);
        int r66 = r12.zza + r59;
    L269:
        if (r59 >= r66) goto L275;
        r59 = zzgzo.zzk(r35, r59, r12);
        if (r12.zzb == 0) goto L273;
        boolean r67 = true;
    L274:
        r127.zzg(r67);
        goto L269
    L273:
        r67 = false;
        goto L274
    L275:
        if (r59 == r66) goto L326;
        throw zzhcd.zzj();
    L279:
        if (r19 != 0) goto L265;
        zzgzp r128 = (zzgzp) r115;
        r59 = zzgzo.zzk(r35, r54, r12);
        if (r12.zzb == 0) goto L283;
    L282:
        boolean r68 = true;
    L284:
        r128.zzg(r68);
        if (r59 >= r55) goto L326;
        int r69 = zzgzo.zzh(r35, r59, r12);
        if (r30 != r12.zza) goto L326;
        r59 = zzgzo.zzk(r35, r69, r12);
        if (r12.zzb != 0) goto L282;
    L283:
        r68 = false;
        goto L284
    L510:
        r68 = false;
        goto L284
    L291:
        r30 = r23;
        r54 = r8;
        r55 = r26;
        r56 = r18;
        r57 = r27;
        r58 = r21;
        if (r19 != 2) goto L301;
        zzhbp r129 = (zzhbp) r115;
        r59 = zzgzo.zzh(r35, r54, r12);
        int r70 = r12.zza + r59;
    L294:
        if (r59 >= r70) goto L296;
        r129.zzi(zzgzo.zzb(r35, r59));
        r59 = r59 + 4;
        goto L294
    L296:
        if (r59 == r70) goto L326;
        throw zzhcd.zzj();
    L301:
        if (r19 != 5) goto L265;
        r59 = r54 + 4;
        zzhbp r130 = (zzhbp) r115;
        r130.zzi(zzgzo.zzb(r35, r54));
    L303:
        if (r59 >= r55) goto L326;
        int r71 = zzgzo.zzh(r35, r59, r12);
        if (r30 != r12.zza) goto L326;
        r130.zzi(zzgzo.zzb(r35, r71));
        r59 = r71 + 4;
        goto L303
    L307:
        r30 = r23;
        r54 = r8;
        r55 = r26;
        r56 = r18;
        r57 = r27;
        r58 = r21;
        if (r19 != 2) goto L317;
        zzhct r131 = (zzhct) r115;
        r59 = zzgzo.zzh(r35, r54, r12);
        int r72 = r12.zza + r59;
    L310:
        if (r59 >= r72) goto L312;
        r131.zzg(zzgzo.zzn(r35, r59));
        r59 = r59 + 8;
        goto L310
    L312:
        if (r59 == r72) goto L326;
        throw zzhcd.zzj();
    L317:
        if (r19 != 1) goto L265;
        r59 = r54 + 8;
        zzhct r132 = (zzhct) r115;
        r132.zzg(zzgzo.zzn(r35, r54));
    L319:
        if (r59 >= r55) goto L326;
        int r73 = zzgzo.zzh(r35, r59, r12);
        if (r30 != r12.zza) goto L326;
        r132.zzg(zzgzo.zzn(r35, r73));
        r59 = r73 + 8;
        goto L319
    L323:
        r30 = r23;
        r54 = r8;
        r55 = r26;
        r56 = r18;
        r57 = r27;
        r58 = r21;
        if (r19 != 2) goto L327;
        r59 = zzgzo.zzf(r35, r54, r115, r12);
        goto L326
    L327:
        if (r19 != 0) goto L265;
        r8 = r54;
        r31 = r58;
        r32 = r55;
        r116 = r56;
        r117 = r57;
        r0 = zzgzo.zzj(r30, r35, r8, r37, r115, r39);
        goto L383
    L329:
        r30 = r23;
        r8 = r8;
        r116 = r18;
        r117 = r27;
        r31 = r21;
        r32 = r26;
        if (r19 != 2) goto L338;
        zzhct r133 = (zzhct) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r74 = r12.zza + r0;
    L332:
        if (r0 >= r74) goto L334;
        r0 = zzgzo.zzk(r35, r0, r12);
        r133.zzg(r12.zzb);
        goto L332
    L334:
        if (r0 == r74) goto L383;
        throw zzhcd.zzj();
    L338:
        if (r19 != 0) goto L382;
        zzhct r134 = (zzhct) r115;
        r0 = zzgzo.zzk(r35, r8, r12);
    L340:
        r134.zzg(r12.zzb);
        if (r0 >= r32) goto L383;
        int r75 = zzgzo.zzh(r35, r0, r12);
        if (r30 != r12.zza) goto L383;
        r0 = zzgzo.zzk(r35, r75, r12);
        goto L340
    L345:
        r30 = r23;
        r8 = r8;
        r116 = r18;
        r117 = r27;
        r31 = r21;
        r32 = r26;
        if (r19 != 2) goto L355;
        zzhbf r135 = (zzhbf) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r76 = r12.zza + r0;
    L348:
        if (r0 >= r76) goto L350;
        r135.zzh(Float.intBitsToFloat(zzgzo.zzb(r35, r0)));
        r0 = r0 + 4;
        goto L348
    L350:
        if (r0 == r76) goto L383;
        throw zzhcd.zzj();
    L355:
        if (r19 != 5) goto L382;
        int r77 = r8 + 4;
        zzhbf r136 = (zzhbf) r115;
        r136.zzh(Float.intBitsToFloat(zzgzo.zzb(r35, r8)));
    L357:
        if (r77 >= r32) goto L377;
        int r78 = zzgzo.zzh(r35, r77, r12);
        if (r30 != r12.zza) goto L377;
        r136.zzh(Float.intBitsToFloat(zzgzo.zzb(r35, r78)));
        r77 = r78 + 4;
    L377:
        r0 = r77;
        goto L383
    L361:
        r30 = r23;
        r8 = r8;
        r116 = r18;
        r117 = r27;
        r31 = r21;
        r32 = r26;
        if (r19 != 2) goto L371;
        zzhav r137 = (zzhav) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r79 = r12.zza + r0;
    L364:
        if (r0 >= r79) goto L366;
        r137.zzh(Double.longBitsToDouble(zzgzo.zzn(r35, r0)));
        r0 = r0 + 8;
        goto L364
    L366:
        if (r0 == r79) goto L383;
        throw zzhcd.zzj();
    L371:
        if (r19 != 1) goto L382;
        r77 = r8 + 8;
        zzhav r138 = (zzhav) r115;
        r138.zzh(Double.longBitsToDouble(zzgzo.zzn(r35, r8)));
    L373:
        if (r77 >= r32) goto L377;
        int r80 = zzgzo.zzh(r35, r77, r12);
        if (r30 != r12.zza) goto L377;
        r138.zzh(Double.longBitsToDouble(zzgzo.zzn(r35, r80)));
        r77 = r80 + 8;
        goto L373
    L144:
        if (r19 != 2) goto L152;
        zzhct r139 = (zzhct) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r81 = r12.zza + r0;
    L146:
        if (r0 >= r81) goto L148;
        r0 = zzgzo.zzk(r35, r0, r12);
        r139.zzg(zzham.zzH(r12.zzb));
        goto L146
    L148:
        if (r0 != r81) goto L151;
    L175:
        r30 = r23;
        r8 = r8;
        r116 = r18;
        r117 = r27;
        r31 = r21;
        r32 = r26;
        goto L383
    L151:
        throw zzhcd.zzj();
    L152:
        if (r19 != 0) goto L184;
        zzhct r140 = (zzhct) r115;
        r0 = zzgzo.zzk(r35, r8, r12);
    L154:
        r140.zzg(zzham.zzH(r12.zzb));
        if (r0 >= r26) goto L175;
        int r82 = zzgzo.zzh(r35, r0, r12);
        if (r23 != r12.zza) goto L175;
        r0 = zzgzo.zzk(r35, r82, r12);
    L184:
        r30 = r23;
        r8 = r8;
        r116 = r18;
        r117 = r27;
        r31 = r21;
        r32 = r26;
        goto L382
    L160:
        if (r19 != 2) goto L168;
        zzhbp r141 = (zzhbp) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r83 = r12.zza + r0;
    L162:
        if (r0 >= r83) goto L164;
        r0 = zzgzo.zzh(r35, r0, r12);
        r141.zzi(zzham.zzF(r12.zza));
        goto L162
    L164:
        if (r0 == r83) goto L175;
        throw zzhcd.zzj();
    L168:
        if (r19 != 0) goto L184;
        zzhbp r142 = (zzhbp) r115;
        r0 = zzgzo.zzh(r35, r8, r12);
    L170:
        r142.zzi(zzham.zzF(r12.zza));
        if (r0 >= r26) goto L175;
        int r84 = zzgzo.zzh(r35, r0, r12);
        if (r23 != r12.zza) goto L175;
        r0 = zzgzo.zzh(r35, r84, r12);
        goto L170
    L177:
        if (r19 != 2) goto L180;
        int r85 = zzgzo.zzf(r35, r8, r115, r12);
    L179:
        int r213 = r85;
        zzheb.zzo(r34, r21, r115, r6.zzw(r18), null, r6.zzn);
        r30 = r23;
        r0 = r213;
        goto L183
    L180:
        if (r19 != 0) goto L184;
        r85 = zzgzo.zzj(r23, r35, r8, r37, r115, r39);
        goto L179
    L134:
        r114 = r210 + r210;
        goto L135
    L136:
        r113 = r113;
        goto L137
    L386:
        int r86 = r18;
        int r87 = r21;
        int r143 = r8;
        if (r22 == 50) goto L389;
        r3 = r23;
        r7 = r34;
        Unsafe r88 = zzb;
        long r89 = r110[r86 + 2] & 1048575;
        switch(r22) {
            case 51: goto L468;
            case 52: goto L465;
            case 53: goto L461;
            case 54: goto L461;
            case 55: goto L457;
            case 56: goto L454;
            case 57: goto L451;
            case 58: goto L444;
            case 59: goto L429;
            case 60: goto L425;
            case 61: goto L419;
            case 62: goto L457;
            case 63: goto L410;
            case 64: goto L451;
            case 65: goto L454;
            case 66: goto L407;
            case 67: goto L404;
            case 68: goto L401;
            default: goto L399;
        };
    L399:
        r119 = r37;
        int r312 = r86;
        r118 = r87;
        r42 = r12;
        int r144 = r143;
    L472:
        r0 = r144;
    L473:
        if (r0 == r144) goto L475;
        r6 = this;
        r2 = r312;
        r38 = r38;
        r12 = r42;
        r37 = r119;
        r1 = r118;
        r4 = r112;
        r11 = r27;
    L110:
        r5 = r24;
        goto L111
    L475:
        r41 = r312;
        r43 = r38;
        r40 = r0;
        goto L476
    L404:
        int r90 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 0) goto L424;
        int r91 = zzgzo.zzk(r35, r144, r42);
        r88.putObject(r7, r111, Long.valueOf(zzham.zzH(r42.zzb)));
        r88.putInt(r7, r89, r90);
        r0 = r91;
    L423:
        r119 = r37;
        r312 = r86;
        r118 = r90;
    L424:
        r119 = r37;
        r312 = r86;
        r118 = r90;
        goto L472
    L407:
        r90 = r87;
        r42 = r12;
        r144 = r143;
        long r145 = r89;
        if (r19 != 0) goto L424;
        r0 = zzgzo.zzh(r35, r144, r42);
        Object r92 = Integer.valueOf(zzham.zzF(r42.zza));
    L422:
        r88.putObject(r7, r111, r92);
        r88.putInt(r7, r145, r90);
        goto L423
    L410:
        r90 = r87;
        r42 = r12;
        r144 = r143;
        r145 = r89;
        if (r19 != 0) goto L424;
        r0 = zzgzo.zzh(r35, r144, r42);
        int r93 = r42.zza;
        zzhbu r94 = zzw(r86);
        if (r94 != null) goto L415;
    L418:
        r92 = Integer.valueOf(r93);
        goto L422
    L415:
        if (r94.zza(r93) == true) goto L418;
        zzd(r34).zzj(r3, Long.valueOf(r93));
        goto L423
    L419:
        r90 = r87;
        r42 = r12;
        r144 = r143;
        r145 = r89;
        if (r19 != 2) goto L424;
        r0 = zzgzo.zza(r35, r144, r42);
        r92 = r42.zzc;
        goto L422
    L425:
        r42 = r12;
        r144 = r143;
        if (r19 != 2) goto L428;
        Object r95 = zzB(r7, r87, r86);
        r118 = r87;
        r0 = zzgzo.zzm(r95, zzx(r86), r35, r144, r37, r39);
        zzK(r7, r118, r86, r95);
        r312 = r86;
        r3 = r3;
        r119 = r37;
        goto L473
    L428:
        r118 = r87;
        r119 = r37;
        r312 = r86;
        goto L472
    L429:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 2) goto L443;
        int r96 = zzgzo.zzh(r35, r144, r42);
        int r97 = r42.zza;
        if (r97 != 0) goto L434;
        r88.putObject(r7, r111, "");
    L442:
        r88.putInt(r7, r89, r118);
        r0 = r96;
        goto L473
    L434:
        int r98 = r96 + r97;
        if ((r20 & 536870912) != 0) goto L437;
    L441:
        r88.putObject(r7, r111, new String(r35, r96, r97, zzhcb.zzb));
        r96 = r98;
        goto L442
    L437:
        if (zzhff.zzj(r35, r96, r98) == true) goto L441;
        throw zzhcd.zzd();
    L443:
        r312 = r312;
        goto L472
    L444:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 0) goto L472;
        r0 = zzgzo.zzk(r35, r144, r42);
        if (r42.zzb == 0) goto L449;
        boolean r214 = true;
    L450:
        Object r99 = Boolean.valueOf(r214);
    L471:
        r88.putObject(r7, r111, r99);
        r88.putInt(r7, r89, r118);
        goto L473
    L449:
        r214 = false;
        goto L450
    L451:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 5) goto L472;
        r0 = r144 + 4;
        int r100 = zzgzo.zzb(r35, r144);
    L460:
        r99 = Integer.valueOf(r100);
        goto L471
    L454:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 1) goto L472;
        r0 = r144 + 8;
        long r101 = zzgzo.zzn(r35, r144);
    L464:
        r99 = Long.valueOf(r101);
        goto L471
    L457:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 0) goto L472;
        r0 = zzgzo.zzh(r35, r144, r42);
        r100 = r42.zza;
        goto L460
    L461:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 0) goto L472;
        r0 = zzgzo.zzk(r35, r144, r42);
        r101 = r42.zzb;
        goto L464
    L465:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 5) goto L472;
        r0 = r144 + 4;
        r99 = Float.valueOf(Float.intBitsToFloat(zzgzo.zzb(r35, r144)));
        goto L471
    L468:
        r119 = r37;
        r312 = r86;
        r118 = r87;
        r42 = r12;
        r144 = r143;
        if (r19 != 1) goto L472;
        r0 = r144 + 8;
        r99 = Double.valueOf(Double.longBitsToDouble(zzgzo.zzn(r35, r144)));
        goto L471
    L401:
        if (r19 != 3) goto L399;
        Object r102 = zzB(r7, r87, r86);
        zzgzn r103 = r12;
        int r104 = zzgzo.zzl(r102, zzx(r86), r35, r143, r37, (r3 & (-8)) | 4, r39);
        zzK(r7, r87, r86, r102);
        r119 = r37;
        r144 = r143;
        r312 = r86;
        r118 = r87;
        r0 = r104;
        r42 = r103;
        goto L473
    L389:
        if (r19 == 2) goto L390;
        r3 = r23;
        r7 = r34;
    L396:
        r43 = r38;
        r41 = r86;
        r119 = r26;
        r40 = r143;
        r118 = r87;
        r42 = r12;
        goto L476
    L390:
        Unsafe r105 = zzb;
        Object r106 = r6.zzz(r86);
        Object r107 = r105.getObject(r34, r111);
        if (zzhcz.zza(r107) == false) goto L393;
        zzhcy r108 = zzhcy.zza().zzb();
        zzhcz.zzb(r108, r107);
        r105.putObject(r34, r111, r108);
    L393:
        zzhcx r109 = (zzhcx) r106;
        throw null;
    L117:
        if (r19 != 2) goto L126;
        zzhca r146 = (zzhca) r25.getObject(r7, r111);
        if (r146.zzc() == true) goto L125;
        int r147 = r146.size();
        if (r147 != 0) goto L123;
        int r148 = 10;
    L124:
        r146 = r146.zzf(r148);
        r25.putObject(r7, r111, r146);
        goto L125
    L123:
        r148 = r147 + r147;
    L125:
        r1 = r21;
        int r149 = zzgzo.zze(r6.zzx(r18), r23, r35, r8, r37, r146, r39);
        r38 = r38;
        r12 = r12;
        r37 = r26;
        r11 = r25;
        r4 = r112;
        r5 = r24;
        r10 = -1;
        r3 = r23;
        r2 = r18;
        r0 = r149;
        goto L3
    L126:
        r143 = r8;
        r87 = r21;
        r3 = r23;
        r27 = r25;
        r86 = r18;
        goto L396
    L22:
        int r150 = r110[r18 + 2];
        int r151 = 1 << (r150 >>> 20);
        int r152 = 1048575;
        int r153 = r150 & 1048575;
        if (r153 == r5) goto L30;
        if (r5 == 1048575) goto L26;
        r11.putInt(r7, r5, r4);
        r152 = 1048575;
    L26:
        if (r153 != r152) goto L28;
        r4 = 0;
    L29:
        r24 = r153;
    L31:
        switch(r22) {
            case 0: goto L106;
            case 1: goto L103;
            case 2: goto L99;
            case 3: goto L99;
            case 4: goto L95;
            case 5: goto L92;
            case 6: goto L89;
            case 7: goto L82;
            case 8: goto L61;
            case 9: goto L58;
            case 10: goto L54;
            case 11: goto L95;
            case 12: goto L42;
            case 13: goto L89;
            case 14: goto L92;
            case 15: goto L38;
            case 16: goto L35;
            default: goto L32;
        };
    L35:
        if (r19 != 0) goto L37;
        int r154 = r4 | r151;
        int r155 = zzgzo.zzk(r35, r8, r12);
        int r156 = r21;
        int r157 = r18;
        r11.putLong(r34, r111, zzham.zzH(r12.zzb));
        r0 = r155;
        r4 = r154;
    L41:
        r1 = r156;
        r2 = r157;
        r3 = r23;
        goto L110
    L37:
        int r158 = r18;
    L53:
        int r159 = r23;
    L113:
        r43 = r38;
        r112 = r4;
        r41 = r158;
        r119 = r37;
        r42 = r12;
        r118 = r21;
        r27 = r11;
        int r313 = r8;
        r3 = r159;
        r40 = r313;
        goto L476
    L38:
        r157 = r18;
        r156 = r21;
        if (r19 != 0) goto L52;
        r4 = r4 | r151;
        r0 = zzgzo.zzh(r35, r8, r12);
        r11.putInt(r7, r111, zzham.zzF(r12.zza));
    L52:
        r21 = r156;
        r158 = r157;
        goto L53
    L42:
        r157 = r18;
        r156 = r21;
        if (r19 != 0) goto L52;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r160 = r12.zza;
        zzhbu r161 = r6.zzw(r157);
        if ((r20 & Integer.MIN_VALUE) == 0) goto L51;
        if (r161 == null) goto L51;
        if (r161.zza(r160) == true) goto L51;
        int r162 = r23;
        zzd(r34).zzj(r162, Long.valueOf(r160));
    L109:
        r37 = r37;
        r38 = r38;
        r3 = r162;
        r1 = r156;
        r2 = r157;
    L51:
        r162 = r23;
        r4 = r4 | r151;
    L98:
        r11.putInt(r7, r111, r160);
        goto L109
    L54:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 2) goto L112;
        r4 = r4 | r151;
        r0 = zzgzo.zza(r35, r8, r12);
    L57:
        r11.putObject(r7, r111, r12.zzc);
    L112:
        r4 = r4;
        r159 = r162;
        r21 = r156;
        r158 = r157;
        goto L113
    L58:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 2) goto L112;
        Object r163 = r6.zzA(r7, r157);
        r0 = zzgzo.zzm(r163, r6.zzx(r157), r35, r8, r37, r39);
        r6.zzJ(r7, r157, r163);
        r37 = r37;
        r3 = r162;
        r1 = r156;
        r2 = r157;
        r4 = r4 | r151;
        r5 = r24;
        r10 = -1;
        r38 = r38;
        goto L3
    L61:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 2) goto L112;
        if (zzM(r20) == false) goto L74;
        r0 = zzgzo.zzh(r35, r8, r12);
        int r164 = r12.zza;
        if (r164 < 0) goto L73;
        int r165 = r4 | r151;
        if (r164 != 0) goto L70;
        r12.zzc = "";
    L71:
        r4 = r165;
        goto L57
    L70:
        r12.zzc = zzhff.zzh(r35, r0, r164);
        r0 = r0 + r164;
        goto L71
    L73:
        throw zzhcd.zzf();
    L74:
        int r166 = r4 | r151;
        int r167 = zzgzo.zzh(r35, r8, r12);
        int r168 = r12.zza;
        if (r168 < 0) goto L81;
        if (r168 != 0) goto L78;
        r12.zzc = "";
    L79:
        r4 = r166;
        r0 = r167;
        goto L57
    L78:
        r12.zzc = new String(r35, r167, r168, zzhcb.zzb);
        r167 = r167 + r168;
        goto L79
    L81:
        throw zzhcd.zzf();
    L82:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 0) goto L112;
        r4 = r4 | r151;
        r0 = zzgzo.zzk(r35, r8, r12);
        if (r12.zzb == 0) goto L87;
        boolean r169 = true;
    L88:
        zzhfa.zzp(r7, r111, r169);
        goto L109
    L87:
        r169 = false;
        goto L88
    L89:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 5) goto L112;
        r0 = r8 + 4;
        r4 = r4 | r151;
        r160 = zzgzo.zzb(r35, r8);
        goto L98
    L92:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 1) goto L112;
        int r170 = r8 + 8;
        int r171 = r4 | r151;
        long r172 = zzgzo.zzn(r35, r8);
    L102:
        r11.putLong(r34, r111, r172);
        r37 = r37;
        r38 = r38;
        r3 = r162;
        r1 = r156;
        r2 = r157;
        r4 = r171;
        r0 = r170;
        goto L110
    L95:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 0) goto L112;
        r4 = r4 | r151;
        r0 = zzgzo.zzh(r35, r8, r12);
        r160 = r12.zza;
        goto L98
    L99:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 0) goto L112;
        r171 = r4 | r151;
        r170 = zzgzo.zzk(r35, r8, r12);
        r172 = r12.zzb;
        goto L102
    L103:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 5) goto L112;
        r0 = r8 + 4;
        r4 = r4 | r151;
        zzhfa.zzs(r7, r111, Float.intBitsToFloat(zzgzo.zzb(r35, r8)));
        goto L109
    L106:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 1) goto L112;
        r0 = r8 + 8;
        r4 = r4 | r151;
        zzhfa.zzr(r7, r111, Double.longBitsToDouble(zzgzo.zzn(r35, r8)));
        goto L109
    L32:
        r157 = r18;
        r156 = r21;
        r162 = r23;
        if (r19 != 3) goto L112;
        int r173 = r4 | r151;
        Object r174 = r6.zzA(r7, r157);
        Unsafe r175 = r11;
        int r176 = r8;
        int r177 = zzgzo.zzl(r174, r6.zzx(r157), r35, r176, r37, (r156 << 3) | 4, r39);
        r6.zzJ(r7, r157, r174);
        r38 = r38;
        r12 = r12;
        r37 = r37;
        r11 = r175;
        r0 = r177;
        r5 = r24;
        r10 = -1;
        r4 = r173;
        r3 = r162;
        r2 = r157;
        r1 = r156;
        goto L3
    L28:
        r4 = r11.getInt(r7, r153);
        goto L29
    L30:
        r24 = r5;
        goto L31
    L19:
        r40 = r8;
        r112 = r4;
        r24 = r5;
        r3 = r14;
        r27 = r11;
        r42 = r12;
        r43 = r38;
        r119 = r37;
        r41 = 0;
        r118 = r15;
        goto L476
    L13:
        if (r15 > r6.zzf) goto L15;
        r17 = r6.zzs(r15, r16);
        goto L17
    L16:
        r17 = r6.zzq(r15);
        goto L17
    L7:
        r14 = r9;
        goto L8
    L490:
        r120 = r6;
        r43 = r38;
        r119 = r37;
        r121 = r11;
        r45 = r0;
        r46 = r3;
        r44 = 1048575;
        goto L491
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final Object zze() {
        return ((zzhbo) this.zzg).zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzf(Object r8) {
        if (zzQ(r8) == true) goto L6;
        return;
    L6:
        if ((r8 instanceof zzhbo) == false) goto L8;
        zzhbo r0 = (zzhbo) r8;
        r0.zzbU();
        r0.zzbT();
        r0.zzbW();
    L8:
        int[] r1 = this.zzc;
        int r2 = 0;
    L10:
        if (r2 >= r1.length) goto L30;
        int r3 = zzu(r2);
        int r4 = 1048575 & r3;
        int r5 = zzt(r3);
        long r6 = r4;
        if (r5 == 9) goto L27;
        if (r5 == 60) goto L24;
        if (r5 == 68) goto L24;
        switch(r5) {
            case 17: goto L27;
            case 18: goto L22;
            case 19: goto L22;
            case 20: goto L22;
            case 21: goto L22;
            case 22: goto L22;
            case 23: goto L22;
            case 24: goto L22;
            case 25: goto L22;
            case 26: goto L22;
            case 27: goto L22;
            case 28: goto L22;
            case 29: goto L22;
            case 30: goto L22;
            case 31: goto L22;
            case 32: goto L22;
            case 33: goto L22;
            case 34: goto L22;
            case 35: goto L22;
            case 36: goto L22;
            case 37: goto L22;
            case 38: goto L22;
            case 39: goto L22;
            case 40: goto L22;
            case 41: goto L22;
            case 42: goto L22;
            case 43: goto L22;
            case 44: goto L22;
            case 45: goto L22;
            case 46: goto L22;
            case 47: goto L22;
            case 48: goto L22;
            case 49: goto L22;
            case 50: goto L19;
            default: goto L29;
        };
    L19:
        Unsafe r7 = zzb;
        Object r9 = r7.getObject(r8, r6);
        if (r9 == null) goto L29;
        ((zzhcy) r9).zzc();
        r7.putObject(r8, r6, r9);
        goto L29
    L22:
        this.zzm.zzb(r8, r6);
    L29:
        r2 = r2 + 3;
    L24:
        if (zzR(r8, this.zzc[r2], r2) == false) goto L29;
    L28:
        zzx(r2).zzf(zzb.getObject(r8, r6));
    L27:
        if (zzN(r8, r2) == false) goto L29;
    L30:
        this.zzn.zzm(r8);
        if (this.zzh == false) goto L42;
        this.zzo.zzf(r8);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzg(Object r7, Object r8) {
        zzD(r7);
        r8.getClass();
        int r0 = 0;
    L4:
        if (r0 >= this.zzc.length) goto L68;
        int r1 = zzu(r0);
        int r2 = 1048575 & r1;
        int[] r3 = this.zzc;
        int r4 = zzt(r1);
        int r5 = r3[r0];
        long r6 = r2;
        switch(r4) {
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
        zzF(r7, r8, r0);
        goto L67
    L15:
        int r9 = zzheb.zza;
        zzhfa.zzv(r7, r6, zzhcz.zzb(zzhfa.zzh(r7, r6), zzhfa.zzh(r8, r6)));
        goto L67
    L16:
        this.zzm.zzc(r7, r8, r6);
        goto L67
    L38:
        zzE(r7, r8, r0);
        goto L67
    L9:
        if (zzR(r8, r5, r0) == false) goto L67;
    L14:
        zzhfa.zzv(r7, r6, zzhfa.zzh(r8, r6));
        zzI(r7, r5, r0);
        goto L67
    L13:
        if (zzR(r8, r5, r0) == false) goto L67;
    L18:
        if (zzN(r8, r0) == false) goto L67;
    L59:
        zzhfa.zzu(r7, r6, zzhfa.zzf(r8, r6));
    L66:
        zzH(r7, r0);
        goto L67
    L21:
        if (zzN(r8, r0) == false) goto L67;
    L53:
        zzhfa.zzt(r7, r6, zzhfa.zzd(r8, r6));
        goto L66
    L24:
        if (zzN(r8, r0) == false) goto L67;
    L27:
        if (zzN(r8, r0) == false) goto L67;
    L30:
        if (zzN(r8, r0) == false) goto L67;
    L33:
        if (zzN(r8, r0) == false) goto L67;
    L36:
        if (zzN(r8, r0) == false) goto L67;
    L41:
        zzhfa.zzv(r7, r6, zzhfa.zzh(r8, r6));
        goto L66
    L40:
        if (zzN(r8, r0) == false) goto L67;
    L43:
        if (zzN(r8, r0) == false) goto L67;
        zzhfa.zzp(r7, r6, zzhfa.zzz(r8, r6));
        goto L66
    L46:
        if (zzN(r8, r0) == false) goto L67;
    L49:
        if (zzN(r8, r0) == false) goto L67;
    L52:
        if (zzN(r8, r0) == false) goto L67;
    L55:
        if (zzN(r8, r0) == false) goto L67;
    L58:
        if (zzN(r8, r0) == false) goto L67;
    L61:
        if (zzN(r8, r0) == false) goto L67;
        zzhfa.zzs(r7, r6, zzhfa.zzc(r8, r6));
        goto L66
    L64:
        if (zzN(r8, r0) == false) goto L67;
        zzhfa.zzr(r7, r6, zzhfa.zzb(r8, r6));
    L67:
        r0 = r0 + 3;
        goto L4
    L68:
        zzheb.zzr(this.zzn, r7, r8);
        if (this.zzh == false) goto L98;
        zzheb.zzq(this.zzo, r7, r8);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzh(Object r18, zzhdr r19, zzhay r20) throws IOException {
        Object r15 = r18;
        zzhay r6 = r20;
        r20.getClass();
        zzD(r18);
        zzheq r14 = this.zzn;
        zzhaz r5 = this.zzo;
        zzhbd r8 = null;
        Object r13 = null;
    L198:
        int r2 = r19.zzc();     // Catch: Throwable -> L182
        int r1 = zzq(r2);     // Catch: Throwable -> L182
        if (r1 < 0) goto L6;
        r13 = r13;
        zzheq r10 = r14;
        r15 = r15;
        int r3 = zzu(r1);     // Catch: Throwable -> L180
    L167:
        r13 = r13;
        r5 = r5;
        r6 = r6;
    L168:
        r10.zzs(r19);     // Catch: Throwable -> L165
        if (r13 != null) goto L172;
        r13 = r10.zzc(r15);     // Catch: Throwable -> L165
    L172:
        if (r10.zzr(r13, r19) == false) goto L173;
    L156:
        r5 = r5;
        r6 = r6;
    L157:
        r14 = r10;
        goto L198
    L173:
        int r0 = this.zzk;
    L175:
        if (r0 >= this.zzl) goto L177;
        zzy(r18, this.zzj[r0], r13, r10, r18);
        r0 = r0 + 1;
    L177:
        if (r13 == null) goto L218;
        r10.zzn(r15, r13);
        return;
    L218:
        return;
    L44:
        switch(zzt(r3)) {
            case 0: goto L155;
            case 1: goto L154;
            case 2: goto L153;
            case 3: goto L152;
            case 4: goto L151;
            case 5: goto L150;
            case 6: goto L149;
            case 7: goto L148;
            case 8: goto L147;
            case 9: goto L146;
            case 10: goto L145;
            case 11: goto L144;
            case 12: goto L137;
            case 13: goto L136;
            case 14: goto L135;
            case 15: goto L134;
            case 16: goto L132;
            case 17: goto L130;
            case 18: goto L129;
            case 19: goto L128;
            case 20: goto L127;
            case 21: goto L126;
            case 22: goto L125;
            case 23: goto L124;
            case 24: goto L123;
            case 25: goto L122;
            case 26: goto L118;
            case 27: goto L117;
            case 28: goto L116;
            case 29: goto L115;
            case 30: goto L114;
            case 31: goto L113;
            case 32: goto L112;
            case 33: goto L111;
            case 34: goto L110;
            case 35: goto L108;
            case 36: goto L106;
            case 37: goto L104;
            case 38: goto L102;
            case 39: goto L100;
            case 40: goto L98;
            case 41: goto L96;
            case 42: goto L94;
            case 43: goto L92;
            case 44: goto L89;
            case 45: goto L88;
            case 46: goto L87;
            case 47: goto L86;
            case 48: goto L85;
            case 49: goto L84;
            case 50: goto L76;
            case 51: goto L75;
            case 52: goto L74;
            case 53: goto L73;
            case 54: goto L72;
            case 55: goto L71;
            case 56: goto L70;
            case 57: goto L69;
            case 58: goto L68;
            case 59: goto L66;
            case 60: goto L65;
            case 61: goto L64;
            case 62: goto L63;
            case 63: goto L56;
            case 64: goto L55;
            case 65: goto L54;
            case 66: goto L52;
            case 67: goto L51;
            case 68: goto L49;
            default: goto L45;
        };
    L45:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        if (r13 != null) goto L160;
        r13 = r10.zzc(r15);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L160
    L165:
        th = th;
    L184:
        int r9 = this.zzk;
    L186:
        if (r9 >= this.zzl) goto L188;
        zzy(r18, this.zzj[r9], r13, r10, r18);
        r9 = r9 + 1;
        goto L186
    L188:
        if (r13 == null) goto L190;
        r10.zzn(r15, r13);
    L190:
        throw th;
    L160:
        if (r10.zzr(r13, r19) == true) goto L156;
        int r4 = this.zzk;
    L163:
        if (r4 >= this.zzl) goto L177;
        zzy(r18, this.zzj[r4], r13, r10, r18);
        r4 = r4 + 1;
        goto L163
    L49:
        zzhde r7 = (zzhde) zzB(r15, r2, r1);     // Catch: zzhcc -> L167 Throwable -> L180
        r19.zzv(r7, zzx(r1), r6);     // Catch: zzhcc -> L167 Throwable -> L180
    L50:
        zzK(r15, r2, r1, r7);     // Catch: zzhcc -> L167 Throwable -> L180
    L67:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        goto L156
    L51:
        zzhfa.zzv(r15, r3 & 1048575, Long.valueOf(r19.zzn()));     // Catch: zzhcc -> L167 Throwable -> L180
    L53:
        zzI(r15, r2, r1);     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L52:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r19.zzi()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L54:
        zzhfa.zzv(r15, r3 & 1048575, Long.valueOf(r19.zzm()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L55:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r19.zzh()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L56:
        int r11 = r19.zze();     // Catch: zzhcc -> L167 Throwable -> L180
        zzhbu r16 = zzw(r1);     // Catch: zzhcc -> L167 Throwable -> L180
        if (r16 != null) goto L59;
    L62:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r11));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L59:
        if (r16.zza(r11) == true) goto L62;
        r13 = zzheb.zzp(r15, r2, r11, r13, r10);     // Catch: zzhcc -> L167 Throwable -> L180
        goto L157
    L63:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r19.zzj()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L64:
        zzhfa.zzv(r15, r3 & 1048575, r19.zzp());     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L65:
        r7 = (zzhde) zzB(r15, r2, r1);     // Catch: zzhcc -> L167 Throwable -> L180
        r19.zzw(r7, zzx(r1), r6);     // Catch: zzhcc -> L167 Throwable -> L180
        goto L50
    L66:
        zzG(r15, r3, r19);     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L68:
        zzhfa.zzv(r15, r3 & 1048575, Boolean.valueOf(r19.zzP()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L69:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r19.zzf()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L70:
        zzhfa.zzv(r15, r3 & 1048575, Long.valueOf(r19.zzk()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L71:
        zzhfa.zzv(r15, r3 & 1048575, Integer.valueOf(r19.zzg()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L72:
        zzhfa.zzv(r15, r3 & 1048575, Long.valueOf(r19.zzo()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L73:
        zzhfa.zzv(r15, r3 & 1048575, Long.valueOf(r19.zzl()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L74:
        zzhfa.zzv(r15, r3 & 1048575, Float.valueOf(r19.zzb()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L75:
        zzhfa.zzv(r15, r3 & 1048575, Double.valueOf(r19.zza()));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L53
    L76:
        Object r12 = zzz(r1);     // Catch: zzhcc -> L167 Throwable -> L180
        long r17 = zzu(r1) & 1048575;     // Catch: zzhcc -> L167 Throwable -> L180
        Object r21 = zzhfa.zzh(r15, r17);     // Catch: zzhcc -> L167 Throwable -> L180
        if (r21 != null) goto L79;
        r21 = zzhcy.zza().zzb();     // Catch: zzhcc -> L167 Throwable -> L180
        zzhfa.zzv(r15, r17, r21);     // Catch: zzhcc -> L167 Throwable -> L180
    L82:
        zzhcy r22 = (zzhcy) r21;     // Catch: zzhcc -> L167 Throwable -> L180
        zzhcx r23 = (zzhcx) r12;     // Catch: zzhcc -> L167 Throwable -> L180
        throw null;     // Catch: zzhcc -> L167 Throwable -> L180
    L79:
        if (zzhcz.zza(r21) == false) goto L82;
        Object r24 = zzhcy.zza().zzb();     // Catch: zzhcc -> L167 Throwable -> L180
        zzhcz.zzb(r24, r21);     // Catch: zzhcc -> L167 Throwable -> L180
        zzhfa.zzv(r15, r17, r24);     // Catch: zzhcc -> L167 Throwable -> L180
        r21 = r24;
        goto L82
    L84:
        zzhdz r25 = zzx(r1);     // Catch: zzhcc -> L167 Throwable -> L180
        r19.zzE(this.zzm.zza(r15, r3 & 1048575), r25, r6);     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L85:
        r19.zzL(this.zzm.zza(r15, r3 & 1048575));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L86:
        r19.zzK(this.zzm.zza(r15, r3 & 1048575));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L87:
        r19.zzJ(this.zzm.zza(r15, r3 & 1048575));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L88:
        r19.zzI(this.zzm.zza(r15, r3 & 1048575));     // Catch: zzhcc -> L167 Throwable -> L180
        goto L67
    L89:
        List r26 = this.zzm.zza(r15, r3 & 1048575);     // Catch: zzhcc -> L167 Throwable -> L180
        r19.zzA(r26);     // Catch: zzhcc -> L167 Throwable -> L180
        r5 = r5;
        r6 = r6;
        r13 = zzheb.zzo(r18, r2, r26, zzw(r1), r13, r10);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L92:
        List r27 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L93:
        r19.zzN(r27);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L94:
        List r28 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L95:
        r19.zzx(r28);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L96:
        List r29 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L97:
        r19.zzB(r29);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L98:
        List r30 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L99:
        r19.zzC(r30);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L100:
        List r31 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L101:
        r19.zzF(r31);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L102:
        List r32 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L103:
        r19.zzO(r32);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L104:
        List r33 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L105:
        r19.zzG(r33);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L106:
        List r34 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L107:
        r19.zzD(r34);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L108:
        List r35 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
    L109:
        r19.zzz(r35);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L110:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzL(this.zzm.zza(r15, r3 & 1048575));     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L111:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzK(this.zzm.zza(r15, r3 & 1048575));     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L112:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzJ(this.zzm.zza(r15, r3 & 1048575));     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L113:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzI(this.zzm.zza(r15, r3 & 1048575));     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L114:
        r5 = r5;
        r6 = r6;
        List r36 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        r19.zzA(r36);     // Catch: Throwable -> L165 zzhcc -> L191
        r13 = zzheb.zzo(r18, r2, r36, zzw(r1), r13, r10);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L115:
        r27 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L93
    L116:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzy(this.zzm.zza(r15, r3 & 1048575));     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L117:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        r19.zzH(this.zzm.zza(r15, r3 & 1048575), zzx(r1), r6);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L118:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        if (zzM(r3) == false) goto L121;
        ((zzhan) r19).zzM(this.zzm.zza(r15, r3 & 1048575), true);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L121:
        ((zzhan) r19).zzM(this.zzm.zza(r15, r3 & 1048575), false);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L122:
        r28 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L95
    L123:
        r29 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L97
    L124:
        r30 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L99
    L125:
        r31 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L101
    L126:
        r32 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L103
    L127:
        r33 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L105
    L128:
        r34 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L107
    L129:
        r35 = this.zzm.zza(r15, r3 & 1048575);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L109
    L130:
        r6 = r6;
        zzhde r37 = (zzhde) zzA(r15, r1);     // Catch: Throwable -> L165 zzhcc -> L191
        r19.zzv(r37, zzx(r1), r6);     // Catch: Throwable -> L165 zzhcc -> L191
    L131:
        zzJ(r15, r1, r37);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L132:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzu(r15, r3 & 1048575, r19.zzn());     // Catch: Throwable -> L165 zzhcc -> L191
    L133:
        zzH(r15, r1);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L134:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzt(r15, r3 & 1048575, r19.zzi());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L135:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzu(r15, r3 & 1048575, r19.zzm());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L136:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzt(r15, r3 & 1048575, r19.zzh());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L137:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        int r38 = r19.zze();     // Catch: Throwable -> L165 zzhcc -> L191
        zzhbu r39 = zzw(r1);     // Catch: Throwable -> L165 zzhcc -> L191
        if (r39 != null) goto L140;
    L143:
        zzhfa.zzt(r15, r3 & 1048575, r38);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L140:
        if (r39.zza(r38) == true) goto L143;
        r13 = zzheb.zzp(r15, r2, r38, r13, r10);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L156
    L144:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzt(r15, r3 & 1048575, r19.zzj());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L145:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzv(r15, r3 & 1048575, r19.zzp());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L146:
        r6 = r6;
        r37 = (zzhde) zzA(r15, r1);     // Catch: Throwable -> L165 zzhcc -> L191
        r19.zzw(r37, zzx(r1), r6);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L131
    L147:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzG(r15, r3, r19);     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L148:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzp(r15, r3 & 1048575, r19.zzP());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L149:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzt(r15, r3 & 1048575, r19.zzf());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L150:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzu(r15, r3 & 1048575, r19.zzk());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L151:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzt(r15, r3 & 1048575, r19.zzg());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L152:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzu(r15, r3 & 1048575, r19.zzo());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L153:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzu(r15, r3 & 1048575, r19.zzl());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L154:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzs(r15, r3 & 1048575, r19.zzb());     // Catch: Throwable -> L165 zzhcc -> L191
        goto L133
    L155:
        r13 = r13;
        r5 = r5;
        r6 = r6;
        zzhfa.zzr(r15, r3 & 1048575, r19.zza());     // Catch: Throwable -> L165 zzhcc -> L191
    L180:
        th = th;
    L181:
        r13 = r13;
        goto L184
    L6:
        if (r2 == Integer.MAX_VALUE) goto L7;
        if (this.zzh == true) goto L15;
        Object r110 = null;
    L16:
        if (r110 == null) goto L24;
        if (r8 != null) goto L20;
        zzhbd r40 = r5.zzc(r15);     // Catch: Throwable -> L182
    L21:
        r13 = r13;
        zzheq r41 = r14;
        Object r42 = r15;
        r13 = r5.zze(r18, r19, r110, r20, r40, r13, r41);     // Catch: Throwable -> L38
        r8 = r40;
    L23:
        r15 = r42;
        r14 = r41;
    L38:
        th = th;
        r15 = r42;
        r10 = r41;
        goto L181
    L20:
        r40 = r8;
        goto L21
    L24:
        Object r43 = r13;
        r41 = r14;
        r42 = r15;
        r41.zzs(r19);     // Catch: Throwable -> L38
        if (r43 == null) goto L27;
        r13 = r43;
    L196:
        if (r41.zzr(r13, r19) == true) goto L23;
        int r44 = this.zzk;
    L33:
        if (r44 >= this.zzl) goto L35;
        zzheq r111 = r41;
        zzy(r18, this.zzj[r44], r13, r111, r18);
        r44 = r44 + 1;
        r42 = r42;
        r41 = r111;
        goto L33
    L35:
        r15 = r42;
        r10 = r41;
    L36:
        th = th;
        r15 = r42;
        r10 = r41;
        goto L184
    L27:
        r13 = r41.zzc(r42);     // Catch: Throwable -> L38
        goto L196
    L15:
        r110 = r5.zzd(r6, this.zzg, r2);     // Catch: Throwable -> L182
        goto L16
    L7:
        int r45 = this.zzk;
    L9:
        if (r45 >= this.zzl) goto L11;
        zzy(r18, this.zzj[r45], r13, r14, r18);
        r45 = r45 + 1;
        goto L9
    L11:
        r10 = r14;
        r15 = r15;
    L182:
        th = th;
        r10 = r14;
        r15 = r15;
        goto L184
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzi(Object r8, byte[] r9, int r10, int r11, zzgzn r12) throws IOException {
        zzc(r8, r9, r10, r11, 0, r12);
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final void zzj(Object r24, zzhfi r25) throws IOException {
        if (this.zzh == false) goto L7;
        zzhbd r0 = this.zzo.zzb(r24);
        if (r0.zza.isEmpty() == true) goto L7;
        Iterator r1 = r0.zzg();
        Map.Entry r2 = (Map.Entry) r1.next();
        Iterator r10 = r1;
    L8:
        int[] r11 = this.zzc;
        Unsafe r12 = zzb;
        int r3 = 1048575;
        int r4 = 0;
        int r15 = 0;
    L10:
        if (r15 >= r11.length) goto L187;
        int r5 = zzu(r15);
        int[] r6 = this.zzc;
        int r7 = zzt(r5);
        int r14 = r6[r15];
        if (r7 > 17) goto L21;
        int r8 = r6[r15 + 2];
        int r13 = r8 & 1048575;
        if (r13 == r3) goto L19;
        if (r13 != 1048575) goto L17;
        r4 = 0;
    L18:
        r3 = r13;
    L20:
        int r21 = 1 << (r8 >>> 20);
        int r20 = r4;
        Map.Entry r16 = r2;
    L22:
        int r9 = r3;
    L23:
        if (r16 == null) goto L30;
        if (this.zzo.zza(r16) > r14) goto L30;
        this.zzo.zzi(r25, r16);
        if (r10.hasNext() == true) goto L28;
        r16 = null;
        goto L23
    L28:
        r16 = (Map.Entry) r10.next();
    L30:
        long r17 = r5 & 1048575;
        switch(r7) {
            case 0: goto L183;
            case 1: goto L180;
            case 2: goto L177;
            case 3: goto L174;
            case 4: goto L171;
            case 5: goto L168;
            case 6: goto L165;
            case 7: goto L162;
            case 8: goto L159;
            case 9: goto L156;
            case 10: goto L153;
            case 11: goto L150;
            case 12: goto L147;
            case 13: goto L144;
            case 14: goto L141;
            case 15: goto L138;
            case 16: goto L135;
            case 17: goto L132;
            case 18: goto L130;
            case 19: goto L129;
            case 20: goto L128;
            case 21: goto L127;
            case 22: goto L126;
            case 23: goto L125;
            case 24: goto L124;
            case 25: goto L123;
            case 26: goto L122;
            case 27: goto L121;
            case 28: goto L120;
            case 29: goto L118;
            case 30: goto L116;
            case 31: goto L114;
            case 32: goto L112;
            case 33: goto L110;
            case 34: goto L108;
            case 35: goto L107;
            case 36: goto L106;
            case 37: goto L105;
            case 38: goto L104;
            case 39: goto L103;
            case 40: goto L102;
            case 41: goto L101;
            case 42: goto L100;
            case 43: goto L99;
            case 44: goto L98;
            case 45: goto L97;
            case 46: goto L96;
            case 47: goto L95;
            case 48: goto L94;
            case 49: goto L93;
            case 50: goto L89;
            case 51: goto L86;
            case 52: goto L83;
            case 53: goto L80;
            case 54: goto L77;
            case 55: goto L74;
            case 56: goto L71;
            case 57: goto L68;
            case 58: goto L65;
            case 59: goto L62;
            case 60: goto L59;
            case 61: goto L56;
            case 62: goto L53;
            case 63: goto L50;
            case 64: goto L47;
            case 65: goto L44;
            case 66: goto L41;
            case 67: goto L38;
            case 68: goto L35;
            default: goto L186;
        };
    L93:
        zzheb.zzA(this.zzc[r15], (List) r12.getObject(r24, r17), r25, zzx(r15));
        goto L186
    L94:
        int r18 = this.zzc[r15];
        List r19 = (List) r12.getObject(r24, r17);
        boolean r22 = true;
    L109:
        zzheb.zzH(r18, r19, r25, r22);
        goto L186
    L95:
        boolean r23 = true;
        int r26 = this.zzc[r15];
    L111:
        zzheb.zzG(r26, (List) r12.getObject(r24, r17), r25, r23);
        goto L186
    L96:
        boolean r27 = true;
        int r28 = this.zzc[r15];
    L113:
        zzheb.zzF(r28, (List) r12.getObject(r24, r17), r25, r27);
        goto L186
    L97:
        boolean r29 = true;
        int r30 = this.zzc[r15];
    L115:
        zzheb.zzE(r30, (List) r12.getObject(r24, r17), r25, r29);
        goto L186
    L98:
        boolean r31 = true;
        int r32 = this.zzc[r15];
    L117:
        zzheb.zzw(r32, (List) r12.getObject(r24, r17), r25, r31);
        goto L186
    L99:
        boolean r33 = true;
        int r34 = this.zzc[r15];
    L119:
        zzheb.zzJ(r34, (List) r12.getObject(r24, r17), r25, r33);
        goto L186
    L100:
        zzheb.zzt(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L101:
        zzheb.zzx(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L102:
        zzheb.zzy(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L103:
        zzheb.zzB(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L104:
        zzheb.zzK(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L105:
        zzheb.zzC(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L106:
        zzheb.zzz(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L107:
        zzheb.zzv(this.zzc[r15], (List) r12.getObject(r24, r17), r25, true);
        goto L186
    L108:
        r18 = this.zzc[r15];
        r19 = (List) r12.getObject(r24, r17);
        r22 = false;
        goto L109
    L110:
        r23 = false;
        r26 = this.zzc[r15];
        goto L111
    L112:
        r27 = false;
        r28 = this.zzc[r15];
        goto L113
    L114:
        r29 = false;
        r30 = this.zzc[r15];
        goto L115
    L116:
        r31 = false;
        r32 = this.zzc[r15];
        goto L117
    L118:
        r33 = false;
        r34 = this.zzc[r15];
        goto L119
    L120:
        zzheb.zzu(this.zzc[r15], (List) r12.getObject(r24, r17), r25);
        goto L186
    L121:
        zzheb.zzD(this.zzc[r15], (List) r12.getObject(r24, r17), r25, zzx(r15));
        goto L186
    L122:
        zzheb.zzI(this.zzc[r15], (List) r12.getObject(r24, r17), r25);
        goto L186
    L123:
        zzheb.zzt(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L124:
        zzheb.zzx(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L125:
        zzheb.zzy(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L126:
        zzheb.zzB(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L127:
        zzheb.zzK(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L128:
        zzheb.zzC(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L129:
        zzheb.zzz(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L130:
        zzheb.zzv(this.zzc[r15], (List) r12.getObject(r24, r17), r25, false);
        goto L186
    L132:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzq(r14, r12.getObject(r24, r17), zzx(r15));
        goto L186
    L135:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzD(r14, r12.getLong(r24, r17));
        goto L186
    L138:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzB(r14, r12.getInt(r24, r17));
        goto L186
    L141:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzz(r14, r12.getLong(r24, r17));
        goto L186
    L144:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzx(r14, r12.getInt(r24, r17));
        goto L186
    L147:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzi(r14, r12.getInt(r24, r17));
        goto L186
    L150:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzI(r14, r12.getInt(r24, r17));
        goto L186
    L153:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzd(r14, (zzhac) r12.getObject(r24, r17));
        goto L186
    L156:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzv(r14, r12.getObject(r24, r17), zzx(r15));
        goto L186
    L159:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        zzT(r14, r12.getObject(r24, r17), r25);
        goto L186
    L162:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzb(r14, zzhfa.zzz(r24, r17));
        goto L186
    L165:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzk(r14, r12.getInt(r24, r17));
        goto L186
    L168:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzm(r14, r12.getLong(r24, r17));
        goto L186
    L171:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzr(r14, r12.getInt(r24, r17));
        goto L186
    L174:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzK(r14, r12.getLong(r24, r17));
        goto L186
    L177:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzt(r14, r12.getLong(r24, r17));
        goto L186
    L180:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzo(r14, zzhfa.zzc(r24, r17));
        goto L186
    L183:
        r10 = r10;
        r11 = r11;
        if (zzO(r24, r15, r9, r20, r21) == false) goto L186;
        r25.zzf(r14, zzhfa.zzb(r24, r17));
    L186:
        r15 = r15 + 3;
        r3 = r9;
        r2 = r16;
        r10 = r10;
        r11 = r11;
        r4 = r20;
        goto L10
    L35:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzq(r14, r12.getObject(r24, r17), zzx(r15));
        goto L186
    L38:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzD(r14, zzv(r24, r17));
        goto L186
    L41:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzB(r14, zzp(r24, r17));
        goto L186
    L44:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzz(r14, zzv(r24, r17));
        goto L186
    L47:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzx(r14, zzp(r24, r17));
        goto L186
    L50:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzi(r14, zzp(r24, r17));
        goto L186
    L53:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzI(r14, zzp(r24, r17));
        goto L186
    L56:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzd(r14, (zzhac) r12.getObject(r24, r17));
        goto L186
    L59:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzv(r14, r12.getObject(r24, r17), zzx(r15));
        goto L186
    L62:
        if (zzR(r24, r14, r15) == false) goto L186;
        zzT(r14, r12.getObject(r24, r17), r25);
        goto L186
    L65:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzb(r14, zzS(r24, r17));
        goto L186
    L68:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzk(r14, zzp(r24, r17));
        goto L186
    L71:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzm(r14, zzv(r24, r17));
        goto L186
    L74:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzr(r14, zzp(r24, r17));
        goto L186
    L77:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzK(r14, zzv(r24, r17));
        goto L186
    L80:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzt(r14, zzv(r24, r17));
        goto L186
    L83:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzo(r14, zzo(r24, r17));
        goto L186
    L86:
        if (zzR(r24, r14, r15) == false) goto L186;
        r25.zzf(r14, zzn(r24, r17));
        goto L186
    L89:
        if (r12.getObject(r24, r17) == null) goto L186;
        zzhcx r35 = (zzhcx) zzz(r15);
        throw null;
    L17:
        r4 = r12.getInt(r24, r13);
        goto L18
    L19:
        r2 = r2;
        goto L20
    L21:
        r20 = r4;
        r16 = r2;
        r21 = 0;
        goto L22
    L187:
        Iterator r110 = r10;
    L188:
        if (r2 == null) goto L193;
        this.zzo.zzi(r25, r2);
        if (r110.hasNext() == true) goto L191;
        r2 = null;
        goto L188
    L191:
        r2 = (Map.Entry) r110.next();
        goto L188
    L193:
        zzheq r36 = this.zzn;
        r36.zzq(r36.zzd(r24), r25);
        return;
    L7:
        r2 = null;
        r10 = null;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzk(Object r8, Object r9) {
        int r1 = 0;
    L4:
        if (r1 >= this.zzc.length) goto L109;
        int r2 = zzu(r1);
        long r4 = r2 & 1048575;
        switch(zzt(r2)) {
            case 0: goto L102;
            case 1: goto L97;
            case 2: goto L92;
            case 3: goto L87;
            case 4: goto L82;
            case 5: goto L77;
            case 6: goto L72;
            case 7: goto L67;
            case 8: goto L62;
            case 9: goto L57;
            case 10: goto L52;
            case 11: goto L47;
            case 12: goto L42;
            case 13: goto L37;
            case 14: goto L32;
            case 15: goto L27;
            case 16: goto L22;
            case 17: goto L17;
            case 18: goto L14;
            case 19: goto L14;
            case 20: goto L14;
            case 21: goto L14;
            case 22: goto L14;
            case 23: goto L14;
            case 24: goto L14;
            case 25: goto L14;
            case 26: goto L14;
            case 27: goto L14;
            case 28: goto L14;
            case 29: goto L14;
            case 30: goto L14;
            case 31: goto L14;
            case 32: goto L14;
            case 33: goto L14;
            case 34: goto L14;
            case 35: goto L14;
            case 36: goto L14;
            case 37: goto L14;
            case 38: goto L14;
            case 39: goto L14;
            case 40: goto L14;
            case 41: goto L14;
            case 42: goto L14;
            case 43: goto L14;
            case 44: goto L14;
            case 45: goto L14;
            case 46: goto L14;
            case 47: goto L14;
            case 48: goto L14;
            case 49: goto L14;
            case 50: goto L14;
            case 51: goto L8;
            case 52: goto L8;
            case 53: goto L8;
            case 54: goto L8;
            case 55: goto L8;
            case 56: goto L8;
            case 57: goto L8;
            case 58: goto L8;
            case 59: goto L8;
            case 60: goto L8;
            case 61: goto L8;
            case 62: goto L8;
            case 63: goto L8;
            case 64: goto L8;
            case 65: goto L8;
            case 66: goto L8;
            case 67: goto L8;
            case 68: goto L8;
            default: goto L107;
        };
    L8:
        long r3 = zzr(r1) & 1048575;
        if (zzhfa.zzd(r8, r3) != zzhfa.zzd(r9, r3)) goto L106;
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == true) goto L107;
    L106:
        return false;
    L14:
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == true) goto L107;
    L17:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == false) goto L106;
    L22:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzf(r8, r4) != zzhfa.zzf(r9, r4)) goto L106;
    L27:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L32:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzf(r8, r4) != zzhfa.zzf(r9, r4)) goto L106;
    L37:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L42:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L47:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L52:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == false) goto L106;
    L57:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == false) goto L106;
    L62:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzheb.zzL(zzhfa.zzh(r8, r4), zzhfa.zzh(r9, r4)) == false) goto L106;
    L67:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzz(r8, r4) != zzhfa.zzz(r9, r4)) goto L106;
    L72:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L77:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzf(r8, r4) != zzhfa.zzf(r9, r4)) goto L106;
    L82:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzd(r8, r4) != zzhfa.zzd(r9, r4)) goto L106;
    L87:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzf(r8, r4) != zzhfa.zzf(r9, r4)) goto L106;
    L92:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (zzhfa.zzf(r8, r4) != zzhfa.zzf(r9, r4)) goto L106;
    L97:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (Float.floatToIntBits(zzhfa.zzc(r8, r4)) != Float.floatToIntBits(zzhfa.zzc(r9, r4))) goto L106;
    L102:
        if (zzL(r8, r9, r1) == false) goto L106;
        if (Double.doubleToLongBits(zzhfa.zzb(r8, r4)) != Double.doubleToLongBits(zzhfa.zzb(r9, r4))) goto L106;
    L107:
        r1 = r1 + 3;
        goto L4
    L109:
        if (this.zzn.zzd(r8).equals(this.zzn.zzd(r9)) == true) goto L112;
        return false;
    L112:
        if (this.zzh == true) goto L114;
        return true;
    L114:
        return this.zzo.zzb(r8).equals(this.zzo.zzb(r9));
    }

    @Override // com.google.android.gms.internal.ads.zzhdz
    public final boolean zzl(Object r18) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzk) goto L58;
        int[] r2 = this.zzj;
        int[] r4 = this.zzc;
        int r11 = r2[r10];
        int r12 = r4[r11];
        int r13 = zzu(r11);
        int r3 = this.zzc[r11 + 2];
        int r5 = r3 & 1048575;
        int r14 = 1 << (r3 >>> 20);
        if (r5 == r0) goto L10;
        if (r5 == 1048575) goto L9;
        r1 = zzb.getInt(r18, r5);
    L9:
        int r16 = r1;
        int r15 = r5;
    L12:
        if ((268435456 & r13) != 0) goto L14;
    L17:
        int r6 = zzt(r13);
        if (r6 == 9) goto L52;
        if (r6 == 17) goto L52;
        if (r6 != 27) goto L24;
    L42:
        List r7 = (List) zzhfa.zzh(r18, r13 & 1048575);
        if (r7.isEmpty() == true) goto L56;
        zzhdz r8 = zzx(r11);
        int r9 = 0;
    L46:
        if (r9 >= r7.size()) goto L56;
        if (r8.zzl(r7.get(r9)) == false) goto L49;
        r9 = r9 + 1;
        goto L46
    L49:
        return false;
    L56:
        r10 = r10 + 1;
        r0 = r15;
        r1 = r16;
        goto L4
    L24:
        if (r6 == 60) goto L38;
        if (r6 == 68) goto L38;
        if (r6 == 49) goto L42;
        if (r6 != 50) goto L56;
        if (((zzhcy) zzhfa.zzh(r18, r13 & 1048575)).isEmpty() == true) goto L56;
        zzhcx r17 = (zzhcx) zzz(r11);
        throw null;
    L38:
        if (zzR(r18, r12, r11) == false) goto L56;
        if (zzP(r18, r13, zzx(r11)) == true) goto L56;
        return false;
    L52:
        if (zzO(r18, r11, r15, r16, r14) == false) goto L56;
        if (zzP(r18, r13, zzx(r11)) == true) goto L56;
        return false;
    L14:
        if (zzO(r18, r11, r15, r16, r14) == true) goto L17;
        return false;
    L10:
        r15 = r0;
        r16 = r1;
        goto L12
    L58:
        if (this.zzh == true) goto L60;
    L62:
        return true;
    L60:
        if (this.zzo.zzb(r18).zzl() == true) goto L62;
        return false;
    }
}
