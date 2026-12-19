package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzahk<T> implements zzahs<T> {
    private static final int[] zza = null;
    private static final Unsafe zzb = null;
    private final int[] zzc;
    private final Object[] zzd;
    private final zzahh zze;
    private final boolean zzf;
    private final boolean zzg;
    private final int[] zzh;
    private final int zzi;
    private final zzagv zzj;
    private final zzaij zzk;
    private final zzafp zzl;
    private final zzahm zzm;
    private final zzahc zzn;

    static {
        zza = new int[0];
        zzb = zzait.zzg();
    }

    private zzahk(int[] r1, Object[] r2, int r3, int r4, zzahh r5, boolean r6, boolean r7, int[] r8, int r9, int r10, zzahm r11, zzagv r12, zzaij r13, zzafp r14, zzahc r15) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzg = r6;
        boolean r16 = false;
        if (r14 != null) goto L5;
    L7:
        this.zzf = r16;
        this.zzh = r8;
        this.zzi = r9;
        this.zzm = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r14;
        this.zze = r5;
        this.zzn = r15;
        return;
    L5:
        if (r14.zzc(r5) == false) goto L7;
        r16 = true;
        goto L7
    }

    private final boolean zzA(Object r10, int r11) {
        int r0 = zzn(r11);
        long r2 = r0 & 1048575;
        if (r2 != 1048575) goto L89;
        int r12 = zzp(r11);
        long r1 = r12 & 1048575;
        switch(zzo(r12)) {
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
        Object r13 = zzait.zzf(r10, r1);
        if ((r13 instanceof String) == false) goto L51;
        if (((String) r13).isEmpty() == true) goto L49;
        return true;
    L49:
        return false;
    L51:
        if ((r13 instanceof zzafe) == false) goto L57;
        if (zzafe.zzb.equals(r13) == true) goto L55;
        return true;
    L55:
        return false;
    L57:
        throw new IllegalArgumentException();
    L7:
        throw new IllegalArgumentException();
    L9:
        if (zzait.zzf(r10, r1) == null) goto L11;
        return true;
    L11:
        return false;
    L13:
        if (zzait.zzd(r10, r1) == 0) goto L15;
        return true;
    L15:
        return false;
    L17:
        if (zzait.zzc(r10, r1) == 0) goto L19;
        return true;
    L19:
        return false;
    L21:
        if (zzait.zzd(r10, r1) == 0) goto L23;
        return true;
    L23:
        return false;
    L25:
        if (zzait.zzc(r10, r1) == 0) goto L27;
        return true;
    L27:
        return false;
    L29:
        if (zzait.zzc(r10, r1) == 0) goto L31;
        return true;
    L31:
        return false;
    L33:
        if (zzait.zzc(r10, r1) == 0) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (zzafe.zzb.equals(zzait.zzf(r10, r1)) == true) goto L39;
        return true;
    L39:
        return false;
    L41:
        if (zzait.zzf(r10, r1) == null) goto L43;
        return true;
    L43:
        return false;
    L59:
        return zzait.zzw(r10, r1);
    L61:
        if (zzait.zzc(r10, r1) == 0) goto L63;
        return true;
    L63:
        return false;
    L65:
        if (zzait.zzd(r10, r1) == 0) goto L67;
        return true;
    L67:
        return false;
    L69:
        if (zzait.zzc(r10, r1) == 0) goto L71;
        return true;
    L71:
        return false;
    L73:
        if (zzait.zzd(r10, r1) == 0) goto L75;
        return true;
    L75:
        return false;
    L77:
        if (zzait.zzd(r10, r1) == 0) goto L79;
        return true;
    L79:
        return false;
    L81:
        if (Float.floatToRawIntBits(zzait.zzb(r10, r1)) == 0) goto L83;
        return true;
    L83:
        return false;
    L85:
        if (Double.doubleToRawLongBits(zzait.zza(r10, r1)) == 0) goto L87;
        return true;
    L87:
        return false;
    L89:
        if ((zzait.zzc(r10, r2) & (1 << (r0 >>> 20))) == 0) goto L91;
        return true;
    L91:
        return false;
    }

    private final boolean zzB(Object r2, int r3, int r4, int r5, int r6) {
        if (r4 != 1048575) goto L7;
        return zzA(r2, r3);
    L7:
        if ((r5 & r6) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean zzC(Object r2, int r3, zzahs r4) {
        return r4.zzh(zzait.zzf(r2, r3 & 1048575));
    }

    private static boolean zzD(Object r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if ((r1 instanceof zzafz) == true) goto L8;
        return true;
    L8:
        return ((zzafz) r1).zzL();
    }

    private final boolean zzE(Object r3, int r4, int r5) {
        if (zzait.zzc(r3, zzn(r5) & 1048575) != r4) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzF(Object r0, long r1) {
        return ((Boolean) zzait.zzf(r0, r1)).booleanValue();
    }

    private static final void zzG(int r1, Object r2, zzaja r3) throws IOException {
        if ((r2 instanceof String) == false) goto L6;
        r3.zzD(r1, (String) r2);
        return;
    L6:
        r3.zzd(r1, (zzafe) r2);
    }

    static zzahk zzi(Class r31, zzahe r32, zzahm r33, zzagv r34, zzaij r35, zzafp r36, zzahc r37) {
        if ((r32 instanceof zzahr) == false) goto L196;
        zzahr r0 = (zzahr) r32;
        int r1 = r0.zzc();
        String r2 = r0.zzd();
        int r3 = r2.length();
        int r4 = 0;
        int r6 = 55296;
        if (r2.charAt(0) < 55296) goto L10;
        int r5 = 1;
    L7:
        int r8 = r5 + 1;
        if (r2.charAt(r5) < 55296) goto L11;
        r5 = r8;
    L11:
        int r7 = r8 + 1;
        int r9 = r2.charAt(r8);
        if (r9 < 55296) goto L18;
        int r10 = r9 & 8191;
        int r11 = 13;
    L14:
        int r12 = r7 + 1;
        char r13 = r2.charAt(r7);
        if (r13 < 55296) goto L17;
        r10 = r10 | ((r13 & 8191) << r11);
        r11 = r11 + 13;
        r7 = r12;
        goto L14
    L17:
        r9 = r10 | (r13 << r11);
        r7 = r12;
    L18:
        if (r9 != 0) goto L20;
        int[] r18 = zza;
        int r14 = 0;
        int r15 = 0;
        int r16 = 0;
        int r17 = 0;
        int r19 = 0;
        int r110 = 0;
    L77:
        Unsafe r111 = zzb;
        Object[] r112 = r0.zze();
        Class<?> r20 = r0.zza().getClass();
        int r21 = r110 + r17;
        int r113 = r16 + r16;
        int[] r114 = new int[r16 * 3];
        Object[] r115 = new Object[r113];
        int r22 = r110;
        int r23 = r21;
        int r116 = 0;
        int r117 = 0;
    L79:
        if (r1 != 2) goto L81;
        boolean r24 = true;
    L82:
        if (r7 >= r3) goto L195;
        int r25 = r7 + 1;
        int r26 = r2.charAt(r7);
        if (r26 < r6) goto L90;
        int r27 = r26 & 8191;
        int r28 = r25;
        int r29 = 13;
    L86:
        int r210 = r28 + 1;
        char r30 = r2.charAt(r28);
        int r211 = r1;
        if (r30 < 55296) goto L89;
        r27 = r27 | ((r30 & 8191) << r29);
        r29 = r29 + 13;
        r28 = r210;
        r1 = r211;
        goto L86
    L89:
        r26 = r27 | (r30 << r29);
        int r38 = r210;
    L91:
        int r39 = r38 + 1;
        int r40 = r2.charAt(r38);
        int r212 = r3;
        char r41 = 55296;
        if (r40 < 55296) goto L99;
        int r42 = r40 & 8191;
        int r213 = 13;
    L94:
        int r214 = r39 + 1;
        char r43 = r2.charAt(r39);
        if (r43 < r41) goto L97;
        r42 = r42 | ((r43 & 8191) << r213);
        r213 = r213 + 13;
        r39 = r214;
        r41 = 55296;
        goto L94
    L97:
        r40 = r42 | (r43 << r213);
        r39 = r214;
    L99:
        if ((r40 & Segment.SHARE_MINIMUM) == 0) goto L101;
        r18[r116] = r117;
        r116 = r116 + 1;
    L101:
        int r44 = r40 & 255;
        int r215 = r19;
        if (r44 < 51) goto L131;
        int r118 = r39 + 1;
        int r45 = r2.charAt(r39);
        if (r45 < 55296) goto L110;
        int r46 = r45 & 8191;
        int r119 = r118;
        int r216 = 13;
    L106:
        int r217 = r119 + 1;
        char r120 = r2.charAt(r119);
        int r310 = r14;
        if (r120 < 55296) goto L109;
        r46 = r46 | ((r120 & 8191) << r216);
        r216 = r216 + 13;
        r119 = r217;
        r14 = r310;
        goto L106
    L109:
        r45 = r46 | (r120 << r216);
        int r121 = r217;
    L111:
        int r47 = r44 - 51;
        int r218 = r121;
        if (r47 != 9) goto L114;
    L120:
        int r48 = r117 / 3;
        int r49 = r15 + 1;
        r115[(r48 + r48) + 1] = r112[r15];
    L121:
        r15 = r49;
    L122:
        int r50 = r45 + r45;
        Object r51 = r112[r50];
        if ((r51 instanceof Field) == false) goto L125;
        Field r52 = (Field) r51;
    L126:
        int r53 = (int) r111.objectFieldOffset(r52);
        int r54 = r50 + 1;
        Object r55 = r112[r54];
        if ((r55 instanceof Field) == false) goto L129;
        Field r56 = (Field) r55;
    L130:
        int r57 = (int) r111.objectFieldOffset(r56);
        r112 = r112;
        int r219 = r218;
        int r58 = 0;
    L185:
        int r122 = r117 + 1;
        r114[r117] = r26;
        int r59 = r122 + 1;
        if ((r40 & 512) == 0) goto L188;
        int r123 = 536870912;
    L190:
        if ((r40 & 256) == 0) goto L192;
        int r60 = 268435456;
    L193:
        r114[r122] = ((r60 | r123) | (r44 << 20)) | r53;
        r117 = r59 + 1;
        r114[r59] = (r58 << 20) | r57;
        r112 = r112;
        r3 = r212;
        r7 = r219;
        r19 = r215;
        r1 = r211;
        r14 = r310;
        r6 = 55296;
        goto L79
    L192:
        r60 = 0;
        goto L193
    L188:
        r123 = 0;
        goto L190
    L129:
        r56 = zzt(r20, (String) r55);
        r112[r54] = r56;
        goto L130
    L125:
        r52 = zzt(r20, (String) r51);
        r112[r50] = r52;
        goto L126
    L114:
        if (r47 == 17) goto L120;
        if (r47 != 12) goto L122;
        if (r24 == true) goto L122;
        int r61 = r117 / 3;
        r49 = r15 + 1;
        r115[(r61 + r61) + 1] = r112[r15];
        goto L121
    L110:
        r310 = r14;
        r121 = r118;
        goto L111
    L131:
        r310 = r14;
        int r62 = r15 + 1;
        Field r124 = zzt(r20, (String) r112[r15]);
        if (r44 != 9) goto L134;
    L159:
        int r63 = r117 / 3;
        r115[(r63 + r63) + 1] = r124.getType();
    L161:
        int r64 = (int) r111.objectFieldOffset(r124);
        int r125 = 1048575;
        if ((r40 & 4096) == 4096) goto L164;
    L178:
        r219 = r39;
        r58 = 0;
    L180:
        if (r44 >= 18) goto L182;
    L184:
        r15 = r62;
        r53 = r64;
        r57 = r125;
        goto L185
    L182:
        if (r44 > 49) goto L184;
        r18[r23] = r64;
        r23 = r23 + 1;
        goto L184
    L164:
        if (r44 > 17) goto L178;
        int r126 = r39 + 1;
        int r65 = r2.charAt(r39);
        if (r65 < 55296) goto L172;
        int r66 = r65 & 8191;
        int r127 = 13;
    L168:
        r219 = r126 + 1;
        char r128 = r2.charAt(r126);
        if (r128 < 55296) goto L171;
        r66 = r66 | ((r128 & 8191) << r127);
        r127 = r127 + 13;
        r126 = r219;
        goto L168
    L171:
        r65 = r66 | (r128 << r127);
    L173:
        int r129 = (r4 + r4) + (r65 / 32);
        Object r130 = r112[r129];
        if ((r130 instanceof Field) == false) goto L176;
        Field r131 = (Field) r130;
    L177:
        r58 = r65 % 32;
        r125 = (int) r111.objectFieldOffset(r131);
        goto L180
    L176:
        r131 = zzt(r20, (String) r130);
        r112[r129] = r131;
        goto L177
    L172:
        r219 = r126;
        goto L173
    L134:
        if (r44 == 17) goto L159;
        if (r44 != 27) goto L139;
    L157:
        int r67 = r117 / 3;
        int r220 = r62 + 1;
        r115[(r67 + r67) + 1] = r112[r62];
    L158:
        r62 = r220;
        goto L161
    L139:
        if (r44 == 49) goto L157;
        if (r44 != 12) goto L144;
    L154:
        if (r24 == true) goto L161;
        int r68 = r117 / 3;
        r220 = r62 + 1;
        r115[(r68 + r68) + 1] = r112[r62];
        goto L158
    L144:
        if (r44 == 30) goto L154;
        if (r44 == 44) goto L154;
        if (r44 != 50) goto L161;
        int r69 = r22 + 1;
        r18[r22] = r117;
        int r132 = r117 / 3;
        int r221 = r62 + 1;
        int r133 = r132 + r132;
        r115[r133] = r112[r62];
        if ((r40 & 2048) == 0) goto L153;
        r62 = r221 + 1;
        r115[r133 + 1] = r112[r221];
        r22 = r69;
        goto L161
    L153:
        r62 = r221;
        r22 = r69;
        goto L161
    L90:
        r211 = r1;
        r38 = r25;
        goto L91
    L195:
        return new zzahk(r114, r115, r14, r19, r0.zza(), r24, false, r18, r110, r21, r33, r34, r35, r36, r37);
    L81:
        r24 = false;
        goto L82
    L20:
        int r70 = r7 + 1;
        int r71 = r2.charAt(r7);
        if (r71 < 55296) goto L27;
        int r72 = r71 & 8191;
        int r134 = 13;
    L23:
        int r135 = r70 + 1;
        char r73 = r2.charAt(r70);
        if (r73 < 55296) goto L26;
        r72 = r72 | ((r73 & 8191) << r134);
        r134 = r134 + 13;
        r70 = r135;
        goto L23
    L26:
        r71 = r72 | (r73 << r134);
        r70 = r135;
    L27:
        int r136 = r70 + 1;
        int r74 = r2.charAt(r70);
        if (r74 < 55296) goto L34;
        int r75 = r74 & 8191;
        int r137 = 13;
    L30:
        int r138 = r136 + 1;
        char r139 = r2.charAt(r136);
        if (r139 < 55296) goto L33;
        r75 = r75 | ((r139 & 8191) << r137);
        r137 = r137 + 13;
        r136 = r138;
        goto L30
    L33:
        r74 = r75 | (r139 << r137);
        r136 = r138;
    L34:
        int r140 = r136 + 1;
        int r141 = r2.charAt(r136);
        if (r141 < 55296) goto L41;
        int r142 = r141 & 8191;
        int r143 = 13;
    L37:
        int r144 = r140 + 1;
        char r145 = r2.charAt(r140);
        if (r145 < 55296) goto L40;
        r142 = r142 | ((r145 & 8191) << r143);
        r143 = r143 + 13;
        r140 = r144;
        goto L37
    L40:
        r141 = r142 | (r145 << r143);
        r140 = r144;
    L41:
        int r146 = r140 + 1;
        int r147 = r2.charAt(r140);
        if (r147 < 55296) goto L48;
        int r148 = r147 & 8191;
        int r149 = 13;
    L44:
        int r150 = r146 + 1;
        char r151 = r2.charAt(r146);
        if (r151 < 55296) goto L47;
        r148 = r148 | ((r151 & 8191) << r149);
        r149 = r149 + 13;
        r146 = r150;
        goto L44
    L47:
        r147 = r148 | (r151 << r149);
        r146 = r150;
    L48:
        int r152 = r146 + 1;
        r16 = r2.charAt(r146);
        if (r16 < 55296) goto L55;
        int r153 = r16 & 8191;
        int r154 = 13;
    L51:
        int r155 = r152 + 1;
        char r156 = r2.charAt(r152);
        if (r156 < 55296) goto L54;
        r153 = r153 | ((r156 & 8191) << r154);
        r154 = r154 + 13;
        r152 = r155;
        goto L51
    L54:
        r16 = r153 | (r156 << r154);
        r152 = r155;
    L55:
        int r157 = r152 + 1;
        r17 = r2.charAt(r152);
        if (r17 < 55296) goto L62;
        int r158 = r17 & 8191;
        int r159 = 13;
    L58:
        int r160 = r157 + 1;
        char r161 = r2.charAt(r157);
        if (r161 < 55296) goto L61;
        r158 = r158 | ((r161 & 8191) << r159);
        r159 = r159 + 13;
        r157 = r160;
        goto L58
    L61:
        r17 = r158 | (r161 << r159);
        r157 = r160;
    L62:
        int r162 = r157 + 1;
        int r163 = r2.charAt(r157);
        if (r163 < 55296) goto L69;
        int r164 = r163 & 8191;
        int r165 = 13;
    L65:
        int r166 = r162 + 1;
        char r167 = r2.charAt(r162);
        if (r167 < 55296) goto L68;
        r164 = r164 | ((r167 & 8191) << r165);
        r165 = r165 + 13;
        r162 = r166;
        goto L65
    L68:
        r163 = r164 | (r167 << r165);
        r162 = r166;
    L69:
        int r168 = r162 + 1;
        int r169 = r2.charAt(r162);
        if (r169 < 55296) goto L76;
        int r170 = r169 & 8191;
        int r76 = r168;
        int r171 = 13;
    L72:
        int r172 = r76 + 1;
        char r77 = r2.charAt(r76);
        if (r77 < 55296) goto L75;
        r170 = r170 | ((r77 & 8191) << r171);
        r171 = r171 + 13;
        r76 = r172;
        goto L72
    L75:
        r169 = r170 | (r77 << r171);
        r168 = r172;
    L76:
        int r78 = (r169 + r17) + r163;
        int r173 = (r71 + r71) + r74;
        int[] r79 = new int[r78];
        r4 = r71;
        r18 = r79;
        r14 = r141;
        r15 = r173;
        r110 = r169;
        r7 = r168;
        r19 = r147;
        goto L77
    L10:
        r8 = 1;
        goto L11
    L196:
        zzaig r80 = (zzaig) r32;
        throw null;
    }

    private static double zzj(Object r0, long r1) {
        return ((Double) zzait.zzf(r0, r1)).doubleValue();
    }

    private static float zzk(Object r0, long r1) {
        return ((Float) zzait.zzf(r0, r1)).floatValue();
    }

    private final int zzl(Object r17) {
        Unsafe r2 = zzb;
        int r3 = 1048575;
        int r5 = 0;
        int r6 = 0;
        int r7 = 1048575;
        int r8 = 0;
    L4:
        if (r5 >= this.zzc.length) goto L198;
        int r9 = zzp(r5);
        int[] r10 = this.zzc;
        int r11 = r10[r5];
        int r12 = zzo(r9);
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
        zzahc.zza(r11, r2.getObject(r17, r4), zzs(r5));
        goto L197
    L75:
        int r18 = zzahu.zzi(r11, (List) r2.getObject(r17, r4), zzr(r5));
    L128:
        r6 = r6 + r18;
        goto L197
    L76:
        int r19 = zzahu.zzs((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L117:
        int r20 = zzafm.zzx(r11 << 3) + zzafm.zzx(r19);
    L118:
        r6 = r6 + (r20 + r19);
        goto L197
    L79:
        r19 = zzahu.zzq((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L82:
        r19 = zzahu.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L85:
        r19 = zzahu.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L88:
        r19 = zzahu.zzd((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L91:
        r19 = zzahu.zzv((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L94:
        List r21 = (List) r2.getObject(r17, r4);
        int r22 = zzahu.zza;
        r19 = r21.size();
        if (r19 <= 0) goto L197;
    L97:
        r19 = zzahu.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L100:
        r19 = zzahu.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L103:
        r19 = zzahu.zzk((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L106:
        r19 = zzahu.zzx((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L109:
        r19 = zzahu.zzm((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L112:
        r19 = zzahu.zzf((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L115:
        r19 = zzahu.zzh((List) r2.getObject(r17, r4));
        if (r19 <= 0) goto L197;
    L119:
        r18 = zzahu.zzr(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L120:
        r18 = zzahu.zzp(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L121:
        r18 = zzahu.zzg(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L122:
        r18 = zzahu.zze(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L123:
        r18 = zzahu.zzc(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L124:
        r18 = zzahu.zzu(r11, (List) r2.getObject(r17, r4), false);
        goto L128
    L125:
        r18 = zzahu.zzb(r11, (List) r2.getObject(r17, r4));
        goto L128
    L126:
        r18 = zzahu.zzo(r11, (List) r2.getObject(r17, r4), zzr(r5));
        goto L128
    L127:
        r18 = zzahu.zzt(r11, (List) r2.getObject(r17, r4));
        goto L128
    L130:
        int r23 = zzahu.zza(r11, (List) r2.getObject(r17, r4), false);
    L136:
        r6 = r6 + r23;
        goto L197
    L131:
        r23 = zzahu.zzj(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L132:
        r23 = zzahu.zzw(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L133:
        r23 = zzahu.zzl(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L134:
        r23 = zzahu.zze(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L135:
        r23 = zzahu.zzg(r11, (List) r2.getObject(r17, r4), false);
        goto L136
    L16:
        if (zzE(r17, r11, r5) == false) goto L197;
        r18 = zzafm.zzt(r11, (zzahh) r2.getObject(r17, r4), zzr(r5));
        goto L128
    L19:
        if (zzE(r17, r11, r5) == false) goto L197;
        long r24 = zzq(r17, r4);
        r6 = r6 + (zzafm.zzx(r11 << 3) + zzafm.zzy((r24 >> 63) ^ (r24 + r24)));
        goto L197
    L22:
        if (zzE(r17, r11, r5) == false) goto L197;
        int r25 = zzm(r17, r4);
        r20 = zzafm.zzx(r11 << 3);
        r19 = zzafm.zzx((r25 >> 31) ^ (r25 + r25));
        goto L118
    L25:
        if (zzE(r17, r11, r5) == false) goto L197;
    L73:
        r18 = zzafm.zzx(r11 << 3) + 8;
        goto L128
    L28:
        if (zzE(r17, r11, r5) == false) goto L197;
    L70:
        r18 = zzafm.zzx(r11 << 3) + 4;
        goto L128
    L31:
        if (zzE(r17, r11, r5) == false) goto L197;
    L60:
        int r26 = r11 << 3;
        r19 = zzafm.zzu(zzm(r17, r4));
    L61:
        r20 = zzafm.zzx(r26);
        goto L118
    L34:
        if (zzE(r17, r11, r5) == false) goto L197;
        r26 = r11 << 3;
        r19 = zzafm.zzx(zzm(r17, r4));
        goto L61
    L37:
        if (zzE(r17, r11, r5) == false) goto L197;
        Object r27 = r2.getObject(r17, r4);
    L39:
        int r28 = zzafm.zzb;
        int r29 = ((zzafe) r27).zzd();
        r18 = zzafm.zzx(r11 << 3) + (zzafm.zzx(r29) + r29);
        goto L128
    L41:
        if (zzE(r17, r11, r5) == false) goto L197;
        r18 = zzahu.zzn(r11, r2.getObject(r17, r4), zzr(r5));
        goto L128
    L44:
        if (zzE(r17, r11, r5) == false) goto L197;
        r27 = r2.getObject(r17, r4);
        if ((r27 instanceof zzafe) == true) goto L39;
        r26 = r11 << 3;
        r19 = zzafm.zzw((String) r27);
        goto L61
    L50:
        if (zzE(r17, r11, r5) == false) goto L197;
        r18 = zzafm.zzx(r11 << 3) + 1;
        goto L128
    L53:
        if (zzE(r17, r11, r5) == false) goto L197;
    L56:
        if (zzE(r17, r11, r5) == false) goto L197;
    L59:
        if (zzE(r17, r11, r5) == false) goto L197;
    L63:
        if (zzE(r17, r11, r5) == false) goto L197;
    L67:
        r19 = zzafm.zzy(zzq(r17, r4));
        r20 = zzafm.zzx(r11 << 3);
        goto L118
    L66:
        if (zzE(r17, r11, r5) == false) goto L197;
    L69:
        if (zzE(r17, r11, r5) == false) goto L197;
    L72:
        if (zzE(r17, r11, r5) == false) goto L197;
    L138:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzafm.zzt(r11, (zzahh) r2.getObject(r17, r4), zzr(r5));
        goto L136
    L141:
        if ((r16 & r8) == 0) goto L197;
        long r30 = r2.getLong(r17, r4);
        r6 = r6 + (zzafm.zzx(r11 << 3) + zzafm.zzy((r30 >> 63) ^ (r30 + r30)));
        goto L197
    L144:
        if ((r8 & r16) == 0) goto L197;
        int r31 = r2.getInt(r17, r4);
        int r32 = zzafm.zzx(r11 << 3);
        int r33 = zzafm.zzx((r31 >> 31) ^ (r31 + r31));
    L190:
        r6 = r6 + (r32 + r33);
        goto L197
    L147:
        if ((r8 & r16) == 0) goto L197;
    L196:
        r23 = zzafm.zzx(r11 << 3) + 8;
        goto L136
    L150:
        if ((r8 & r16) == 0) goto L197;
    L193:
        r23 = zzafm.zzx(r11 << 3) + 4;
        goto L136
    L153:
        if ((r8 & r16) == 0) goto L197;
    L182:
        int r34 = r11 << 3;
        r33 = zzafm.zzu(r2.getInt(r17, r4));
    L183:
        r32 = zzafm.zzx(r34);
        goto L190
    L156:
        if ((r8 & r16) == 0) goto L197;
        r34 = r11 << 3;
        r33 = zzafm.zzx(r2.getInt(r17, r4));
        goto L183
    L159:
        if ((r8 & r16) == 0) goto L197;
        Object r35 = r2.getObject(r17, r4);
    L161:
        int r36 = zzafm.zzb;
        int r37 = ((zzafe) r35).zzd();
        r23 = zzafm.zzx(r11 << 3) + (zzafm.zzx(r37) + r37);
        goto L136
    L163:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzahu.zzn(r11, r2.getObject(r17, r4), zzr(r5));
        goto L136
    L166:
        if ((r8 & r16) == 0) goto L197;
        r35 = r2.getObject(r17, r4);
        if ((r35 instanceof zzafe) == true) goto L161;
        r34 = r11 << 3;
        r33 = zzafm.zzw((String) r35);
        goto L183
    L172:
        if ((r8 & r16) == 0) goto L197;
        r23 = zzafm.zzx(r11 << 3) + 1;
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
        r33 = zzafm.zzy(r2.getLong(r17, r4));
        r32 = zzafm.zzx(r11 << 3);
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
        zzaij r38 = this.zzk;
        int r39 = r6 + r38.zza(r38.zzc(r17));
        if (this.zzf == true) goto L201;
        return r39;
    L201:
        this.zzl.zza(r17);
        throw null;
    }

    private static int zzm(Object r0, long r1) {
        return ((Integer) zzait.zzf(r0, r1)).intValue();
    }

    private final int zzn(int r2) {
        return this.zzc[r2 + 2];
    }

    private static int zzo(int r0) {
        return (r0 >>> 20) & 255;
    }

    private final int zzp(int r2) {
        return this.zzc[r2 + 1];
    }

    private static long zzq(Object r0, long r1) {
        return ((Long) zzait.zzf(r0, r1)).longValue();
    }

    private final zzahs zzr(int r4) {
        int r5 = r4 / 3;
        int r6 = r5 + r5;
        zzahs r0 = (zzahs) this.zzd[r6];
        if (r0 == null) goto L5;
        return r0;
    L5:
        zzahs r1 = zzahp.zza().zzb((Class) this.zzd[r6 + 1]);
        this.zzd[r6] = r1;
        return r1;
    }

    private final Object zzs(int r2) {
        int r3 = r2 / 3;
        return this.zzd[r3 + r3];
    }

    private static Field zzt(Class r5, String r6) {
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

    private final void zzu(Object r6, Object r7, int r8) {
        if (zzA(r7, r8) == true) goto L5;
        return;
    L5:
        int r0 = zzp(r8) & 1048575;
        Unsafe r1 = zzb;
        long r2 = r0;
        Object r3 = r1.getObject(r7, r2);
        if (r3 == null) goto L21;
        zzahs r9 = zzr(r8);
        if (zzA(r6, r8) == false) goto L10;
        Object r10 = r1.getObject(r6, r2);
        if (zzD(r10) == true) goto L18;
        Object r4 = r9.zzc();
        r9.zze(r4, r10);
        r1.putObject(r6, r2, r4);
        r10 = r4;
    L18:
        r9.zze(r10, r3);
        return;
    L10:
        if (zzD(r3) == true) goto L12;
        r1.putObject(r6, r2, r3);
    L13:
        zzw(r6, r8);
        return;
    L12:
        Object r5 = r9.zzc();
        r9.zze(r5, r3);
        r1.putObject(r6, r2, r5);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r8] + " is present but null: " + r7.toString());
    }

    private final void zzv(Object r7, Object r8, int r9) {
        int r0 = this.zzc[r9];
        if (zzE(r8, r0, r9) == true) goto L5;
        return;
    L5:
        int r1 = zzp(r9) & 1048575;
        Unsafe r2 = zzb;
        long r3 = r1;
        Object r4 = r2.getObject(r8, r3);
        if (r4 == null) goto L21;
        zzahs r10 = zzr(r9);
        if (zzE(r7, r0, r9) == false) goto L10;
        Object r11 = r2.getObject(r7, r3);
        if (zzD(r11) == true) goto L18;
        Object r5 = r10.zzc();
        r10.zze(r5, r11);
        r2.putObject(r7, r3, r5);
        r11 = r5;
    L18:
        r10.zze(r11, r4);
        return;
    L10:
        if (zzD(r4) == true) goto L12;
        r2.putObject(r7, r3, r4);
    L13:
        zzx(r7, r0, r9);
        return;
    L12:
        Object r6 = r10.zzc();
        r10.zze(r6, r4);
        r2.putObject(r7, r3, r6);
        goto L13
    L21:
        throw new IllegalStateException("Source subfield " + this.zzc[r9] + " is present but null: " + r8.toString());
    }

    private final void zzw(Object r6, int r7) {
        int r8 = zzn(r7);
        long r0 = 1048575 & r8;
        if (r0 != 1048575) goto L5;
        return;
    L5:
        zzait.zzq(r6, r0, (1 << (r8 >>> 20)) | zzait.zzc(r6, r0));
    }

    private final void zzx(Object r3, int r4, int r5) {
        zzait.zzq(r3, zzn(r5) & 1048575, r4);
    }

    private final void zzy(zzaja r1, int r2, Object r3, int r4) throws IOException {
        if (r3 != null) goto L4;
        return;
    L4:
        zzaha r5 = (zzaha) zzs(r4);
        throw null;
    }

    private final boolean zzz(Object r1, Object r2, int r3) {
        if (zzA(r1, r3) != zzA(r2, r3)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final int zza(Object r12) {
        if (this.zzg == false) goto L197;
        Unsafe r0 = zzb;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r2 >= this.zzc.length) goto L195;
        int r4 = zzp(r2);
        int r5 = zzo(r4);
        int r6 = this.zzc[r2];
        int r7 = r4 & 1048575;
        if (r5 >= zzafu.zzJ.zza()) goto L10;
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
        zzahc.zza(r6, zzait.zzf(r12, r8), zzs(r2));
        goto L194
    L72:
        int r9 = zzahu.zzi(r6, (List) zzait.zzf(r12, r8), zzr(r2));
    L128:
        r3 = r3 + r9;
        goto L194
    L73:
        int r10 = zzahu.zzs((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L114:
        int r11 = r6 << 3;
        int r13 = zzafm.zzx(r11) + zzafm.zzx(r10);
    L187:
        r3 = r3 + (r13 + r10);
        goto L194
    L76:
        r10 = zzahu.zzq((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L79:
        r10 = zzahu.zzh((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L82:
        r10 = zzahu.zzf((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L85:
        r10 = zzahu.zzd((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L88:
        r10 = zzahu.zzv((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L91:
        List r14 = (List) r0.getObject(r12, r8);
        int r15 = zzahu.zza;
        r10 = r14.size();
        if (r10 <= 0) goto L194;
    L94:
        r10 = zzahu.zzf((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L97:
        r10 = zzahu.zzh((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L100:
        r10 = zzahu.zzk((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L103:
        r10 = zzahu.zzx((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L106:
        r10 = zzahu.zzm((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L109:
        r10 = zzahu.zzf((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L112:
        r10 = zzahu.zzh((List) r0.getObject(r12, r8));
        if (r10 <= 0) goto L194;
    L115:
        r9 = zzahu.zzr(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L116:
        r9 = zzahu.zzp(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L117:
        r9 = zzahu.zzc(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L118:
        r9 = zzahu.zzu(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L119:
        r9 = zzahu.zzb(r6, (List) zzait.zzf(r12, r8));
        goto L128
    L120:
        r9 = zzahu.zzo(r6, (List) zzait.zzf(r12, r8), zzr(r2));
        goto L128
    L121:
        r9 = zzahu.zzt(r6, (List) zzait.zzf(r12, r8));
        goto L128
    L122:
        r9 = zzahu.zza(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L123:
        r9 = zzahu.zzj(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L124:
        r9 = zzahu.zzw(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L125:
        r9 = zzahu.zzl(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L126:
        r9 = zzahu.zze(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L127:
        r9 = zzahu.zzg(r6, (List) zzait.zzf(r12, r8), false);
        goto L128
    L16:
        if (zzE(r12, r6, r2) == false) goto L194;
    L131:
        r9 = zzafm.zzt(r6, (zzahh) zzait.zzf(r12, r8), zzr(r2));
        goto L128
    L19:
        if (zzE(r12, r6, r2) == false) goto L194;
        long r16 = zzq(r12, r8);
    L135:
        r9 = zzafm.zzx(r6 << 3) + zzafm.zzy((r16 + r16) ^ (r16 >> 63));
        goto L128
    L22:
        if (zzE(r12, r6, r2) == false) goto L194;
        int r17 = zzm(r12, r8);
    L139:
        int r18 = r6 << 3;
        r13 = zzafm.zzx(r18);
        r10 = zzafm.zzx((r17 >> 31) ^ (r17 + r17));
        goto L187
    L25:
        if (zzE(r12, r6, r2) == false) goto L194;
    L193:
        r9 = zzafm.zzx(r6 << 3) + 8;
        goto L128
    L28:
        if (zzE(r12, r6, r2) == false) goto L194;
    L190:
        r9 = zzafm.zzx(r6 << 3) + 4;
        goto L128
    L31:
        if (zzE(r12, r6, r2) == false) goto L194;
    L58:
        int r19 = zzm(r12, r8);
    L178:
        int r20 = r6 << 3;
        r10 = zzafm.zzu(r19);
    L179:
        r13 = zzafm.zzx(r20);
        goto L187
    L34:
        if (zzE(r12, r6, r2) == false) goto L194;
        int r21 = zzm(r12, r8);
    L152:
        r20 = r6 << 3;
        r10 = zzafm.zzx(r21);
        goto L179
    L37:
        if (zzE(r12, r6, r2) == false) goto L194;
    L155:
        Object r22 = zzait.zzf(r12, r8);
    L156:
        int r23 = r6 << 3;
        int r24 = zzafm.zzb;
        int r25 = ((zzafe) r22).zzd();
        r9 = zzafm.zzx(r23) + (zzafm.zzx(r25) + r25);
        goto L128
    L40:
        if (zzE(r12, r6, r2) == false) goto L194;
    L159:
        r9 = zzahu.zzn(r6, zzait.zzf(r12, r8), zzr(r2));
        goto L128
    L43:
        if (zzE(r12, r6, r2) == false) goto L194;
        r22 = zzait.zzf(r12, r8);
        if ((r22 instanceof zzafe) == true) goto L156;
    L165:
        r20 = r6 << 3;
        r10 = zzafm.zzw((String) r22);
        goto L179
    L48:
        if (zzE(r12, r6, r2) == false) goto L194;
    L168:
        r9 = zzafm.zzx(r6 << 3) + 1;
        goto L128
    L51:
        if (zzE(r12, r6, r2) == false) goto L194;
    L54:
        if (zzE(r12, r6, r2) == false) goto L194;
    L57:
        if (zzE(r12, r6, r2) == false) goto L194;
    L60:
        if (zzE(r12, r6, r2) == false) goto L194;
    L64:
        long r26 = zzq(r12, r8);
    L186:
        r10 = zzafm.zzy(r26);
        r13 = zzafm.zzx(r6 << 3);
        goto L187
    L63:
        if (zzE(r12, r6, r2) == false) goto L194;
    L66:
        if (zzE(r12, r6, r2) == false) goto L194;
    L69:
        if (zzE(r12, r6, r2) == false) goto L194;
    L130:
        if (zzA(r12, r2) == false) goto L194;
    L133:
        if (zzA(r12, r2) == false) goto L194;
        r16 = zzait.zzd(r12, r8);
        goto L135
    L137:
        if (zzA(r12, r2) == false) goto L194;
        r17 = zzait.zzc(r12, r8);
        goto L139
    L141:
        if (zzA(r12, r2) == false) goto L194;
    L144:
        if (zzA(r12, r2) == false) goto L194;
    L147:
        if (zzA(r12, r2) == false) goto L194;
    L177:
        r19 = zzait.zzc(r12, r8);
        goto L178
    L150:
        if (zzA(r12, r2) == false) goto L194;
        r21 = zzait.zzc(r12, r8);
        goto L152
    L154:
        if (zzA(r12, r2) == false) goto L194;
    L158:
        if (zzA(r12, r2) == false) goto L194;
    L161:
        if (zzA(r12, r2) == false) goto L194;
        r22 = zzait.zzf(r12, r8);
        if ((r22 instanceof zzafe) == false) goto L165;
    L167:
        if (zzA(r12, r2) == false) goto L194;
    L170:
        if (zzA(r12, r2) == false) goto L194;
    L173:
        if (zzA(r12, r2) == false) goto L194;
    L176:
        if (zzA(r12, r2) == false) goto L194;
    L181:
        if (zzA(r12, r2) == false) goto L194;
    L185:
        r26 = zzait.zzd(r12, r8);
        goto L186
    L184:
        if (zzA(r12, r2) == false) goto L194;
    L189:
        if (zzA(r12, r2) == false) goto L194;
    L192:
        if (zzA(r12, r2) == true) goto L193;
    L194:
        r2 = r2 + 3;
        goto L6
    L10:
        if (r5 > zzafu.zzW.zza()) goto L12;
        int r27 = this.zzc[r2 + 2];
        goto L12
    L195:
        zzaij r1 = this.zzk;
        return r3 + r1.zza(r1.zzc(r12));
    L197:
        return zzl(r12);
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final int zzb(Object r10) {
        int r0 = this.zzc.length;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L82;
        int r3 = zzp(r1);
        int r4 = this.zzc[r1];
        long r5 = 1048575 & r3;
        int r7 = 37;
        switch(zzo(r3)) {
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
        Object r6 = zzait.zzf(r10, r5);
        if (r6 != null) goto L68;
    L69:
        r2 = (r2 * 53) + r7;
    L68:
        r7 = r6.hashCode();
    L64:
        int r8 = r2 * 53;
        Object r9 = zzait.zzf(r10, r5);
    L65:
        int r11 = r9.hashCode();
    L77:
        r2 = r8 + r11;
        goto L81
    L66:
        r6 = zzait.zzf(r10, r5);
        if (r6 == null) goto L69;
    L70:
        r8 = r2 * 53;
        r11 = ((String) zzait.zzf(r10, r5)).hashCode();
        goto L77
    L71:
        r8 = r2 * 53;
        boolean r12 = zzait.zzw(r10, r5);
    L72:
        r11 = zzagi.zza(r12);
        goto L77
    L73:
        r8 = r2 * 53;
        r11 = zzait.zzc(r10, r5);
        goto L77
    L74:
        int r13 = r2 * 53;
        long r14 = zzait.zzd(r10, r5);
    L80:
        byte[] r15 = zzagi.zzd;
        r2 = r13 + ((int) (r14 ^ (r14 >>> 32)));
        goto L81
    L75:
        r8 = r2 * 53;
        float r16 = zzait.zzb(r10, r5);
    L76:
        r11 = Float.floatToIntBits(r16);
        goto L77
    L78:
        r13 = r2 * 53;
        double r17 = zzait.zza(r10, r5);
    L79:
        r14 = Double.doubleToLongBits(r17);
        goto L80
    L8:
        if (zzE(r10, r4, r1) == false) goto L81;
    L33:
        r9 = zzait.zzf(r10, r5);
        r8 = r2 * 53;
        goto L65
    L11:
        if (zzE(r10, r4, r1) == false) goto L81;
    L54:
        r13 = r2 * 53;
        r14 = zzq(r10, r5);
        goto L80
    L14:
        if (zzE(r10, r4, r1) == false) goto L81;
    L48:
        r8 = r2 * 53;
        r11 = zzm(r10, r5);
        goto L77
    L17:
        if (zzE(r10, r4, r1) == false) goto L81;
    L20:
        if (zzE(r10, r4, r1) == false) goto L81;
    L23:
        if (zzE(r10, r4, r1) == false) goto L81;
    L26:
        if (zzE(r10, r4, r1) == false) goto L81;
    L29:
        if (zzE(r10, r4, r1) == false) goto L81;
    L32:
        if (zzE(r10, r4, r1) == false) goto L81;
    L35:
        if (zzE(r10, r4, r1) == false) goto L81;
    L38:
        if (zzE(r10, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r12 = zzF(r10, r5);
        goto L72
    L41:
        if (zzE(r10, r4, r1) == false) goto L81;
    L44:
        if (zzE(r10, r4, r1) == false) goto L81;
    L47:
        if (zzE(r10, r4, r1) == false) goto L81;
    L50:
        if (zzE(r10, r4, r1) == false) goto L81;
    L53:
        if (zzE(r10, r4, r1) == false) goto L81;
    L56:
        if (zzE(r10, r4, r1) == false) goto L81;
        r8 = r2 * 53;
        r16 = zzk(r10, r5);
        goto L76
    L59:
        if (zzE(r10, r4, r1) == false) goto L81;
        r13 = r2 * 53;
        r17 = zzj(r10, r5);
    L81:
        r1 = r1 + 3;
        goto L3
    L82:
        int r18 = (r2 * 53) + this.zzk.zzc(r10).hashCode();
        if (this.zzf == true) goto L85;
        return r18;
    L85:
        this.zzl.zza(r10);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final Object zzc() {
        return ((zzafz) this.zze).zzy();
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zzd(Object r8) {
        if (zzD(r8) == true) goto L5;
        return;
    L5:
        int r1 = 0;
        if ((r8 instanceof zzafz) == false) goto L8;
        zzafz r0 = (zzafz) r8;
        r0.zzJ(Integer.MAX_VALUE);
        r0.zza = 0;
        r0.zzH();
    L8:
        int r2 = this.zzc.length;
    L9:
        if (r1 >= r2) goto L29;
        int r3 = zzp(r1);
        int r4 = 1048575 & r3;
        int r5 = zzo(r3);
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
        ((zzahb) r9).zzb();
        r7.putObject(r8, r6, r9);
        goto L28
    L21:
        this.zzj.zza(r8, r6);
    L28:
        r1 = r1 + 3;
    L23:
        if (zzE(r8, this.zzc[r1], r1) == false) goto L28;
    L27:
        zzr(r1).zzd(zzb.getObject(r8, r6));
    L26:
        if (zzA(r8, r1) == false) goto L28;
    L29:
        this.zzk.zze(r8);
        if (this.zzf == false) goto L41;
        this.zzl.zzb(r8);
        return;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zze(Object r7, Object r8) {
        if (zzD(r7) == false) goto L82;
        r8.getClass();
        int r0 = 0;
    L6:
        if (r0 >= this.zzc.length) goto L76;
        int r1 = zzp(r0);
        int r3 = this.zzc[r0];
        long r4 = 1048575 & r1;
        switch(zzo(r1)) {
            case 0: goto L72;
            case 1: goto L69;
            case 2: goto L66;
            case 3: goto L63;
            case 4: goto L60;
            case 5: goto L57;
            case 6: goto L54;
            case 7: goto L51;
            case 8: goto L48;
            case 9: goto L46;
            case 10: goto L44;
            case 11: goto L41;
            case 12: goto L38;
            case 13: goto L35;
            case 14: goto L32;
            case 15: goto L29;
            case 16: goto L26;
            case 17: goto L46;
            case 18: goto L24;
            case 19: goto L24;
            case 20: goto L24;
            case 21: goto L24;
            case 22: goto L24;
            case 23: goto L24;
            case 24: goto L24;
            case 25: goto L24;
            case 26: goto L24;
            case 27: goto L24;
            case 28: goto L24;
            case 29: goto L24;
            case 30: goto L24;
            case 31: goto L24;
            case 32: goto L24;
            case 33: goto L24;
            case 34: goto L24;
            case 35: goto L24;
            case 36: goto L24;
            case 37: goto L24;
            case 38: goto L24;
            case 39: goto L24;
            case 40: goto L24;
            case 41: goto L24;
            case 42: goto L24;
            case 43: goto L24;
            case 44: goto L24;
            case 45: goto L24;
            case 46: goto L24;
            case 47: goto L24;
            case 48: goto L24;
            case 49: goto L24;
            case 50: goto L17;
            case 51: goto L15;
            case 52: goto L15;
            case 53: goto L15;
            case 54: goto L15;
            case 55: goto L15;
            case 56: goto L15;
            case 57: goto L15;
            case 58: goto L15;
            case 59: goto L15;
            case 60: goto L13;
            case 61: goto L11;
            case 62: goto L11;
            case 63: goto L11;
            case 64: goto L11;
            case 65: goto L11;
            case 66: goto L11;
            case 67: goto L11;
            case 68: goto L13;
            default: goto L75;
        };
    L13:
        zzv(r7, r8, r0);
        goto L75
    L17:
        int r2 = zzahu.zza;
        zzahb r5 = (zzahb) zzait.zzf(r7, r4);
        zzahb r6 = (zzahb) zzait.zzf(r8, r4);
        if (r6.isEmpty() == false) goto L20;
    L23:
        zzait.zzs(r7, r4, r5);
        goto L75
    L20:
        if (r5.zzd() == true) goto L22;
        r5 = r5.zza();
    L22:
        r5.zzc(r6);
        goto L23
    L24:
        this.zzj.zzb(r7, r8, r4);
        goto L75
    L46:
        zzu(r7, r8, r0);
        goto L75
    L11:
        if (zzE(r8, r3, r0) == false) goto L75;
    L16:
        zzait.zzs(r7, r4, zzait.zzf(r8, r4));
        zzx(r7, r3, r0);
        goto L75
    L15:
        if (zzE(r8, r3, r0) == false) goto L75;
    L26:
        if (zzA(r8, r0) == false) goto L75;
    L67:
        zzait.zzr(r7, r4, zzait.zzd(r8, r4));
    L74:
        zzw(r7, r0);
        goto L75
    L29:
        if (zzA(r8, r0) == false) goto L75;
    L61:
        zzait.zzq(r7, r4, zzait.zzc(r8, r4));
        goto L74
    L32:
        if (zzA(r8, r0) == false) goto L75;
    L35:
        if (zzA(r8, r0) == false) goto L75;
    L38:
        if (zzA(r8, r0) == false) goto L75;
    L41:
        if (zzA(r8, r0) == false) goto L75;
    L44:
        if (zzA(r8, r0) == false) goto L75;
    L49:
        zzait.zzs(r7, r4, zzait.zzf(r8, r4));
        goto L74
    L48:
        if (zzA(r8, r0) == false) goto L75;
    L51:
        if (zzA(r8, r0) == false) goto L75;
        zzait.zzm(r7, r4, zzait.zzw(r8, r4));
        goto L74
    L54:
        if (zzA(r8, r0) == false) goto L75;
    L57:
        if (zzA(r8, r0) == false) goto L75;
    L60:
        if (zzA(r8, r0) == false) goto L75;
    L63:
        if (zzA(r8, r0) == false) goto L75;
    L66:
        if (zzA(r8, r0) == false) goto L75;
    L69:
        if (zzA(r8, r0) == false) goto L75;
        zzait.zzp(r7, r4, zzait.zzb(r8, r4));
        goto L74
    L72:
        if (zzA(r8, r0) == false) goto L75;
        zzait.zzo(r7, r4, zzait.zza(r8, r4));
    L75:
        r0 = r0 + 3;
        goto L6
    L76:
        zzahu.zzB(this.zzk, r7, r8);
        if (this.zzf == true) goto L79;
        return;
    L79:
        this.zzl.zza(r8);
        throw null;
    L82:
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(r7)));
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final void zzf(Object r17, zzaja r18) throws IOException {
        int r7 = 1048575;
        if (this.zzg == false) goto L172;
        if (this.zzf == true) goto L169;
        int r3 = this.zzc.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L167;
        int r8 = zzp(r4);
        int r9 = this.zzc[r4];
        switch(zzo(r8)) {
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
        zzy(r18, r9, zzait.zzf(r17, r8 & 1048575), r4);
        goto L166
    L66:
        zzahu.zzK(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, zzr(r4));
        goto L166
    L67:
        zzahu.zzR(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L68:
        zzahu.zzQ(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L69:
        zzahu.zzP(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L70:
        zzahu.zzO(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L71:
        zzahu.zzG(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L72:
        zzahu.zzT(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L73:
        zzahu.zzD(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L74:
        zzahu.zzH(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L75:
        zzahu.zzI(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L76:
        zzahu.zzL(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L77:
        zzahu.zzU(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L78:
        zzahu.zzM(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L79:
        zzahu.zzJ(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L80:
        zzahu.zzF(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, true);
        goto L166
    L81:
        zzahu.zzR(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L82:
        zzahu.zzQ(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L83:
        zzahu.zzP(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L84:
        zzahu.zzO(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L85:
        zzahu.zzG(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L86:
        zzahu.zzT(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L87:
        zzahu.zzE(r9, (List) zzait.zzf(r17, r8 & 1048575), r18);
        goto L166
    L88:
        zzahu.zzN(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, zzr(r4));
        goto L166
    L89:
        zzahu.zzS(r9, (List) zzait.zzf(r17, r8 & 1048575), r18);
        goto L166
    L90:
        zzahu.zzD(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L91:
        zzahu.zzH(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L92:
        zzahu.zzI(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L93:
        zzahu.zzL(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L94:
        zzahu.zzU(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L95:
        zzahu.zzM(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L96:
        zzahu.zzJ(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L97:
        zzahu.zzF(r9, (List) zzait.zzf(r17, r8 & 1048575), r18, false);
        goto L166
    L12:
        if (zzE(r17, r9, r4) == false) goto L166;
    L100:
        r18.zzp(r9, zzait.zzf(r17, r8 & 1048575), zzr(r4));
        goto L166
    L15:
        if (zzE(r17, r9, r4) == false) goto L166;
        long r10 = zzq(r17, r8 & 1048575);
    L104:
        r18.zzB(r9, r10);
        goto L166
    L18:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r11 = zzm(r17, r8 & 1048575);
    L108:
        r18.zzz(r9, r11);
        goto L166
    L21:
        if (zzE(r17, r9, r4) == false) goto L166;
        long r12 = zzq(r17, r8 & 1048575);
    L112:
        r18.zzx(r9, r12);
        goto L166
    L24:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r13 = zzm(r17, r8 & 1048575);
    L116:
        r18.zzv(r9, r13);
        goto L166
    L27:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r14 = zzm(r17, r8 & 1048575);
    L120:
        r18.zzh(r9, r14);
        goto L166
    L30:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r15 = zzm(r17, r8 & 1048575);
    L124:
        r18.zzF(r9, r15);
        goto L166
    L33:
        if (zzE(r17, r9, r4) == false) goto L166;
    L127:
        r18.zzd(r9, (zzafe) zzait.zzf(r17, r8 & 1048575));
        goto L166
    L36:
        if (zzE(r17, r9, r4) == false) goto L166;
    L130:
        r18.zzu(r9, zzait.zzf(r17, r8 & 1048575), zzr(r4));
        goto L166
    L39:
        if (zzE(r17, r9, r4) == false) goto L166;
    L133:
        zzG(r9, zzait.zzf(r17, r8 & 1048575), r18);
        goto L166
    L42:
        if (zzE(r17, r9, r4) == false) goto L166;
        boolean r16 = zzF(r17, r8 & 1048575);
    L137:
        r18.zzb(r9, r16);
        goto L166
    L45:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r19 = zzm(r17, r8 & 1048575);
    L141:
        r18.zzj(r9, r19);
        goto L166
    L48:
        if (zzE(r17, r9, r4) == false) goto L166;
        long r110 = zzq(r17, r8 & 1048575);
    L145:
        r18.zzl(r9, r110);
        goto L166
    L51:
        if (zzE(r17, r9, r4) == false) goto L166;
        int r20 = zzm(r17, r8 & 1048575);
    L149:
        r18.zzq(r9, r20);
        goto L166
    L54:
        if (zzE(r17, r9, r4) == false) goto L166;
        long r111 = zzq(r17, r8 & 1048575);
    L153:
        r18.zzH(r9, r111);
        goto L166
    L57:
        if (zzE(r17, r9, r4) == false) goto L166;
        long r112 = zzq(r17, r8 & 1048575);
    L157:
        r18.zzs(r9, r112);
        goto L166
    L60:
        if (zzE(r17, r9, r4) == false) goto L166;
        float r21 = zzk(r17, r8 & 1048575);
    L161:
        r18.zzn(r9, r21);
        goto L166
    L63:
        if (zzE(r17, r9, r4) == false) goto L166;
        double r113 = zzj(r17, r8 & 1048575);
    L165:
        r18.zzf(r9, r113);
        goto L166
    L99:
        if (zzA(r17, r4) == false) goto L166;
    L102:
        if (zzA(r17, r4) == false) goto L166;
        r10 = zzait.zzd(r17, r8 & 1048575);
        goto L104
    L106:
        if (zzA(r17, r4) == false) goto L166;
        r11 = zzait.zzc(r17, r8 & 1048575);
        goto L108
    L110:
        if (zzA(r17, r4) == false) goto L166;
        r12 = zzait.zzd(r17, r8 & 1048575);
        goto L112
    L114:
        if (zzA(r17, r4) == false) goto L166;
        r13 = zzait.zzc(r17, r8 & 1048575);
        goto L116
    L118:
        if (zzA(r17, r4) == false) goto L166;
        r14 = zzait.zzc(r17, r8 & 1048575);
        goto L120
    L122:
        if (zzA(r17, r4) == false) goto L166;
        r15 = zzait.zzc(r17, r8 & 1048575);
        goto L124
    L126:
        if (zzA(r17, r4) == false) goto L166;
    L129:
        if (zzA(r17, r4) == false) goto L166;
    L132:
        if (zzA(r17, r4) == false) goto L166;
    L135:
        if (zzA(r17, r4) == false) goto L166;
        r16 = zzait.zzw(r17, r8 & 1048575);
        goto L137
    L139:
        if (zzA(r17, r4) == false) goto L166;
        r19 = zzait.zzc(r17, r8 & 1048575);
        goto L141
    L143:
        if (zzA(r17, r4) == false) goto L166;
        r110 = zzait.zzd(r17, r8 & 1048575);
        goto L145
    L147:
        if (zzA(r17, r4) == false) goto L166;
        r20 = zzait.zzc(r17, r8 & 1048575);
        goto L149
    L151:
        if (zzA(r17, r4) == false) goto L166;
        r111 = zzait.zzd(r17, r8 & 1048575);
        goto L153
    L155:
        if (zzA(r17, r4) == false) goto L166;
        r112 = zzait.zzd(r17, r8 & 1048575);
        goto L157
    L159:
        if (zzA(r17, r4) == false) goto L166;
        r21 = zzait.zzb(r17, r8 & 1048575);
        goto L161
    L163:
        if (zzA(r17, r4) == false) goto L166;
        r113 = zzait.zza(r17, r8 & 1048575);
    L166:
        r4 = r4 + 3;
    L167:
        zzaij r5 = this.zzk;
        r5.zzg(r5.zzc(r17), r18);
        return;
    L169:
        this.zzl.zza(r17);
        throw null;
    L172:
        if (this.zzf == true) goto L327;
        int r6 = this.zzc.length;
        Unsafe r22 = zzb;
        int r23 = 0;
        int r24 = 1048575;
        int r114 = 0;
    L174:
        if (r23 >= r6) goto L167;
        int r115 = zzp(r23);
        int[] r116 = this.zzc;
        int r117 = r116[r23];
        int r118 = zzo(r115);
        if (r118 > 17) goto L181;
        int r119 = r116[r23 + 2];
        int r120 = r119 & r7;
        if (r120 == r24) goto L180;
        r114 = r22.getInt(r17, r120);
        r24 = r120;
    L180:
        int r121 = 1 << (r119 >>> 20);
    L182:
        long r25 = r115 & r7;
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
        zzy(r18, r117, r22.getObject(r17, r25), r23);
        goto L326
    L240:
        zzahu.zzK(this.zzc[r23], (List) r22.getObject(r17, r25), r18, zzr(r23));
        goto L326
    L241:
        zzahu.zzR(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L242:
        zzahu.zzQ(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L243:
        zzahu.zzP(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L244:
        zzahu.zzO(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L245:
        zzahu.zzG(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L246:
        zzahu.zzT(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L247:
        zzahu.zzD(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L248:
        zzahu.zzH(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L249:
        zzahu.zzI(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L250:
        zzahu.zzL(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L251:
        zzahu.zzU(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L252:
        zzahu.zzM(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L253:
        zzahu.zzJ(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L254:
        zzahu.zzF(this.zzc[r23], (List) r22.getObject(r17, r25), r18, true);
        goto L326
    L255:
        zzahu.zzR(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L256:
        zzahu.zzQ(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L257:
        zzahu.zzP(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L258:
        zzahu.zzO(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L259:
        zzahu.zzG(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L260:
        zzahu.zzT(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L261:
        zzahu.zzE(this.zzc[r23], (List) r22.getObject(r17, r25), r18);
        goto L326
    L262:
        zzahu.zzN(this.zzc[r23], (List) r22.getObject(r17, r25), r18, zzr(r23));
        goto L326
    L263:
        zzahu.zzS(this.zzc[r23], (List) r22.getObject(r17, r25), r18);
        goto L326
    L264:
        zzahu.zzD(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L265:
        zzahu.zzH(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L266:
        zzahu.zzI(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L267:
        zzahu.zzL(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L268:
        zzahu.zzU(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L269:
        zzahu.zzM(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L270:
        zzahu.zzJ(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
        goto L326
    L271:
        zzahu.zzF(this.zzc[r23], (List) r22.getObject(r17, r25), r18, false);
    L326:
        r23 = r23 + 3;
        r7 = 1048575;
        goto L174
    L186:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzp(r117, r22.getObject(r17, r25), zzr(r23));
        goto L326
    L189:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzB(r117, zzq(r17, r25));
        goto L326
    L192:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzz(r117, zzm(r17, r25));
        goto L326
    L195:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzx(r117, zzq(r17, r25));
        goto L326
    L198:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzv(r117, zzm(r17, r25));
        goto L326
    L201:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzh(r117, zzm(r17, r25));
        goto L326
    L204:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzF(r117, zzm(r17, r25));
        goto L326
    L207:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzd(r117, (zzafe) r22.getObject(r17, r25));
        goto L326
    L210:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzu(r117, r22.getObject(r17, r25), zzr(r23));
        goto L326
    L213:
        if (zzE(r17, r117, r23) == false) goto L326;
        zzG(r117, r22.getObject(r17, r25), r18);
        goto L326
    L216:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzb(r117, zzF(r17, r25));
        goto L326
    L219:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzj(r117, zzm(r17, r25));
        goto L326
    L222:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzl(r117, zzq(r17, r25));
        goto L326
    L225:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzq(r117, zzm(r17, r25));
        goto L326
    L228:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzH(r117, zzq(r17, r25));
        goto L326
    L231:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzs(r117, zzq(r17, r25));
        goto L326
    L234:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzn(r117, zzk(r17, r25));
        goto L326
    L237:
        if (zzE(r17, r117, r23) == false) goto L326;
        r18.zzf(r117, zzj(r17, r25));
        goto L326
    L273:
        if ((r114 & r121) == 0) goto L326;
        r18.zzp(r117, r22.getObject(r17, r25), zzr(r23));
        goto L326
    L276:
        if ((r114 & r121) == 0) goto L326;
        r18.zzB(r117, r22.getLong(r17, r25));
        goto L326
    L279:
        if ((r114 & r121) == 0) goto L326;
        r18.zzz(r117, r22.getInt(r17, r25));
        goto L326
    L282:
        if ((r114 & r121) == 0) goto L326;
        r18.zzx(r117, r22.getLong(r17, r25));
        goto L326
    L285:
        if ((r114 & r121) == 0) goto L326;
        r18.zzv(r117, r22.getInt(r17, r25));
        goto L326
    L288:
        if ((r114 & r121) == 0) goto L326;
        r18.zzh(r117, r22.getInt(r17, r25));
        goto L326
    L291:
        if ((r114 & r121) == 0) goto L326;
        r18.zzF(r117, r22.getInt(r17, r25));
        goto L326
    L294:
        if ((r114 & r121) == 0) goto L326;
        r18.zzd(r117, (zzafe) r22.getObject(r17, r25));
        goto L326
    L297:
        if ((r114 & r121) == 0) goto L326;
        r18.zzu(r117, r22.getObject(r17, r25), zzr(r23));
        goto L326
    L300:
        if ((r114 & r121) == 0) goto L326;
        zzG(r117, r22.getObject(r17, r25), r18);
        goto L326
    L303:
        if ((r114 & r121) == 0) goto L326;
        r18.zzb(r117, zzait.zzw(r17, r25));
        goto L326
    L306:
        if ((r114 & r121) == 0) goto L326;
        r18.zzj(r117, r22.getInt(r17, r25));
        goto L326
    L309:
        if ((r114 & r121) == 0) goto L326;
        r18.zzl(r117, r22.getLong(r17, r25));
        goto L326
    L312:
        if ((r114 & r121) == 0) goto L326;
        r18.zzq(r117, r22.getInt(r17, r25));
        goto L326
    L315:
        if ((r114 & r121) == 0) goto L326;
        r18.zzH(r117, r22.getLong(r17, r25));
        goto L326
    L318:
        if ((r114 & r121) == 0) goto L326;
        r18.zzs(r117, r22.getLong(r17, r25));
        goto L326
    L321:
        if ((r114 & r121) == 0) goto L326;
        r18.zzn(r117, zzait.zzb(r17, r25));
        goto L326
    L324:
        if ((r114 & r121) == 0) goto L326;
        r18.zzf(r117, zzait.zza(r17, r25));
        goto L326
    L181:
        r121 = 0;
        goto L182
    L327:
        this.zzl.zza(r17);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final boolean zzg(Object r9, Object r10) {
        int r0 = this.zzc.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L108;
        int r3 = zzp(r2);
        long r5 = r3 & 1048575;
        switch(zzo(r3)) {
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
        long r4 = zzn(r2) & 1048575;
        if (zzait.zzc(r9, r4) != zzait.zzc(r10, r4)) goto L105;
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == true) goto L106;
    L105:
        return false;
    L13:
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == true) goto L106;
    L16:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == false) goto L105;
    L21:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzd(r9, r5) != zzait.zzd(r10, r5)) goto L105;
    L26:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L31:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzd(r9, r5) != zzait.zzd(r10, r5)) goto L105;
    L36:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L41:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L46:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L51:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == false) goto L105;
    L56:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == false) goto L105;
    L61:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzahu.zzV(zzait.zzf(r9, r5), zzait.zzf(r10, r5)) == false) goto L105;
    L66:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzw(r9, r5) != zzait.zzw(r10, r5)) goto L105;
    L71:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L76:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzd(r9, r5) != zzait.zzd(r10, r5)) goto L105;
    L81:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzc(r9, r5) != zzait.zzc(r10, r5)) goto L105;
    L86:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzd(r9, r5) != zzait.zzd(r10, r5)) goto L105;
    L91:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (zzait.zzd(r9, r5) != zzait.zzd(r10, r5)) goto L105;
    L96:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (Float.floatToIntBits(zzait.zzb(r9, r5)) != Float.floatToIntBits(zzait.zzb(r10, r5))) goto L105;
    L101:
        if (zzz(r9, r10, r2) == false) goto L105;
        if (Double.doubleToLongBits(zzait.zza(r9, r5)) != Double.doubleToLongBits(zzait.zza(r10, r5))) goto L105;
    L106:
        r2 = r2 + 3;
        goto L3
    L108:
        if (this.zzk.zzc(r9).equals(this.zzk.zzc(r10)) == true) goto L111;
        return false;
    L111:
        if (this.zzf == true) goto L114;
        return true;
    L114:
        this.zzl.zza(r9);
        this.zzl.zza(r10);
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzahs
    public final boolean zzh(Object r19) {
        int r0 = 1048575;
        int r1 = 0;
        int r10 = 0;
    L4:
        if (r10 >= this.zzi) goto L58;
        int r12 = this.zzh[r10];
        int r13 = this.zzc[r12];
        int r14 = zzp(r12);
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
        int r3 = zzo(r14);
        if (r3 == 9) goto L52;
        if (r3 == 17) goto L52;
        if (r3 != 27) goto L24;
    L42:
        List r5 = (List) zzait.zzf(r19, r14 & 1048575);
        if (r5.isEmpty() == true) goto L56;
        zzahs r6 = zzr(r12);
        int r7 = 0;
    L46:
        if (r7 >= r5.size()) goto L56;
        if (r6.zzh(r5.get(r7)) == false) goto L49;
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
        if (((zzahb) zzait.zzf(r19, r14 & 1048575)).isEmpty() == true) goto L56;
        zzaha r8 = (zzaha) zzs(r12);
        throw null;
    L38:
        if (zzE(r19, r13, r12) == false) goto L56;
        if (zzC(r19, r14, zzr(r12)) == true) goto L56;
        return false;
    L52:
        if (zzB(r19, r12, r16, r17, r15) == false) goto L56;
        if (zzC(r19, r14, zzr(r12)) == true) goto L56;
        return false;
    L14:
        if (zzB(r19, r12, r16, r17, r15) == true) goto L17;
        return false;
    L10:
        r16 = r0;
        r17 = r1;
        goto L12
    L58:
        if (this.zzf == true) goto L60;
        return true;
    L60:
        this.zzl.zza(r19);
        throw null;
    }
}
