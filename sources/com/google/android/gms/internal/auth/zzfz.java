package com.google.android.gms.internal.auth;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzfz<T> implements zzgh<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfw zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfk zzl;
    private final zzgy zzm;
    private final zzel zzn;
    private final zzgb zzo;
    private final zzfr zzp;

    static {
        zza = new int[0];
        zzb = zzhi.zzg();
    }

    private zzfz(int[] r3, Object[] r4, int r5, int r6, zzfw r7, boolean r8, boolean r9, int[] r10, int r11, int r12, zzgb r13, zzfk r14, zzgy r15, zzel r16, zzfr r17, byte[] r18) {
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzh = r8;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = r12;
        this.zzo = r13;
        this.zzl = r14;
        this.zzm = r15;
        this.zzn = r16;
        this.zzg = r7;
        this.zzp = r17;
    }

    private static Field zzA(Class r5, String r6) {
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

    private final void zzB(Object r4, Object r5, int r6) {
        long r0 = zzv(r6) & 1048575;
        if (zzG(r5, r6) == true) goto L5;
        return;
    L5:
        Object r2 = zzhi.zzf(r4, r0);
        Object r7 = zzhi.zzf(r5, r0);
        if (r2 == null) goto L12;
        if (r7 == null) goto L12;
        r7 = zzez.zzg(r2, r7);
    L10:
        zzhi.zzp(r4, r0, r7);
        zzD(r4, r6);
        return;
    L12:
        if (r7 != null) goto L10;
    }

    private final void zzC(Object r5, Object r6, int r7) {
        int r0 = zzv(r7);
        int r1 = this.zzc[r7];
        long r2 = r0 & 1048575;
        if (zzJ(r6, r1, r7) == true) goto L6;
        return;
    L6:
        if (zzJ(r5, r1, r7) == false) goto L8;
        Object r3 = zzhi.zzf(r5, r2);
    L9:
        Object r8 = zzhi.zzf(r6, r2);
        if (r3 == null) goto L16;
        if (r8 == null) goto L16;
        r8 = zzez.zzg(r3, r8);
    L14:
        zzhi.zzp(r5, r2, r8);
        zzE(r5, r1, r7);
        return;
    L16:
        if (r8 != null) goto L14;
        return;
    L8:
        r3 = null;
        goto L9
    }

    private final void zzD(Object r6, int r7) {
        int r8 = zzs(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        zzhi.zzn(r6, r0, (1 << (r8 >>> 20)) | zzhi.zzc(r6, r0));
    }

    private final void zzE(Object r3, int r4, int r5) {
        zzhi.zzn(r3, zzs(r5) & 1048575, r4);
    }

    private final boolean zzF(Object r1, Object r2, int r3) {
        if (zzG(r1, r3) != zzG(r2, r3)) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean zzG(Object r10, int r11) {
        int r0 = zzs(r11);
        long r2 = r0 & 1048575;
        if (r2 != 1048575) goto L89;
        int r12 = zzv(r11);
        long r1 = r12 & 1048575;
        switch(zzu(r12)) {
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
        Object r13 = zzhi.zzf(r10, r1);
        if ((r13 instanceof String) == false) goto L51;
        if (((String) r13).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r13 instanceof zzee) == false) goto L57;
        if (zzee.zzb.equals(r13) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzhi.zzf(r10, r1) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzhi.zzd(r10, r1) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzhi.zzc(r10, r1) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzhi.zzd(r10, r1) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzhi.zzc(r10, r1) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzhi.zzc(r10, r1) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzhi.zzc(r10, r1) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzee.zzb.equals(zzhi.zzf(r10, r1)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzhi.zzf(r10, r1) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzhi.zzt(r10, r1);
    L61:
        if (zzhi.zzc(r10, r1) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzhi.zzd(r10, r1) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzhi.zzc(r10, r1) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzhi.zzd(r10, r1) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzhi.zzd(r10, r1) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzhi.zzb(r10, r1)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzhi.zza(r10, r1)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzhi.zzc(r10, r2) & (1 << (r0 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzH(Object r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return zzG(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzI(Object r2, int r3, zzgh r4) {
        return r4.zzi(zzhi.zzf(r2, r3 & 1048575));
    }

    private final boolean zzJ(Object r3, int r4, int r5) {
        if (zzhi.zzc(r3, zzs(r5) & 1048575) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    static zzgz zzc(Object r2) {
        zzeu r3 = (zzeu) r2;
        zzgz r0 = r3.zzc;
        if (r0 != zzgz.zza()) goto L6;
        zzgz r1 = zzgz.zzc();
        r3.zzc = r1;
        return r1;
    L6:
        return r0;
    }

    static zzfz zzj(Class r6, zzft r7, zzgb r8, zzfk r9, zzgy r10, zzel r11, zzfr r12) {
        if ((r7 instanceof zzgg) == true) goto L5;
        zzgv r13 = (zzgv) r7;
        throw null;
    L5:
        return zzk((zzgg) r7, r8, r9, r10, r11, r12);
    }

    static zzfz zzk(zzgg r34, zzgb r35, zzfk r36, zzgy r37, zzel r38, zzfr r39) {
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
        r50 = zzA(r1, (String) r49);
        r113[r48] = r50;
        goto L129
    L124:
        r123 = zzA(r1, (String) r122);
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
        Field r60 = zzA(r1, (String) r113[r111]);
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
        r128 = zzA(r1, (String) r127);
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
        return new zzfz(r20, r114, r16, r19, r34.zza(), r10, false, r14, r223, r21, r35, r36, r37, r38, r39, null);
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

    private static int zzl(Object r0, long r1) {
        return ((Integer) zzhi.zzf(r0, r1)).intValue();
    }

    private final int zzm(Object r1, byte[] r2, int r3, int r4, int r5, long r6, zzds r8) throws IOException {
        Unsafe r7 = zzb;
        Object r9 = zzz(r5);
        Object r10 = r7.getObject(r1, r6);
        if (((zzfq) r10).zze() == true) goto L6;
        zzfq r11 = zzfq.zza().zzb();
        zzfr.zza(r11, r10);
        r7.putObject(r1, r6, r11);
    L6:
        zzfp r12 = (zzfp) r9;
        throw null;
    }

    private final int zzn(Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, zzds r29) throws IOException {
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
        int r2 = zzdt.zzm(r18, r19, r29);
        long r3 = zzei.zzc(r29.zzb);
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
        r2 = zzdt.zzj(r18, r19, r29);
        int r5 = zzei.zzb(r29.zza);
    L24:
        r4 = Integer.valueOf(r5);
        goto L19
    L114:
        return r19;
    L25:
        if (r23 != 0) goto L108;
        int r6 = zzdt.zzj(r18, r19, r29);
        int r7 = r29.zza;
        zzex r8 = zzx(r28);
        if (r8 != null) goto L29;
    L32:
        r12.putObject(r17, r26, Integer.valueOf(r7));
        r12.putInt(r17, r13, r22);
    L106:
        return r6;
    L29:
        if (r8.zza() == true) goto L32;
        zzc(r17).zzf(r21, Long.valueOf(r7));
        goto L106
    L108:
        return r19;
    L34:
        if (r23 != 2) goto L115;
        r2 = zzdt.zza(r18, r19, r29);
        r4 = r29.zzc;
        goto L19
    L115:
        return r19;
    L37:
        if (r23 != 2) goto L109;
        int r9 = zzdt.zzd(zzy(r28), r18, r19, r20, r29);
        if (r12.getInt(r17, r13) != r22) goto L41;
        Object r15 = r12.getObject(r17, r26);
    L42:
        Object r10 = r29.zzc;
        if (r15 == null) goto L50;
        r10 = zzez.zzg(r15, r10);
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
        r9 = zzdt.zzj(r18, r19, r29);
        int r11 = r29.zza;
        if (r11 != 0) goto L52;
        r10 = "";
        goto L50
    L52:
        if ((r24 & 536870912) != 0) goto L54;
    L58:
        r12.putObject(r17, r26, new String(r18, r9, r11, zzez.zzb));
        r9 = r9 + r11;
        goto L59
    L54:
        if (zzhm.zzd(r18, r9, r9 + r11) == true) goto L58;
        throw zzfa.zzb();
    L110:
        return r19;
    L60:
        if (r23 != 0) goto L111;
        r2 = zzdt.zzm(r18, r19, r29);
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
        r12.putObject(r17, r26, Integer.valueOf(zzdt.zzb(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L116:
        return r19;
    L75:
        if (r23 != 0) goto L118;
        r2 = zzdt.zzj(r18, r19, r29);
        r5 = r29.zza;
        goto L24
    L118:
        return r19;
    L78:
        if (r23 != 0) goto L119;
        r2 = zzdt.zzm(r18, r19, r29);
        r3 = r29.zzb;
        goto L18
    L119:
        return r19;
    L81:
        if (r23 != 5) goto L120;
        r12.putObject(r17, r26, Float.valueOf(Float.intBitsToFloat(zzdt.zzb(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 4;
    L120:
        return r19;
    L6:
        if (r23 != 3) goto L91;
        r9 = zzdt.zzc(zzy(r28), r18, r19, r20, (r21 & (-8)) | 4, r29);
        if (r12.getInt(r17, r13) != r22) goto L10;
        Object r110 = r12.getObject(r17, r26);
    L11:
        r10 = r29.zzc;
        if (r110 == null) goto L50;
        r10 = zzez.zzg(r110, r10);
        goto L50
    L10:
        r110 = null;
        goto L11
    L91:
        return r19;
    L71:
        if (r23 != 1) goto L117;
        r12.putObject(r17, r26, Long.valueOf(zzdt.zzn(r18, r19)));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L117:
        return r19;
    L86:
        if (r23 != 1) goto L121;
        r12.putObject(r17, r26, Double.valueOf(Double.longBitsToDouble(zzdt.zzn(r18, r19))));
        r12.putInt(r17, r13, r22);
        return r19 + 8;
    L121:
        return r19;
    L112:
        return r19;
    }

    private final int zzo(Object r31, byte[] r32, int r33, int r34, zzds r35) throws IOException {
        zzfz<T> this = this;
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
        int r5 = zzdt.zzk(r4, r32, r3, r35);
        int r17 = r35.zza;
    L8:
        int r11 = r17 >>> 3;
        int r12 = r17 & 7;
        if (r11 <= r1) goto L11;
        int r13 = this.zzr(r11, r2 / 3);
    L12:
        int r14 = r13;
        if (r14 != r10) goto L15;
        int r15 = r5;
        int r20 = r11;
        Unsafe r28 = r9;
        int r23 = 0;
    L117:
        r0 = zzdt.zzi(r17, r32, r15, r34, zzc(r31), r35);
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
        int r19 = zzu(r18);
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
        int r113 = zzdt.zzm(r32, r5, r35);
        r111 = r7;
        r20 = r11;
        r29.putLong(r31, r21, zzei.zzc(r35.zzb));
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
        r0 = zzdt.zzj(r32, r5, r35);
        int r37 = zzei.zzb(r35.zza);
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
        r0 = zzdt.zzj(r32, r5, r35);
    L72:
        r37 = r35.zza;
        goto L73
    L38:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 2) goto L68;
        r0 = zzdt.zza(r32, r5, r35);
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
        r0 = zzdt.zzd(this.zzy(r112), r32, r5, r34, r35);
        Object r39 = r36.getObject(r31, r21);
        if (r39 != null) goto L48;
        r38 = r35.zzc;
        goto L42
    L48:
        r38 = zzez.zzg(r39, r35.zzc);
        goto L42
    L49:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 2) goto L68;
        if ((r18 & 536870912) != 0) goto L54;
        r0 = zzdt.zzg(r32, r5, r35);
        goto L41
    L54:
        r0 = zzdt.zzh(r32, r5, r35);
        goto L41
    L55:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L68;
        r0 = zzdt.zzm(r32, r5, r35);
        if (r35.zzb == 0) goto L60;
        boolean r40 = true;
    L61:
        zzhi.zzk(r31, r21, r40);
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
        r36.putInt(r31, r21, zzdt.zzb(r32, r5));
        r0 = r5 + 4;
        goto L83
    L65:
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 1) goto L68;
        r36.putLong(r31, r21, zzdt.zzn(r32, r5));
        r0 = r5 + 8;
        goto L83
    L69:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L85;
        r0 = zzdt.zzj(r32, r30, r35);
        goto L72
    L74:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 0) goto L85;
        int r114 = zzdt.zzm(r32, r30, r35);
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
        zzhi.zzm(r31, r21, Float.intBitsToFloat(zzdt.zzb(r32, r30)));
        r0 = r30 + 4;
        goto L83
    L80:
        r30 = r5;
        r111 = r7;
        r112 = r14;
        r20 = r11;
        r36 = r29;
        if (r12 != 1) goto L85;
        zzhi.zzl(r31, r21, Double.longBitsToDouble(zzdt.zzn(r32, r30)));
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
        r0 = zzp(r31, r32, r41, r34, r17, r20, r12, r23, r18, r19, r21, r35);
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
        r0 = zzn(r31, r32, r116, r34, r17, r20, r12, r18, r19, r21, r23, r35);
        if (r0 == r116) goto L104;
    L108:
        if (r12 != 2) goto L112;
        r0 = zzm(r31, r32, r116, r34, r23, r21, r35);
        if (r0 == r116) goto L104;
    L112:
        r15 = r116;
        goto L113
    L89:
        if (r12 != 2) goto L98;
        zzey r42 = (zzey) r110.getObject(r31, r21);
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
        r0 = zzdt.zze(this.zzy(r14), r17, r32, r41, r34, r42, r35);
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
        r13 = this.zzq(r11);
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
        throw zzfa.zzd();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01b4 -> B:94:0x0193). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x01f8 -> B:112:0x01cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x026f -> B:151:0x0256). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0149 -> B:63:0x0124). Please report as a decompilation issue!!! */
    private final int zzp(Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, zzds r29) throws IOException {
        int r4 = r18;
        Unsafe r11 = zzb;
        zzey r12 = (zzey) r11.getObject(r16, r27);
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
        zzfl r15 = (zzfl) r12;
        int r1 = zzdt.zzj(r17, r4, r29);
        int r2 = r29.zza + r1;
    L17:
        if (r1 >= r2) goto L19;
        r1 = zzdt.zzm(r17, r1, r29);
        r15.zze(zzei.zzc(r29.zzb));
        goto L17
    L19:
        if (r1 != r2) goto L22;
        return r1;
    L22:
        throw zzfa.zzf();
    L23:
        if (r22 != 0) goto L258;
        zzfl r110 = (zzfl) r12;
    L25:
        int r3 = zzdt.zzm(r17, r4, r29);
        r110.zze(zzei.zzc(r29.zzb));
        if (r3 >= r19) goto L29;
        r4 = zzdt.zzj(r17, r3, r29);
        if (r20 == r29.zza) goto L25;
    L29:
        return r3;
    L258:
        return r4;
    L30:
        if (r22 != 2) goto L38;
        zzev r111 = (zzev) r12;
        int r5 = zzdt.zzj(r17, r4, r29);
        int r6 = r29.zza + r5;
    L32:
        if (r5 >= r6) goto L34;
        r5 = zzdt.zzj(r17, r5, r29);
        r111.zze(zzei.zzb(r29.zza));
        goto L32
    L34:
        if (r5 != r6) goto L37;
        return r5;
    L37:
        throw zzfa.zzf();
    L38:
        if (r22 != 0) goto L258;
        zzev r112 = (zzev) r12;
    L40:
        int r7 = zzdt.zzj(r17, r4, r29);
        r112.zze(zzei.zzb(r29.zza));
        if (r7 >= r19) goto L44;
        r4 = zzdt.zzj(r17, r7, r29);
        if (r20 == r29.zza) goto L40;
    L44:
        return r7;
    L45:
        if (r22 != 2) goto L47;
        int r8 = zzdt.zzf(r17, r4, r12, r29);
    L49:
        zzeu r9 = (zzeu) r16;
        zzgz r10 = r9.zzc;
        if (r10 != zzgz.zza()) goto L52;
        r10 = null;
    L52:
        Object r25 = zzgj.zzd(r21, r12, zzx(r23), r10, this.zzm);
        if (r25 == null) goto L313;
        r9.zzc = (zzgz) r25;
        return r8;
    L313:
        return r8;
    L47:
        if (r22 != 0) goto L258;
        r8 = zzdt.zzl(r20, r17, r18, r19, r12, r29);
        goto L49
    L57:
        if (r22 != 2) goto L258;
        int r28 = zzdt.zzj(r17, r4, r29);
        int r30 = r29.zza;
        if (r30 < 0) goto L83;
        if (r30 > (r17.length - r28)) goto L81;
        if (r30 != 0) goto L64;
    L63:
        r12.add(zzee.zzb);
    L65:
        if (r28 >= r19) goto L79;
        int r31 = zzdt.zzj(r17, r28, r29);
        if (r20 != r29.zza) goto L79;
        r28 = zzdt.zzj(r17, r31, r29);
        int r32 = r29.zza;
        if (r32 < 0) goto L78;
        if (r32 > (r17.length - r28)) goto L76;
        if (r32 == 0) goto L63;
    L64:
        r12.add(zzee.zzk(r17, r28, r32));
        r28 = r28 + r32;
        goto L65
    L76:
        throw zzfa.zzf();
    L78:
        throw zzfa.zzc();
    L79:
        return r28;
    L259:
        r12.add(zzee.zzk(r17, r28, r30));
        r28 = r28 + r30;
        goto L65
    L81:
        throw zzfa.zzf();
    L83:
        throw zzfa.zzc();
    L84:
        if (r22 != 2) goto L258;
        return zzdt.zze(zzy(r23), r20, r17, r18, r19, r12, r29);
    L88:
        if (r22 != 2) goto L258;
        long r33 = r24 & 536870912;
        r4 = zzdt.zzj(r17, r4, r29);
        if (r33 != 0) goto L109;
        int r34 = r29.zza;
        if (r34 < 0) goto L108;
        if (r34 != 0) goto L260;
    L94:
        r12.add("");
    L97:
        if (r4 >= r19) goto L258;
        int r35 = zzdt.zzj(r17, r4, r29);
        if (r20 != r29.zza) goto L258;
        r4 = zzdt.zzj(r17, r35, r29);
        int r36 = r29.zza;
        if (r36 < 0) goto L106;
        if (r36 == 0) goto L94;
        r12.add(new String(r17, r4, r36, zzez.zzb));
        r4 = r4 + r36;
        goto L97
    L106:
        throw zzfa.zzc();
    L260:
        r12.add(new String(r17, r4, r34, zzez.zzb));
        r4 = r4 + r34;
        goto L97
    L108:
        throw zzfa.zzc();
    L109:
        int r37 = r29.zza;
        if (r37 < 0) goto L134;
        if (r37 != 0) goto L113;
    L112:
        r12.add("");
    L117:
        if (r4 >= r19) goto L258;
        int r38 = zzdt.zzj(r17, r4, r29);
        if (r20 != r29.zza) goto L258;
        r4 = zzdt.zzj(r17, r38, r29);
        int r39 = r29.zza;
        if (r39 < 0) goto L130;
        if (r39 == 0) goto L112;
        int r40 = r4 + r39;
        if (zzhm.zzd(r17, r4, r40) == false) goto L128;
        r12.add(new String(r17, r4, r39, zzez.zzb));
        r4 = r40;
        goto L117
    L128:
        throw zzfa.zzb();
    L130:
        throw zzfa.zzc();
    L113:
        int r41 = r4 + r37;
        if (zzhm.zzd(r17, r4, r41) == false) goto L132;
        r12.add(new String(r17, r4, r37, zzez.zzb));
        r4 = r41;
        goto L117
    L132:
        throw zzfa.zzb();
    L134:
        throw zzfa.zzc();
    L162:
        if (r22 != 2) goto L170;
        zzev r113 = (zzev) r12;
        int r42 = zzdt.zzj(r17, r4, r29);
        int r43 = r29.zza + r42;
    L164:
        if (r42 >= r43) goto L166;
        r113.zze(zzdt.zzb(r17, r42));
        r42 = r42 + 4;
        goto L164
    L166:
        if (r42 != r43) goto L169;
        return r42;
    L169:
        throw zzfa.zzf();
    L170:
        if (r22 != 5) goto L258;
        zzev r114 = (zzev) r12;
        int r44 = zzdt.zzb(r17, r18);
    L172:
        r114.zze(r44);
        int r45 = r4 + 4;
        if (r45 >= r19) goto L178;
        r4 = zzdt.zzj(r17, r45, r29);
        if (r20 != r29.zza) goto L178;
        r44 = zzdt.zzb(r17, r4);
    L178:
        return r45;
    L179:
        if (r22 != 2) goto L187;
        zzfl r115 = (zzfl) r12;
        int r46 = zzdt.zzj(r17, r4, r29);
        int r47 = r29.zza + r46;
    L181:
        if (r46 >= r47) goto L183;
        r115.zze(zzdt.zzn(r17, r46));
        r46 = r46 + 8;
        goto L181
    L183:
        if (r46 != r47) goto L186;
        return r46;
    L186:
        throw zzfa.zzf();
    L187:
        if (r22 != 1) goto L258;
        zzfl r116 = (zzfl) r12;
        long r48 = zzdt.zzn(r17, r18);
    L189:
        r116.zze(r48);
        int r49 = r4 + 8;
        if (r49 >= r19) goto L195;
        r4 = zzdt.zzj(r17, r49, r29);
        if (r20 != r29.zza) goto L195;
        r48 = zzdt.zzn(r17, r4);
    L195:
        return r49;
    L196:
        if (r22 == 2) goto L314;
        if (r22 != 0) goto L258;
        return zzdt.zzl(r20, r17, r18, r19, r12, r29);
    L314:
        return zzdt.zzf(r17, r4, r12, r29);
    L202:
        if (r22 != 2) goto L210;
        zzfl r117 = (zzfl) r12;
        int r50 = zzdt.zzj(r17, r4, r29);
        int r51 = r29.zza + r50;
    L204:
        if (r50 >= r51) goto L206;
        r50 = zzdt.zzm(r17, r50, r29);
        r117.zze(r29.zzb);
        goto L204
    L206:
        if (r50 != r51) goto L209;
        return r50;
    L209:
        throw zzfa.zzf();
    L210:
        if (r22 != 0) goto L258;
        zzfl r118 = (zzfl) r12;
    L212:
        int r52 = zzdt.zzm(r17, r4, r29);
        r118.zze(r29.zzb);
        if (r52 >= r19) goto L216;
        r4 = zzdt.zzj(r17, r52, r29);
        if (r20 == r29.zza) goto L212;
    L216:
        return r52;
    L217:
        if (r22 != 2) goto L225;
        zzeq r119 = (zzeq) r12;
        int r53 = zzdt.zzj(r17, r4, r29);
        int r54 = r29.zza + r53;
    L219:
        if (r53 >= r54) goto L221;
        r119.zze(Float.intBitsToFloat(zzdt.zzb(r17, r53)));
        r53 = r53 + 4;
        goto L219
    L221:
        if (r53 != r54) goto L224;
        return r53;
    L224:
        throw zzfa.zzf();
    L225:
        if (r22 != 5) goto L258;
        zzeq r120 = (zzeq) r12;
        int r55 = zzdt.zzb(r17, r18);
    L227:
        r120.zze(Float.intBitsToFloat(r55));
        int r56 = r4 + 4;
        if (r56 >= r19) goto L233;
        r4 = zzdt.zzj(r17, r56, r29);
        if (r20 != r29.zza) goto L233;
        r55 = zzdt.zzb(r17, r4);
    L233:
        return r56;
    L234:
        if (r22 != 2) goto L242;
        zzej r121 = (zzej) r12;
        int r57 = zzdt.zzj(r17, r4, r29);
        int r58 = r29.zza + r57;
    L236:
        if (r57 >= r58) goto L238;
        r121.zze(Double.longBitsToDouble(zzdt.zzn(r17, r57)));
        r57 = r57 + 8;
        goto L236
    L238:
        if (r57 != r58) goto L241;
        return r57;
    L241:
        throw zzfa.zzf();
    L242:
        if (r22 != 1) goto L258;
        zzej r122 = (zzej) r12;
        long r59 = zzdt.zzn(r17, r18);
    L244:
        r122.zze(Double.longBitsToDouble(r59));
        int r60 = r4 + 8;
        if (r60 >= r19) goto L250;
        r4 = zzdt.zzj(r17, r60, r29);
        if (r20 != r29.zza) goto L250;
        r59 = zzdt.zzn(r17, r4);
    L250:
        return r60;
    L12:
        if (r22 != 3) goto L258;
        zzgh r61 = zzy(r23);
        int r62 = (r20 & (-8)) | 4;
        int r63 = zzdt.zzc(r61, r17, r18, r19, r62, r29);
    L14:
        r12.add(r29.zzc);
        if (r63 >= r19) goto L256;
        int r64 = zzdt.zzj(r17, r63, r29);
        if (r20 != r29.zza) goto L256;
        r63 = zzdt.zzc(r61, r17, r64, r19, r62, r29);
    L256:
        return r63;
    L136:
        if (r22 != 2) goto L148;
        zzdu r123 = (zzdu) r12;
        r8 = zzdt.zzj(r17, r4, r29);
        int r65 = r29.zza + r8;
    L138:
        if (r8 >= r65) goto L144;
        r8 = zzdt.zzm(r17, r8, r29);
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
        throw zzfa.zzf();
    L148:
        if (r22 != 0) goto L258;
        zzdu r124 = (zzdu) r12;
        int r67 = zzdt.zzm(r17, r4, r29);
        if (r29.zzb == 0) goto L152;
    L151:
        boolean r68 = true;
    L153:
        r124.zze(r68);
        if (r67 >= r19) goto L161;
        int r69 = zzdt.zzj(r17, r67, r29);
        if (r20 != r29.zza) goto L161;
        r67 = zzdt.zzm(r17, r69, r29);
        if (r29.zzb != 0) goto L151;
    L152:
        r68 = false;
    L161:
        return r67;
    L262:
        r68 = false;
        goto L153
    }

    private final int zzq(int r2) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzt(r2, 0);
    }

    private final int zzr(int r2, int r3) {
        if (r2 >= this.zze) goto L5;
        return -1;
    L5:
        if (r2 <= this.zzf) goto L7;
        return -1;
    L7:
        return zzt(r2, r3);
    }

    private final int zzs(int r2) {
        return this.zzc[r2 + 2];
    }

    private final int zzt(int r6, int r7) {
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

    private static int zzu(int r0) {
        return (r0 >>> 20) & 255;
    }

    private final int zzv(int r2) {
        return this.zzc[r2 + 1];
    }

    private static long zzw(Object r0, long r1) {
        return ((Long) zzhi.zzf(r0, r1)).longValue();
    }

    private final zzex zzx(int r2) {
        int r3 = r2 / 3;
        return (zzex) this.zzd[(r3 + r3) + 1];
    }

    private final zzgh zzy(int r4) {
        int r5 = r4 / 3;
        int r6 = r5 + r5;
        zzgh r0 = (zzgh) this.zzd[r6];
        if (r0 == null) goto L5;
        return r0;
    L5:
        zzgh r1 = zzge.zza().zzb((Class) this.zzd[r6 + 1]);
        this.zzd[r6] = r1;
        return r1;
    }

    private final Object zzz(int r2) {
        int r3 = r2 / 3;
        return this.zzd[r3 + r3];
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object r9) {
        int r0 = this.zzc.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L82;
        int r3 = zzv(r1);
        int r4 = this.zzc[r1];
        long r5 = 1048575 & r3;
        int r7 = 37;
        switch(zzu(r3)) {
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
        Object r6 = zzhi.zzf(r9, r5);
        if (r6 != null) goto L67;
    L68:
        r2 = (r2 * 53) + r7;
    L67:
        r7 = r6.hashCode();
    L64:
        int r8 = r2 * 53;
        int r10 = zzhi.zzf(r9, r5).hashCode();
    L79:
        r2 = r8 + r10;
        goto L80
    L65:
        r6 = zzhi.zzf(r9, r5);
        if (r6 == null) goto L68;
    L69:
        r8 = r2 * 53;
        r10 = ((String) zzhi.zzf(r9, r5)).hashCode();
        goto L79
    L70:
        r8 = r2 * 53;
        boolean r11 = zzhi.zzt(r9, r5);
    L71:
        r10 = zzez.zza(r11);
        goto L79
    L72:
        r8 = r2 * 53;
        r10 = zzhi.zzc(r9, r5);
        goto L79
    L73:
        r8 = r2 * 53;
        long r12 = zzhi.zzd(r9, r5);
    L78:
        r10 = zzez.zzc(r12);
        goto L79
    L74:
        r8 = r2 * 53;
        float r13 = zzhi.zzb(r9, r5);
    L75:
        r10 = Float.floatToIntBits(r13);
        goto L79
    L76:
        r8 = r2 * 53;
        double r14 = zzhi.zza(r9, r5);
    L77:
        r12 = Double.doubleToLongBits(r14);
        goto L78
    L8:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L11:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L54:
        r8 = r2 * 53;
        r12 = zzw(r9, r5);
        goto L78
    L14:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L48:
        r8 = r2 * 53;
        r10 = zzl(r9, r5);
        goto L79
    L17:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L20:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L23:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L26:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L29:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L32:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L35:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L38:
        if (zzJ(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r11 = ((Boolean) zzhi.zzf(r9, r5)).booleanValue();
        goto L71
    L41:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L44:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L47:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L50:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L53:
        if (zzJ(r9, r4, r1) == false) goto L80;
    L56:
        if (zzJ(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r13 = ((Float) zzhi.zzf(r9, r5)).floatValue();
        goto L75
    L59:
        if (zzJ(r9, r4, r1) == false) goto L80;
        r8 = r2 * 53;
        r14 = ((Double) zzhi.zzf(r9, r5)).doubleValue();
    L80:
        r1 = r1 + 3;
        goto L3
    L82:
        return (r2 * 53) + this.zzm.zza(r9).hashCode();
    }

    final int zzb(Object r29, byte[] r30, int r31, int r32, int r33, zzds r34) throws IOException {
        zzfz<T> this = this;
        r29 = r29;
        r30 = r30;
        r32 = r32;
        int r11 = r33;
        r34 = r34;
        Unsafe r10 = zzb;
        int r0 = r31;
        int r1 = 0;
        int r2 = -1;
        int r3 = 0;
        int r5 = 0;
        int r6 = 1048575;
    L3:
        if (r0 >= r32) goto L140;
        int r4 = r0 + 1;
        byte r7 = r30[r0];
        if (r7 >= 0) goto L7;
        int r8 = zzdt.zzk(r7, r30, r4, r34);
        int r9 = r34.zza;
        r4 = r8;
    L8:
        int r12 = r9 >>> 3;
        int r13 = r9 & 7;
        if (r12 <= r2) goto L11;
        int r14 = this.zzr(r12, r3 / 3);
    L13:
        if (r14 == (-1)) goto L14;
        int[] r15 = this.zzc;
        int r16 = r15[r14 + 1];
        int r17 = zzu(r16);
        int r19 = r12;
        int r20 = r4;
        long r18 = r16 & 1048575;
        if (r17 <= 17) goto L17;
        int r110 = r9;
        int r21 = r14;
        if (r17 != 27) goto L116;
        if (r13 != 2) goto L115;
        zzey r22 = (zzey) r10.getObject(r29, r18);
        if (r22.zzc() == true) goto L114;
        int r23 = r22.size();
        if (r23 != 0) goto L112;
        int r24 = 10;
    L113:
        r22 = r22.zzd(r24);
        r10.putObject(r29, r18, r22);
        goto L114
    L112:
        r24 = r23 + r23;
    L114:
        r1 = r110;
        r0 = zzdt.zze(this.zzy(r21), r1, r30, r20, r32, r22, r34);
        r30 = r30;
        r32 = r32;
        r11 = r33;
        r2 = r19;
        r3 = r21;
        r5 = r5;
        r6 = r6;
        goto L3
    L115:
        int r25 = r21;
        int r26 = r5;
        int r27 = r6;
        Unsafe r28 = r10;
        int r111 = r20;
    L129:
        int r35 = r111;
    L130:
        int r36 = r110;
    L131:
        r6 = r27;
    L135:
        if (r36 != r33) goto L138;
        if (r33 == 0) goto L138;
        r0 = r35;
        r1 = r36;
        r5 = r26;
    L142:
        if (r6 == 1048575) goto L144;
        long r37 = r6;
        Object r38 = r29;
        r28.putInt(r38, r37, r5);
    L145:
        int r39 = this.zzj;
    L147:
        if (r39 >= this.zzk) goto L157;
        int r40 = this.zzi[r39];
        int r41 = this.zzc[r40];
        Object r42 = zzhi.zzf(r38, zzv(r40) & 1048575);
        if (r42 == null) goto L153;
        if (zzx(r40) == null) goto L153;
        zzfq r43 = (zzfq) r42;
        zzfp r44 = (zzfp) zzz(r40);
        throw null;
    L153:
        r39 = r39 + 1;
        goto L147
    L157:
        if (r33 != 0) goto L162;
        if (r0 != r32) goto L161;
    L164:
        return r0;
    L161:
        throw zzfa.zzd();
    L162:
        if (r0 > r32) goto L166;
        if (r1 == r33) goto L164;
    L166:
        throw zzfa.zzd();
    L144:
        r38 = r29;
    L138:
        r0 = zzdt.zzi(r36, r30, r35, r32, zzc(r29), r34);
        r11 = r33;
        r1 = r36;
        r2 = r19;
        r3 = r25;
        r5 = r26;
    L139:
        r10 = r28;
        goto L3
    L116:
        r25 = r21;
        r26 = r5;
        r27 = r6;
        if (r17 > 49) goto L122;
        r28 = r10;
        r0 = zzp(r29, r30, r20, r32, r110, r19, r13, r25, r16, r17, r18, r34);
        if (r0 == r20) goto L121;
    L120:
        r11 = r33;
        r1 = r110;
        r2 = r19;
        r3 = r25;
        r5 = r26;
        r6 = r27;
    L121:
        r35 = r0;
        goto L130
    L122:
        r28 = r10;
        r111 = r20;
        if (r17 == 50) goto L125;
        r0 = zzn(r29, r30, r111, r32, r110, r19, r13, r16, r17, r18, r25, r34);
        if (r0 == r111) goto L121;
    L125:
        if (r13 != 2) goto L129;
        r0 = zzm(r29, r30, r111, r32, r25, r18, r34);
        if (r0 == r111) goto L121;
    L17:
        int r45 = r15[r14 + 2];
        boolean r46 = true;
        int r210 = 1 << (r45 >>> 20);
        int r47 = r45 & 1048575;
        int r112 = r9;
        if (r47 == r6) goto L22;
        if (r6 == 1048575) goto L21;
        r10.putInt(r29, r6, r5);
    L21:
        r5 = r10.getInt(r29, r47);
        r27 = r47;
    L23:
        int r48 = r5;
        switch(r17) {
            case 0: goto L91;
            case 1: goto L88;
            case 2: goto L85;
            case 3: goto L85;
            case 4: goto L82;
            case 5: goto L77;
            case 6: goto L72;
            case 7: goto L65;
            case 8: goto L58;
            case 9: goto L51;
            case 10: goto L45;
            case 11: goto L82;
            case 12: goto L37;
            case 13: goto L72;
            case 14: goto L77;
            case 15: goto L33;
            case 16: goto L30;
            default: goto L25;
        };
    L25:
        int r113 = r14;
        int r114 = r20;
        if (r13 != 3) goto L99;
        r0 = zzdt.zzc(this.zzy(r113), r30, r114, r32, (r19 << 3) | 4, r34);
        if ((r48 & r210) != 0) goto L100;
        Object r49 = r34.zzc;
    L101:
        r10.putObject(r29, r18, r49);
        r5 = r48 | r210;
        r30 = r30;
    L97:
        r3 = r113;
        r1 = r112;
    L98:
        r2 = r19;
        r6 = r27;
        r11 = r33;
        goto L3
    L100:
        r49 = zzez.zzg(r10.getObject(r29, r18), r34.zzc);
    L99:
        int r211 = r114;
    L102:
        r33 = r33;
        r26 = r48;
        r28 = r10;
        r25 = r113;
        r36 = r112;
        r35 = r211;
        goto L131
    L30:
        if (r13 != 0) goto L32;
        int r50 = zzdt.zzm(r30, r20, r34);
        r113 = r14;
        int r51 = r112;
        r10.putLong(r29, r18, zzei.zzc(r34.zzb));
        r5 = r48 | r210;
        r0 = r50;
    L50:
        r1 = r51;
    L76:
        r3 = r113;
        goto L98
    L32:
        r113 = r14;
        int r52 = r20;
    L81:
        r211 = r52;
        goto L102
    L33:
        r113 = r14;
        r51 = r112;
        int r53 = r20;
        if (r13 != 0) goto L57;
        r0 = zzdt.zzj(r30, r53, r34);
        int r54 = zzei.zzb(r34.zza);
        long r55 = r18;
    L36:
        r10.putInt(r29, r55, r54);
    L49:
        r5 = r48 | r210;
    L57:
        r211 = r53;
        r112 = r51;
        goto L102
    L37:
        r113 = r14;
        r51 = r112;
        r53 = r20;
        r55 = r18;
        if (r13 != 0) goto L57;
        r0 = zzdt.zzj(r30, r53, r34);
        r54 = r34.zza;
        zzex r56 = this.zzx(r113);
        if (r56 == null) goto L36;
        if (r56.zza() == true) goto L36;
        zzc(r29).zzf(r51, Long.valueOf(r54));
        r5 = r48;
        goto L50
    L45:
        r113 = r14;
        r51 = r112;
        r53 = r20;
        long r57 = r18;
        if (r13 != 2) goto L57;
        r0 = zzdt.zza(r30, r53, r34);
        Object r58 = r34.zzc;
    L48:
        r10.putObject(r29, r57, r58);
        goto L49
    L51:
        r113 = r14;
        r51 = r112;
        r53 = r20;
        r57 = r18;
        if (r13 != 2) goto L57;
        r0 = zzdt.zzd(this.zzy(r113), r30, r53, r32, r34);
        if ((r48 & r210) != 0) goto L56;
        r58 = r34.zzc;
        goto L48
    L56:
        r58 = zzez.zzg(r10.getObject(r29, r57), r34.zzc);
        goto L48
    L58:
        r113 = r14;
        int r59 = r112;
        r52 = r20;
        if (r13 != 2) goto L80;
        if ((536870912 & r16) != 0) goto L63;
        r0 = zzdt.zzg(r30, r52, r34);
    L64:
        r10.putObject(r29, r18, r34.zzc);
    L75:
        r5 = r48 | r210;
        r1 = r59;
        goto L76
    L63:
        r0 = zzdt.zzh(r30, r52, r34);
    L80:
        r112 = r59;
        goto L81
    L65:
        r113 = r14;
        r59 = r112;
        r52 = r20;
        if (r13 != 0) goto L80;
        r0 = zzdt.zzm(r30, r52, r34);
        if (r34.zzb != 0) goto L71;
        r46 = false;
    L71:
        zzhi.zzk(r29, r18, r46);
        goto L75
    L72:
        r113 = r14;
        r59 = r112;
        r52 = r20;
        if (r13 != 5) goto L80;
        r10.putInt(r29, r18, zzdt.zzb(r30, r52));
        r0 = r52 + 4;
        goto L75
    L77:
        r113 = r14;
        r59 = r112;
        r52 = r20;
        if (r13 != 1) goto L80;
        r112 = r59;
        r114 = r52;
        r10.putLong(r29, r18, zzdt.zzn(r30, r52));
    L94:
        r0 = r114 + 8;
    L95:
        r5 = r48 | r210;
        goto L97
    L82:
        r113 = r14;
        r114 = r20;
        if (r13 != 0) goto L99;
        r0 = zzdt.zzj(r30, r114, r34);
        r10.putInt(r29, r18, r34.zza);
        goto L95
    L85:
        r113 = r14;
        r114 = r20;
        if (r13 != 0) goto L99;
        int r60 = zzdt.zzm(r30, r114, r34);
        r10.putLong(r29, r18, r34.zzb);
        r5 = r48 | r210;
        r0 = r60;
        goto L97
    L88:
        r113 = r14;
        r114 = r20;
        if (r13 != 5) goto L99;
        zzhi.zzm(r29, r18, Float.intBitsToFloat(zzdt.zzb(r30, r114)));
        r0 = r114 + 4;
        goto L95
    L91:
        r113 = r14;
        r114 = r20;
        if (r13 != 1) goto L99;
        zzhi.zzl(r29, r18, Double.longBitsToDouble(zzdt.zzn(r30, r114)));
        goto L94
    L22:
        r27 = r6;
        goto L23
    L14:
        r19 = r12;
        r35 = r4;
        r36 = r9;
        r26 = r5;
        r28 = r10;
        r33 = r11;
        r25 = 0;
        goto L135
    L11:
        r14 = this.zzq(r12);
        goto L13
    L7:
        r9 = r7;
        goto L8
    L140:
        r28 = r10;
        r33 = r11;
        goto L142
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzeu) this.zzg).zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object r6) {
        int r0 = this.zzj;
    L3:
        int r1 = this.zzk;
        if (r0 >= r1) goto L9;
        long r2 = zzv(this.zzi[r0]) & 1048575;
        Object r3 = zzhi.zzf(r6, r2);
        if (r3 == null) goto L8;
        ((zzfq) r3).zzc();
        zzhi.zzp(r6, r2, r3);
    L8:
        r0 = r0 + 1;
        goto L3
    L9:
        int r4 = this.zzi.length;
    L10:
        if (r1 >= r4) goto L12;
        this.zzl.zza(r6, this.zzi[r1]);
        r1 = r1 + 1;
        goto L10
    L12:
        this.zzm.zze(r6);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object r7, Object r8) {
        r8.getClass();
        int r0 = 0;
    L4:
        if (r0 >= this.zzc.length) goto L68;
        int r1 = zzv(r0);
        long r2 = 1048575 & r1;
        int r4 = this.zzc[r0];
        switch(zzu(r1)) {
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
        zzC(r7, r8, r0);
        goto L67
    L15:
        zzgj.zzi(this.zzp, r7, r8, r2);
        goto L67
    L16:
        this.zzl.zzb(r7, r8, r2);
        goto L67
    L38:
        zzB(r7, r8, r0);
        goto L67
    L9:
        if (zzJ(r8, r4, r0) == false) goto L67;
    L14:
        zzhi.zzp(r7, r2, zzhi.zzf(r8, r2));
        zzE(r7, r4, r0);
        goto L67
    L13:
        if (zzJ(r8, r4, r0) == false) goto L67;
    L18:
        if (zzG(r8, r0) == false) goto L67;
    L59:
        zzhi.zzo(r7, r2, zzhi.zzd(r8, r2));
    L66:
        zzD(r7, r0);
        goto L67
    L21:
        if (zzG(r8, r0) == false) goto L67;
    L53:
        zzhi.zzn(r7, r2, zzhi.zzc(r8, r2));
        goto L66
    L24:
        if (zzG(r8, r0) == false) goto L67;
    L27:
        if (zzG(r8, r0) == false) goto L67;
    L30:
        if (zzG(r8, r0) == false) goto L67;
    L33:
        if (zzG(r8, r0) == false) goto L67;
    L36:
        if (zzG(r8, r0) == false) goto L67;
    L41:
        zzhi.zzp(r7, r2, zzhi.zzf(r8, r2));
        goto L66
    L40:
        if (zzG(r8, r0) == false) goto L67;
    L43:
        if (zzG(r8, r0) == false) goto L67;
        zzhi.zzk(r7, r2, zzhi.zzt(r8, r2));
        goto L66
    L46:
        if (zzG(r8, r0) == false) goto L67;
    L49:
        if (zzG(r8, r0) == false) goto L67;
    L52:
        if (zzG(r8, r0) == false) goto L67;
    L55:
        if (zzG(r8, r0) == false) goto L67;
    L58:
        if (zzG(r8, r0) == false) goto L67;
    L61:
        if (zzG(r8, r0) == false) goto L67;
        zzhi.zzm(r7, r2, zzhi.zzb(r8, r2));
        goto L66
    L64:
        if (zzG(r8, r0) == false) goto L67;
        zzhi.zzl(r7, r2, zzhi.zza(r8, r2));
    L67:
        r0 = r0 + 3;
        goto L4
    L68:
        zzgj.zzf(this.zzm, r7, r8);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object r9, byte[] r10, int r11, int r12, zzds r13) throws IOException {
        if (this.zzh == false) goto L6;
        zzo(r9, r10, r11, r12, r13);
        return;
    L6:
        zzb(r9, r10, r11, r12, 0, r13);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object r9, Object r10) {
        int r0 = this.zzc.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L108;
        int r3 = zzv(r2);
        long r5 = r3 & 1048575;
        switch(zzu(r3)) {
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
        long r4 = zzs(r2) & 1048575;
        if (zzhi.zzc(r9, r4) != zzhi.zzc(r10, r4)) goto L105;
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == true) goto L106;
    L105:
        return false;
    L13:
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == true) goto L106;
    L16:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == false) goto L105;
    L21:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzd(r9, r5) != zzhi.zzd(r10, r5)) goto L105;
    L26:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L31:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzd(r9, r5) != zzhi.zzd(r10, r5)) goto L105;
    L36:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L41:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L46:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L51:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == false) goto L105;
    L56:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == false) goto L105;
    L61:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzgj.zzh(zzhi.zzf(r9, r5), zzhi.zzf(r10, r5)) == false) goto L105;
    L66:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzt(r9, r5) != zzhi.zzt(r10, r5)) goto L105;
    L71:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L76:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzd(r9, r5) != zzhi.zzd(r10, r5)) goto L105;
    L81:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzc(r9, r5) != zzhi.zzc(r10, r5)) goto L105;
    L86:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzd(r9, r5) != zzhi.zzd(r10, r5)) goto L105;
    L91:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (zzhi.zzd(r9, r5) != zzhi.zzd(r10, r5)) goto L105;
    L96:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (Float.floatToIntBits(zzhi.zzb(r9, r5)) != Float.floatToIntBits(zzhi.zzb(r10, r5))) goto L105;
    L101:
        if (zzF(r9, r10, r2) == false) goto L105;
        if (Double.doubleToLongBits(zzhi.zza(r9, r5)) != Double.doubleToLongBits(zzhi.zza(r10, r5))) goto L105;
    L106:
        r2 = r2 + 3;
        goto L3
    L108:
        if (this.zzm.zza(r9).equals(this.zzm.zza(r10)) == true) goto L110;
        return false;
    L110:
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzi(Object r18) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzj) goto L57;
        int r11 = this.zzi[r10];
        int r12 = this.zzc[r11];
        int r13 = zzv(r11);
        int r2 = this.zzc[r11 + 2];
        int r4 = r2 & 1048575;
        int r14 = 1 << (r2 >>> 20);
        if (r4 == r0) goto L10;
        if (r4 == 1048575) goto L9;
        r1 = zzb.getInt(r18, r4);
    L9:
        int r16 = r1;
        int r15 = r4;
    L12:
        if ((268435456 & r13) != 0) goto L14;
    L17:
        int r3 = zzu(r13);
        if (r3 == 9) goto L52;
        if (r3 == 17) goto L52;
        if (r3 != 27) goto L24;
    L42:
        List r5 = (List) zzhi.zzf(r18, r13 & 1048575);
        if (r5.isEmpty() == true) goto L56;
        zzgh r6 = zzy(r11);
        int r7 = 0;
    L46:
        if (r7 >= r5.size()) goto L56;
        if (r6.zzi(r5.get(r7)) == false) goto L49;
        r7 = r7 + 1;
        goto L46
    L49:
        return false;
    L56:
        r10 = r10 + 1;
        r0 = r15;
        r1 = r16;
        goto L4
    L24:
        if (r3 == 60) goto L38;
        if (r3 == 68) goto L38;
        if (r3 == 49) goto L42;
        if (r3 != 50) goto L56;
        if (((zzfq) zzhi.zzf(r18, r13 & 1048575)).isEmpty() == true) goto L56;
        zzfp r8 = (zzfp) zzz(r11);
        throw null;
    L38:
        if (zzJ(r18, r12, r11) == false) goto L56;
        if (zzI(r18, r13, zzy(r11)) == true) goto L56;
        return false;
    L52:
        if (zzH(r18, r11, r15, r16, r14) == false) goto L56;
        if (zzI(r18, r13, zzy(r11)) == true) goto L56;
        return false;
    L14:
        if (zzH(r18, r11, r15, r16, r14) == true) goto L17;
        return false;
    L10:
        r15 = r0;
        r16 = r1;
        goto L12
    L57:
        return true;
    }
}
