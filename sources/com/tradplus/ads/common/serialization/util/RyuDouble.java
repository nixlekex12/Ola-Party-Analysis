package com.tradplus.ads.common.serialization.util;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class RyuDouble {
    private static final int[][] POW5_INV_SPLIT = null;
    private static final int[][] POW5_SPLIT = null;

    static {
        Class r2 = Integer.TYPE;
        POW5_SPLIT = (int[][]) Array.newInstance(r2, new int[]{326, 4});
        POW5_INV_SPLIT = (int[][]) Array.newInstance(r2, new int[]{291, 4});
        BigInteger r0 = BigInteger.ONE;
        BigInteger r3 = r0.shiftLeft(31).subtract(r0);
        BigInteger r1 = r0.shiftLeft(31).subtract(r0);
        int r4 = 0;
    L4:
        if (r4 >= 326) goto L27;
        BigInteger r5 = BigInteger.valueOf(5).pow(r4);
        int r6 = r5.bitLength();
        if (r4 != 0) goto L8;
        int r7 = 1;
    L9:
        if (r7 != r6) goto L26;
        if (r4 >= POW5_SPLIT.length) goto L16;
        int r8 = 0;
    L13:
        if (r8 >= 4) goto L16;
        POW5_SPLIT[r4][r8] = r5.shiftRight((r6 - 121) + ((3 - r8) * 31)).and(r3).intValue();
        r8 = r8 + 1;
    L16:
        if (r4 >= POW5_INV_SPLIT.length) goto L24;
        BigInteger r9 = BigInteger.ONE;
        BigInteger r10 = r9.shiftLeft(r6 + 121).divide(r5).add(r9);
        int r11 = 0;
    L18:
        if (r11 >= 4) goto L24;
        int[][] r12 = POW5_INV_SPLIT;
        if (r11 != 0) goto L22;
        r12[r4][r11] = r10.shiftRight((3 - r11) * 31).intValue();
    L23:
        r11 = r11 + 1;
        goto L18
    L22:
        r12[r4][r11] = r10.shiftRight((3 - r11) * 31).and(r1).intValue();
    L24:
        r4 = r4 + 1;
        goto L4
    L26:
        throw new IllegalStateException(r6 + " != " + r7);
    L8:
        r7 = (int) ((((((long) r4) * 23219280) + 10000000) - 1) / 10000000);
        goto L9
    }

    public RyuDouble() {
    }

    public static int toString(double r45, char[] r47, int r48) {
        if (Double.isNaN(r45) == false) goto L8;
        int r0 = r48 + 1;
        r47[r48] = 'N';
        int r1 = r0 + 1;
        r47[r0] = 'a';
        int r2 = r1 + 1;
        r47[r1] = 'N';
    L6:
        return r2 - r48;
    L8:
        if (r45 != Double.POSITIVE_INFINITY) goto L13;
        int r3 = r48 + 1;
        r47[r48] = 'I';
        int r4 = r3 + 1;
        r47[r3] = 'n';
        int r5 = r4 + 1;
        r47[r4] = 'f';
        int r6 = r5 + 1;
        r47[r5] = 'i';
        int r7 = r6 + 1;
        r47[r6] = 'n';
        int r8 = r7 + 1;
        r47[r7] = 'i';
        int r9 = r8 + 1;
        r47[r8] = 't';
        int r10 = r9 + 1;
        r47[r9] = 'y';
    L11:
        return r10 - r48;
    L13:
        if (r45 != Double.NEGATIVE_INFINITY) goto L15;
        int r11 = r48 + 1;
        r47[r48] = '-';
        int r12 = r11 + 1;
        r47[r11] = 'I';
        int r13 = r12 + 1;
        r47[r12] = 'n';
        int r14 = r13 + 1;
        r47[r13] = 'f';
        int r15 = r14 + 1;
        r47[r14] = 'i';
        int r16 = r15 + 1;
        r47[r15] = 'n';
        int r17 = r16 + 1;
        r47[r16] = 'i';
        int r18 = r17 + 1;
        r47[r17] = 't';
        r2 = r18 + 1;
        r47[r18] = 'y';
        goto L6
    L15:
        long r19 = Double.doubleToLongBits(r45);
        if (r19 != 0) goto L19;
        int r20 = r48 + 1;
        r47[r48] = '0';
        int r21 = r20 + 1;
        r47[r20] = '.';
        r2 = r21 + 1;
        r47[r21] = '0';
        goto L6
    L19:
        if (r19 != Long.MIN_VALUE) goto L21;
        int r22 = r48 + 1;
        r47[r48] = '-';
        int r23 = r22 + 1;
        r47[r22] = '0';
        int r24 = r23 + 1;
        r47[r23] = '.';
        r10 = r24 + 1;
        r47[r24] = '0';
        goto L11
    L21:
        int r25 = (int) ((r19 >>> 52) & 2047);
        long r26 = r19 & 4503599627370495L;
        if (r25 != 0) goto L24;
        int r27 = -1074;
    L26:
        if (r19 >= 0) goto L28;
        boolean r28 = true;
    L30:
        if ((r26 & 1) != 0) goto L32;
        boolean r110 = true;
    L33:
        long r111 = 4 * r26;
        long r112 = r111 + 2;
        if (r26 != 4503599627370496L) goto L38;
        if (r25 <= 1) goto L38;
        int r29 = 0;
    L39:
        long r113 = (r111 - 1) - ((long) r29);
        int r30 = r27 - 2;
        if (r30 < 0) goto L119;
        int r31 = Math.max(0, ((int) ((((long) r30) * 3010299) / 10000000)) - 1);
        if (r31 != 0) goto L44;
        int r32 = 1;
    L45:
        int r33 = ((((-r30) + r31) + ((r32 + 122) - 1)) - 93) - 21;
        if (r33 < 0) goto L118;
        int[] r34 = POW5_INV_SPLIT[r31];
        long r210 = r111 >>> 31;
        long r211 = r111 & 2147483647L;
        int r35 = r34[0];
        boolean r36 = r28;
        long r37 = ((long) r35) * r210;
        int r114 = r34[1];
        long r115 = ((long) r114) * r210;
        int r116 = r34[2];
        long r38 = ((long) r116) * r210;
        int r39 = r34[3];
        boolean r310 = r110;
        long r212 = r210 * ((long) r39);
        long r40 = ((((((((((((r211 * ((long) r39)) >>> 31) + (((long) r116) * r211)) + r212) >>> 31) + (((long) r114) * r211)) + r38) >>> 31) + (((long) r35) * r211)) + r115) >>> 21) + (r37 << 10)) >>> r33;
        long r41 = r112 >>> 31;
        long r42 = r112 & 2147483647L;
        long r43 = ((long) r35) * r41;
        long r44 = ((long) r114) * r41;
        long r311 = r40;
        long r117 = ((long) r116) * r41;
        int r46 = r31;
        long r49 = r41 * ((long) r39);
        long r50 = ((((((((((((r42 * ((long) r39)) >>> 31) + (((long) r116) * r42)) + r49) >>> 31) + (((long) r114) * r42)) + r117) >>> 31) + (((long) r35) * r42)) + r44) >>> 21) + (r43 << 10)) >>> r33;
        long r51 = r113 >>> 31;
        long r52 = r113 & 2147483647L;
        long r53 = ((long) r35) * r51;
        long r118 = ((long) r114) * r51;
        long r54 = ((long) r116) * r51;
        long r55 = r51 * ((long) r39);
        long r56 = ((((((((((((r52 * ((long) r39)) >>> 31) + (((long) r116) * r52)) + r55) >>> 31) + (((long) r114) * r52)) + r54) >>> 31) + (((long) r35) * r52)) + r118) >>> 21) + (r53 << 10)) >>> r33;
        if (r46 > 21) goto L114;
        long r119 = r111 % 5;
        long r57 = 0;
        if (r119 != 0) goto L71;
        if (r119 == 0) goto L54;
        int r58 = 0;
    L69:
        if (r58 < r46) goto L114;
        r46 = r46;
        boolean r59 = false;
        boolean r60 = true;
    L116:
        long r61 = r56;
        long r62 = r50;
    L140:
        long r120 = 100;
        if (r62 < 1000000000000000000L) goto L144;
        int r63 = 19;
    L195:
        int r64 = (r46 + r63) - 1;
        if (r64 >= (-3)) goto L198;
    L201:
        boolean r65 = true;
    L202:
        if (r59 == true) goto L220;
        if (r60 == true) goto L220;
        int r66 = 0;
        int r67 = 0;
    L206:
        long r121 = r62 / 10;
        long r122 = r61 / 10;
        if (r121 <= r122) goto L214;
        if (r62 >= 100) goto L212;
        if (r65 == true) goto L214;
    L212:
        r67 = (int) (r311 % 10);
        r311 = r311 / 10;
        r66 = r66 + 1;
        r62 = r121;
        r61 = r122;
    L214:
        if (r311 == r61) goto L218;
        if (r67 >= 5) goto L218;
        int r68 = 0;
    L219:
        long r312 = r311 + ((long) r68);
    L262:
        int r69 = r63 - r66;
        if (r36 == false) goto L265;
        int r70 = r48 + 1;
        r47[r48] = '-';
    L266:
        if (r65 == false) goto L284;
        int r123 = 0;
    L269:
        if (r123 >= (r69 - 1)) goto L271;
        int r71 = (int) (r312 % 10);
        r312 = r312 / 10;
        r47[(r70 + r69) - r123] = (char) (r71 + 48);
        r123 = r123 + 1;
        goto L269
    L271:
        r47[r70] = (char) ((r312 % 10) + 48);
        r47[r70 + 1] = '.';
        int r72 = r70 + (r69 + 1);
        if (r69 != 1) goto L274;
        r47[r72] = '0';
        r72 = r72 + 1;
    L274:
        int r73 = r72 + 1;
        r47[r72] = 'E';
        if (r64 >= 0) goto L278;
        r47[r73] = '-';
        r64 = -r64;
        r73 = r73 + 1;
    L278:
        if (r64 < 100) goto L280;
        int r74 = r73 + 1;
        int r75 = 48;
        r47[r73] = (char) ((r64 / 100) + 48);
        r64 = r64 % 100;
        r73 = r74 + 1;
        r47[r74] = (char) ((r64 / 10) + 48);
    L283:
        r2 = r73 + 1;
        r47[r73] = (char) ((r64 % 10) + r75);
        goto L6
    L280:
        r75 = 48;
        if (r64 < 10) goto L283;
        r47[r73] = (char) ((r64 / 10) + 48);
        r73 = r73 + 1;
        goto L283
    L284:
        char r76 = '0';
        if (r64 >= 0) goto L292;
        int r77 = r70 + 1;
        r47[r70] = '0';
        int r78 = r77 + 1;
        r47[r77] = '.';
        int r79 = -1;
    L287:
        if (r79 <= r64) goto L289;
        r47[r78] = r76;
        r79 = r79 - 1;
        r78 = r78 + 1;
        r76 = '0';
        goto L287
    L289:
        int r80 = r78;
        int r124 = 0;
    L290:
        if (r124 >= r69) goto L310;
        r47[((r78 + r69) - r124) - 1] = (char) ((r312 % 10) + 48);
        r312 = r312 / 10;
        r80 = r80 + 1;
        r124 = r124 + 1;
    L310:
        return r80 - r48;
    L292:
        int r81 = r64 + 1;
        if (r81 < r69) goto L301;
        int r125 = 0;
    L295:
        if (r125 >= r69) goto L297;
        r47[((r70 + r69) - r125) - 1] = (char) ((r312 % 10) + 48);
        r312 = r312 / 10;
        r125 = r125 + 1;
        goto L295
    L297:
        int r82 = r70 + r69;
    L298:
        if (r69 >= r81) goto L300;
        r47[r82] = '0';
        r69 = r69 + 1;
        r82 = r82 + 1;
        goto L298
    L300:
        int r83 = r82 + 1;
        r47[r82] = '.';
        r47[r83] = '0';
        r80 = r83 + 1;
        goto L310
    L301:
        int r84 = r70 + 1;
        int r126 = 0;
    L302:
        if (r126 >= r69) goto L308;
        if (((r69 - r126) - 1) != r64) goto L307;
        r47[((r84 + r69) - r126) - 1] = '.';
        r84 = r84 - 1;
    L307:
        r47[((r84 + r69) - r126) - 1] = (char) ((r312 % 10) + 48);
        r312 = r312 / 10;
        r126 = r126 + 1;
        goto L302
    L308:
        r80 = r70 + (r69 + 1);
        goto L310
    L265:
        r70 = r48;
    L218:
        r68 = 1;
    L220:
        boolean r127 = r59;
        boolean r128 = r60;
        int r85 = 0;
        int r86 = 0;
    L221:
        long r129 = r62 / 10;
        long r130 = r61 / 10;
        if (r129 <= r130) goto L236;
        if (r62 >= 100) goto L228;
        if (r65 == true) goto L236;
    L228:
        if ((r61 % 10) != 0) goto L230;
        boolean r87 = true;
    L231:
        r127 = r127 & r87;
        if (r85 != 0) goto L234;
        boolean r88 = true;
    L235:
        r128 = r128 & r88;
        r85 = (int) (r311 % 10);
        r311 = r311 / 10;
        r86 = r86 + 1;
        r62 = r129;
        r61 = r130;
        goto L221
    L234:
        r88 = false;
        goto L235
    L230:
        r87 = false;
    L236:
        if (r127 == false) goto L248;
        if (r310 == false) goto L248;
    L239:
        if ((r61 % 10) != 0) goto L248;
        if (r62 >= r120) goto L244;
        if (r65 == true) goto L248;
    L244:
        if (r85 != 0) goto L246;
        boolean r89 = true;
    L247:
        r128 = r128 & r89;
        r85 = (int) (r311 % 10);
        r62 = r62 / 10;
        r311 = r311 / 10;
        r61 = r61 / 10;
        r86 = r86 + 1;
        r120 = 100;
        goto L239
    L246:
        r89 = false;
    L248:
        if (r128 == false) goto L253;
        if (r85 != 5) goto L253;
        if ((r311 % 2) != 0) goto L253;
        int r90 = 4;
    L255:
        if (r311 != r61) goto L258;
        if (r127 == false) goto L259;
        if (r310 == true) goto L258;
    L259:
        int r91 = 1;
    L261:
        r312 = r311 + ((long) r91);
        r66 = r86;
    L258:
        if (r90 >= 5) goto L259;
        r91 = 0;
    L253:
        r90 = r85;
        goto L255
    L198:
        if (r64 >= 7) goto L201;
        r65 = false;
        goto L202
    L144:
        if (r62 < 100000000000000000L) goto L147;
        r63 = 18;
        goto L195
    L147:
        if (r62 < 10000000000000000L) goto L150;
        r63 = 17;
        goto L195
    L150:
        if (r62 < 1000000000000000L) goto L153;
        r63 = 16;
        goto L195
    L153:
        if (r62 < 100000000000000L) goto L156;
        r63 = 15;
        goto L195
    L156:
        if (r62 < 10000000000000L) goto L159;
        r63 = 14;
        goto L195
    L159:
        if (r62 < 1000000000000L) goto L162;
        r63 = 13;
        goto L195
    L162:
        if (r62 < 100000000000L) goto L165;
        r63 = 12;
        goto L195
    L165:
        if (r62 < 10000000000L) goto L168;
        r63 = 11;
        goto L195
    L168:
        if (r62 < 1000000000) goto L171;
        r63 = 10;
        goto L195
    L171:
        if (r62 < 100000000) goto L174;
        r63 = 9;
        goto L195
    L174:
        if (r62 < 10000000) goto L177;
        r63 = 8;
        goto L195
    L177:
        if (r62 < 1000000) goto L180;
        r63 = 7;
        goto L195
    L180:
        if (r62 < 100000) goto L183;
        r63 = 6;
        goto L195
    L183:
        if (r62 < 10000) goto L186;
        r63 = 5;
        goto L195
    L186:
        if (r62 < 1000) goto L189;
        r63 = 4;
        goto L195
    L189:
        if (r62 < 100) goto L192;
        r63 = 3;
        goto L195
    L192:
        if (r62 < 10) goto L194;
        r63 = 2;
        goto L195
    L194:
        r63 = 1;
        goto L195
    L54:
        if ((r111 % 25) == 0) goto L57;
        r58 = 1;
        goto L69
    L57:
        if ((r111 % 125) == 0) goto L60;
        r58 = 2;
        goto L69
    L60:
        if ((r111 % 625) == 0) goto L62;
        r58 = 3;
        goto L69
    L62:
        long r131 = r111 / 625;
        r58 = 4;
    L64:
        if (r131 <= r57) goto L69;
        if ((r131 % 5) != r57) goto L69;
        r131 = r131 / 5;
        r58 = r58 + 1;
        r57 = 0;
        goto L64
    L71:
        if (r310 == false) goto L93;
        long r92 = 0;
        if ((r113 % 5) == 0) goto L76;
        int r93 = 0;
    L91:
        if (r93 < r46) goto L114;
        r59 = true;
    L115:
        r60 = false;
        goto L116
    L76:
        if ((r113 % 25) == 0) goto L79;
        r93 = 1;
        goto L91
    L79:
        if ((r113 % 125) == 0) goto L82;
        r93 = 2;
        goto L91
    L82:
        if ((r113 % 625) == 0) goto L84;
        r93 = 3;
        goto L91
    L84:
        long r132 = r113 / 625;
        r93 = 4;
    L86:
        if (r132 <= r92) goto L91;
        if ((r132 % 5) != r92) goto L91;
        r132 = r132 / 5;
        r93 = r93 + 1;
        r92 = 0;
        goto L86
    L93:
        long r94 = 0;
        if ((r112 % 5) == 0) goto L97;
        int r95 = 0;
    L112:
        if (r95 < r46) goto L114;
        r59 = false;
        r60 = false;
        r46 = r46;
        r61 = r56;
        r62 = r50 - 1;
        goto L140
    L97:
        if ((r112 % 25) == 0) goto L100;
        r95 = 1;
        goto L112
    L100:
        if ((r112 % 125) == 0) goto L103;
        r95 = 2;
        goto L112
    L103:
        if ((r112 % 625) == 0) goto L105;
        r95 = 3;
        goto L112
    L105:
        long r133 = r112 / 625;
        r95 = 4;
    L107:
        if (r133 <= r94) goto L112;
        if ((r133 % 5) != r94) goto L112;
        r133 = r133 / 5;
        r95 = r95 + 1;
        r94 = 0;
    L114:
        r59 = false;
        goto L115
    L118:
        throw new IllegalArgumentException("" + r33);
    L44:
        r32 = (int) ((((((long) r31) * 23219280) + 10000000) - 1) / 10000000);
        goto L45
    L119:
        r36 = r28;
        r310 = r110;
        int r96 = -r30;
        int r97 = Math.max(0, ((int) ((((long) r96) * 6989700) / 10000000)) - 1);
        int r98 = r96 - r97;
        if (r98 != 0) goto L122;
        int r99 = 1;
    L123:
        int r100 = ((r97 - (r99 - 121)) - 93) - 21;
        if (r100 < 0) goto L312;
        int[] r101 = POW5_SPLIT[r98];
        long r102 = r111 >>> 31;
        long r103 = r111 & 2147483647L;
        int r134 = r101[0];
        long r135 = ((long) r134) * r102;
        int r104 = r101[1];
        long r105 = ((long) r104) * r102;
        int r213 = r29;
        int r106 = r101[2];
        long r136 = ((long) r106) * r102;
        int r107 = r101[3];
        long r108 = r102 * ((long) r107);
        long r109 = ((((((((((((r103 * ((long) r107)) >>> 31) + (((long) r106) * r103)) + r108) >>> 31) + (((long) r104) * r103)) + r136) >>> 31) + (((long) r134) * r103)) + r105) >>> 21) + (r135 << 10)) >>> r100;
        long r137 = r112 >>> 31;
        long r138 = r112 & 2147483647L;
        long r139 = ((long) r134) * r137;
        long r140 = ((long) r104) * r137;
        long r141 = ((long) r106) * r137;
        long r142 = r137 * ((long) r107);
        long r143 = ((((((((((((r138 * ((long) r107)) >>> 31) + (((long) r106) * r138)) + r142) >>> 31) + (((long) r104) * r138)) + r141) >>> 31) + (((long) r134) * r138)) + r140) >>> 21) + (r139 << 10)) >>> r100;
        long r144 = r113 >>> 31;
        long r145 = r113 & 2147483647L;
        long r146 = ((long) r134) * r145;
        long r147 = ((long) r104) * r144;
        long r148 = ((long) r104) * r145;
        long r149 = ((long) r106) * r144;
        long r150 = ((r145 * ((long) r107)) >>> 31) + (((long) r106) * r145);
        long r151 = (((((((((r150 + (r144 * ((long) r107))) >>> 31) + r148) + r149) >>> 31) + r146) + r147) >>> 21) + ((((long) r134) * r144) << 10)) >>> r100;
        int r152 = r97 + r30;
        boolean r153 = true;
        if (r97 > 1) goto L133;
        if (r310 == true) goto L129;
        long r154 = r143 - 1;
        r311 = r109;
        r60 = true;
        r46 = r152;
        r61 = r151;
        r62 = r154;
        r59 = false;
        goto L140
    L129:
        if (r213 == 1) goto L137;
    L136:
        r153 = false;
    L137:
        boolean r155 = true;
    L139:
        r59 = r153;
        r60 = r155;
        r311 = r109;
        r46 = r152;
        r61 = r151;
        r62 = r143;
        goto L140
    L133:
        if (r97 < 63) goto L135;
    L138:
        r153 = false;
        r155 = false;
        goto L139
    L135:
        if ((r111 & ((1 << (r97 - 1)) - 1)) != 0) goto L138;
    L312:
        throw new IllegalArgumentException("" + r100);
    L122:
        r99 = (int) ((((((long) r98) * 23219280) + 10000000) - 1) / 10000000);
    L38:
        r29 = 1;
        goto L39
    L32:
        r110 = false;
        goto L33
    L28:
        r28 = false;
        goto L30
    L24:
        r27 = (r25 - 1023) - 52;
        r26 = r26 | 4503599627370496L;
        goto L26
    }

    public static String toString(double r2) {
        char[] r0 = new char[24];
        return new String(r0, 0, toString(r2, r0, 0));
    }
}
