package com.tradplus.ads.common.serialization.util;

/* JADX INFO: loaded from: classes4.dex */
public final class RyuFloat {
    private static final int[][] POW5_INV_SPLIT = null;
    private static final int[][] POW5_SPLIT = null;

    static {
        POW5_SPLIT = new int[][]{new int[]{536870912, 0}, new int[]{671088640, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{1000000000, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, 1073741824}, new int[]{762939453, 268435456}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};
        POW5_INV_SPLIT = new int[][]{new int[]{268435456, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};
    }

    public RyuFloat() {
    }

    public static int toString(float r32, char[] r33, int r34) {
        if (Float.isNaN(r32) == false) goto L8;
        int r0 = r34 + 1;
        r33[r34] = 'N';
        int r2 = r0 + 1;
        r33[r0] = 'a';
        int r1 = r2 + 1;
        r33[r2] = 'N';
    L6:
        return r1 - r34;
    L8:
        if (r32 != Float.POSITIVE_INFINITY) goto L12;
        int r3 = r34 + 1;
        r33[r34] = 'I';
        int r4 = r3 + 1;
        r33[r3] = 'n';
        int r5 = r4 + 1;
        r33[r4] = 'f';
        int r6 = r5 + 1;
        r33[r5] = 'i';
        int r7 = r6 + 1;
        r33[r6] = 'n';
        int r8 = r7 + 1;
        r33[r7] = 'i';
        int r9 = r8 + 1;
        r33[r8] = 't';
        r33[r9] = 'y';
        return (r9 + 1) - r34;
    L12:
        if (r32 != Float.NEGATIVE_INFINITY) goto L14;
        int r10 = r34 + 1;
        r33[r34] = '-';
        int r11 = r10 + 1;
        r33[r10] = 'I';
        int r12 = r11 + 1;
        r33[r11] = 'n';
        int r13 = r12 + 1;
        r33[r12] = 'f';
        int r14 = r13 + 1;
        r33[r13] = 'i';
        int r15 = r14 + 1;
        r33[r14] = 'n';
        int r16 = r15 + 1;
        r33[r15] = 'i';
        int r17 = r16 + 1;
        r33[r16] = 't';
        r1 = r17 + 1;
        r33[r17] = 'y';
        goto L6
    L14:
        int r18 = Float.floatToIntBits(r32);
        if (r18 != 0) goto L18;
        int r19 = r34 + 1;
        r33[r34] = '0';
        int r20 = r19 + 1;
        r33[r19] = '.';
        r1 = r20 + 1;
        r33[r20] = '0';
        goto L6
    L18:
        if (r18 != Integer.MIN_VALUE) goto L21;
        int r21 = r34 + 1;
        r33[r34] = '-';
        int r22 = r21 + 1;
        r33[r21] = '0';
        int r23 = r22 + 1;
        r33[r22] = '.';
        r33[r23] = '0';
        return (r23 + 1) - r34;
    L21:
        int r24 = (r18 >> 23) & 255;
        int r25 = 8388607 & r18;
        if (r24 != 0) goto L24;
        int r26 = -149;
    L26:
        if (r18 >= 0) goto L28;
        boolean r27 = true;
    L30:
        if ((r25 & 1) != 0) goto L32;
        boolean r110 = true;
    L33:
        int r111 = r25 * 4;
        int r112 = r111 + 2;
        if (r25 != 8388608) goto L38;
        if (r24 <= 1) goto L38;
        int r28 = 1;
    L39:
        int r29 = r111 - r28;
        int r30 = r26 - 2;
        if (r30 < 0) goto L83;
        int r31 = (int) ((((long) r30) * 3010299) / 10000000);
        if (r31 != 0) goto L44;
        int r35 = 1;
    L45:
        int r36 = (-r30) + r31;
        int[][] r37 = POW5_INV_SPLIT;
        int[] r38 = r37[r31];
        long r113 = r38[0];
        long r39 = r38[1];
        long r40 = r111;
        int r41 = (((r35 + 59) - 1) + r36) - 31;
        boolean r210 = r110;
        int r211 = r111;
        int r212 = (int) (((r40 * r113) + ((r40 * r39) >> 31)) >> r41);
        long r114 = r112;
        int r115 = (int) (((r114 * r113) + ((r114 * r39) >> 31)) >> r41);
        long r42 = r29;
        int r43 = (int) (((r113 * r42) + ((r42 * r39) >> 31)) >> r41);
        if (r31 != 0) goto L48;
    L54:
        int r44 = 0;
    L55:
        int r45 = 0;
    L56:
        if (r112 <= 0) goto L61;
        if ((r112 % 5) != 0) goto L61;
        r112 = r112 / 5;
        r45 = r45 + 1;
    L61:
        int r46 = 0;
    L62:
        if (r211 <= 0) goto L67;
        if ((r211 % 5) != 0) goto L67;
        r211 = r211 / 5;
        r46 = r46 + 1;
    L67:
        int r47 = 0;
    L68:
        if (r29 <= 0) goto L73;
        if ((r29 % 5) != 0) goto L73;
        r29 = r29 / 5;
        r47 = r47 + 1;
    L73:
        if (r45 < r31) goto L75;
        boolean r48 = true;
    L76:
        if (r46 < r31) goto L78;
        boolean r49 = true;
    L79:
        boolean r116 = r49;
        if (r47 < r31) goto L82;
        boolean r213 = true;
    L115:
        int r50 = 1000000000;
        int r51 = 10;
    L116:
        if (r51 <= 0) goto L120;
        if (r115 >= r50) goto L120;
        r50 = r50 / 10;
        r51 = r51 - 1;
    L120:
        int r52 = (r31 + r51) - 1;
        if (r52 >= (-3)) goto L123;
    L126:
        boolean r53 = true;
    L127:
        if (r48 == false) goto L130;
        if (r210 == true) goto L130;
        r115 = r115 - 1;
    L130:
        int r54 = 0;
    L131:
        int r55 = r115 / 10;
        int r56 = r43 / 10;
        if (r55 <= r56) goto L142;
        if (r115 >= 100) goto L138;
        if (r53 == true) goto L142;
    L138:
        if ((r43 % 10) != 0) goto L140;
        boolean r57 = true;
    L141:
        r213 = r213 & r57;
        r44 = r212 % 10;
        r212 = r212 / 10;
        r54 = r54 + 1;
        r115 = r55;
        r43 = r56;
        goto L131
    L140:
        r57 = false;
    L142:
        if (r213 == false) goto L151;
        if (r210 == false) goto L151;
    L145:
        if ((r43 % 10) != 0) goto L151;
        if (r115 >= 100) goto L150;
        if (r53 == true) goto L151;
    L150:
        r115 = r115 / 10;
        r44 = r212 % 10;
        r212 = r212 / 10;
        r43 = r43 / 10;
        r54 = r54 + 1;
    L151:
        int r58 = r212;
        if (r116 == false) goto L157;
        if (r44 != 5) goto L157;
        if ((r58 % 2) != 0) goto L157;
        r44 = 4;
    L157:
        if (r58 != r43) goto L160;
        if (r213 == false) goto L161;
        if (r210 == true) goto L160;
    L161:
        int r59 = 1;
    L163:
        int r60 = r58 + r59;
        int r61 = r51 - r54;
        if (r27 == false) goto L166;
        int r62 = r34 + 1;
        r33[r34] = '-';
    L167:
        if (r53 == false) goto L183;
        int r63 = r60;
        int r64 = 0;
    L170:
        if (r64 >= (r61 - 1)) goto L172;
        int r65 = r63 % 10;
        r63 = r63 / 10;
        r33[(r62 + r61) - r64] = (char) (r65 + 48);
        r64 = r64 + 1;
        goto L170
    L172:
        r33[r62] = (char) ((r63 % 10) + 48);
        r33[r62 + 1] = '.';
        int r66 = r62 + (r61 + 1);
        if (r61 != 1) goto L175;
        r33[r66] = '0';
        r66 = r66 + 1;
    L175:
        int r67 = r66 + 1;
        r33[r66] = 'E';
        if (r52 >= 0) goto L179;
        r33[r67] = '-';
        r52 = -r52;
        r67 = r67 + 1;
    L179:
        if (r52 < 10) goto L181;
        int r68 = 48;
        r33[r67] = (char) ((r52 / 10) + 48);
        r67 = r67 + 1;
    L182:
        int r69 = r67 + 1;
        r33[r67] = (char) ((r52 % 10) + r68);
    L210:
        return r69 - r34;
    L181:
        r68 = 48;
        goto L182
    L183:
        int r70 = 48;
        if (r52 >= 0) goto L192;
        int r71 = r62 + 1;
        r33[r62] = '0';
        int r72 = r71 + 1;
        r33[r71] = '.';
        int r73 = -1;
    L186:
        if (r73 <= r52) goto L188;
        r33[r72] = '0';
        r73 = r73 - 1;
        r72 = r72 + 1;
        goto L186
    L188:
        int r74 = r72;
        int r75 = r60;
        int r76 = 0;
    L189:
        if (r76 >= r61) goto L191;
        r33[((r72 + r61) - r76) - 1] = (char) ((r75 % 10) + r70);
        r75 = r75 / 10;
        r74 = r74 + 1;
        r76 = r76 + 1;
        r70 = 48;
        goto L189
    L191:
        r69 = r74;
        goto L210
    L192:
        int r77 = r52 + 1;
        if (r77 < r61) goto L201;
        int r78 = r60;
        int r79 = 0;
    L195:
        if (r79 >= r61) goto L197;
        r33[((r62 + r61) - r79) - 1] = (char) ((r78 % 10) + 48);
        r78 = r78 / 10;
        r79 = r79 + 1;
        goto L195
    L197:
        int r80 = r62 + r61;
    L198:
        if (r61 >= r77) goto L200;
        r33[r80] = '0';
        r61 = r61 + 1;
        r80 = r80 + 1;
        goto L198
    L200:
        int r81 = r80 + 1;
        r33[r80] = '.';
        r69 = r81 + 1;
        r33[r81] = '0';
        goto L210
    L201:
        int r82 = r62 + 1;
        int r83 = r60;
        int r84 = 0;
    L202:
        if (r84 >= r61) goto L208;
        if (((r61 - r84) - 1) != r52) goto L207;
        r33[((r82 + r61) - r84) - 1] = '.';
        r82 = r82 - 1;
    L207:
        r33[((r82 + r61) - r84) - 1] = (char) ((r83 % 10) + 48);
        r83 = r83 / 10;
        r84 = r84 + 1;
        goto L202
    L208:
        r69 = r62 + (r61 + 1);
        goto L210
    L166:
        r62 = r34;
    L160:
        if (r44 >= 5) goto L161;
        r59 = 0;
        goto L163
    L123:
        if (r52 >= 7) goto L126;
        r53 = false;
        goto L127
    L82:
        r213 = false;
        goto L115
    L78:
        r49 = false;
        goto L79
    L75:
        r48 = false;
        goto L76
    L48:
        if (((r115 - 1) / 10) > (r43 / 10)) goto L54;
        int r85 = r31 - 1;
        if (r85 != 0) goto L52;
        int r86 = 1;
    L53:
        int[] r87 = r37[r85];
        r44 = (int) ((((((long) r87[0]) * r40) + ((((long) r87[1]) * r40) >> 31)) >> (((r36 - 1) + ((r86 + 59) - 1)) - 31)) % 10);
        goto L55
    L52:
        r86 = (int) ((((((long) r85) * 23219280) + 10000000) - 1) / 10000000);
        goto L53
    L44:
        r35 = (int) ((((((long) r31) * 23219280) + 10000000) - 1) / 10000000);
        goto L45
    L83:
        r210 = r110;
        int r88 = -r30;
        int r89 = (int) ((((long) r88) * 6989700) / 10000000);
        int r90 = r88 - r89;
        if (r90 != 0) goto L86;
        int r91 = 1;
    L87:
        int r92 = r89 - (r91 - 61);
        int[][] r93 = POW5_SPLIT;
        int[] r94 = r93[r90];
        long r117 = r94[0];
        long r118 = r94[1];
        int r95 = r92 - 31;
        long r96 = r111;
        int r97 = (int) (((r96 * r117) + ((r96 * r118) >> 31)) >> r95);
        long r98 = r112;
        int r99 = (int) (((r98 * r117) + ((r98 * r118) >> 31)) >> r95);
        long r100 = r29;
        int r101 = (int) (((r117 * r100) + ((r100 * r118) >> 31)) >> r95);
        if (r89 != 0) goto L90;
    L96:
        r44 = 0;
    L97:
        int r102 = r30 + r89;
        if (1 < r89) goto L100;
        boolean r103 = true;
    L102:
        if (r89 < 23) goto L104;
    L106:
        r116 = false;
    L108:
        if ((r29 % 2) != 1) goto L110;
        int r104 = 0;
    L111:
        if (r104 < r89) goto L113;
        boolean r105 = true;
    L114:
        r213 = r105;
        r115 = r99;
        r31 = r102;
        r43 = r101;
        r48 = r103;
        r212 = r97;
        goto L115
    L113:
        r105 = false;
        goto L114
    L110:
        r104 = 1;
        goto L111
    L104:
        if ((((1 << (r89 - 1)) - 1) & r111) != 0) goto L106;
        r116 = true;
        goto L108
    L100:
        r103 = false;
        goto L102
    L90:
        if (((r99 - 1) / 10) > (r101 / 10)) goto L96;
        int r106 = r90 + 1;
        int r107 = r89 - 1;
        if (r106 != 0) goto L94;
        int r119 = 1;
    L95:
        int[] r108 = r93[r106];
        r44 = (int) ((((((long) r108[0]) * r96) + ((((long) r108[1]) * r96) >> 31)) >> ((r107 - (r119 - 61)) - 31)) % 10);
        goto L97
    L94:
        r119 = (int) ((((((long) r106) * 23219280) + 10000000) - 1) / 10000000);
        goto L95
    L86:
        r91 = (int) ((((((long) r90) * 23219280) + 10000000) - 1) / 10000000);
    L38:
        r28 = 2;
        goto L39
    L32:
        r110 = false;
        goto L33
    L28:
        r27 = false;
        goto L30
    L24:
        r26 = (r24 - 127) - 23;
        r25 = r25 | 8388608;
        goto L26
    }

    public static String toString(float r3) {
        char[] r0 = new char[15];
        return new String(r0, 0, toString(r3, r0, 0));
    }
}
