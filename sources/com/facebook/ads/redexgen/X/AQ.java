package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AQ {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;
    public static final int[] A03 = null;
    public static final int[] A04 = null;
    public static final int[] A05 = null;
    public static final int[] A06 = null;
    public static final int[] A07 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Format A07(C3361Hz r9, String r10, String r11, DrmInitData r12) {
        int r1 = (r9.A0E() & 192) >> 6;
        int r6 = A05[r1];
        int r2 = r9.A0E();
        int r5 = A04[(r2 & 56) >> 3];
        if ((r2 & 4) == 0) goto L6;
        r5 = r5 + 1;
    L6:
        return Format.A07(r10, A0A(0, 9, 26), null, -1, -1, r5, r6, null, r12, 0, r11);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Format A08(C3361Hz r9, String r10, String r11, DrmInitData r12) {
        r9.A0Z(2);
        int r1 = (r9.A0E() & 192) >> 6;
        int r6 = A05[r1];
        int r2 = r9.A0E();
        int r5 = A04[(r2 & 14) >> 1];
        if ((r2 & 1) == 0) goto L6;
        r5 = r5 + 1;
    L6:
        if (((r9.A0E() & 30) >> 1) > 0) goto L8;
    L10:
        String r3 = A0A(9, 10, 48);
        if (r9.A04() <= 0) goto L16;
        if ((r9.A0E() & 1) == 0) goto L16;
        r3 = A0A(19, 14, 124);
    L16:
        return Format.A07(r10, r3, null, -1, -1, r5, r6, null, r12, 0, r11);
    L8:
        if ((r9.A0E() & 2) == 0) goto L10;
        r5 = r5 + 2;
        goto L10
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AP A09(C3360Hy r18) {
        int r1 = r18.A03();
        r18.A08(40);
        if (r18.A04(5) != 16) goto L196;
        boolean r0 = true;
    L5:
        r18.A07(r1);
        int r13 = -1;
        if (r0 == false) goto L182;
        r18.A08(16);
        switch(r18.A04(2)) {
            case 0: goto L181;
            case 1: goto L180;
            case 2: goto L179;
            default: goto L9;
        };
    L9:
        r13 = -1;
    L10:
        r18.A08(3);
        int r16 = (r18.A04(11) + 1) * 2;
        int r2 = r18.A04(2);
        if (r2 != 3) goto L175;
        int r3 = 3;
        int r15 = A06[r18.A04(2)];
        int r10 = 6;
    L13:
        int r4 = r10 * 256;
        int r9 = r18.A04(3);
        boolean r12 = r18.A0F();
        int r14 = A04[r9] + (r12 ? 1 : 0);
        r18.A08(10);
        if (r18.A0F() == false) goto L16;
        r18.A08(8);
    L16:
        if (r9 != 0) goto L20;
        r18.A08(5);
        if (r18.A0F() == false) goto L20;
        r18.A08(8);
    L20:
        if (r13 != 1) goto L25;
        if (r18.A0F() == false) goto L25;
        r18.A08(16);
    L25:
        if (r18.A0F() == false) goto L68;
        if (r9 <= 2) goto L30;
        r18.A08(2);
    L30:
        if ((r9 & 1) == 0) goto L174;
        if (r9 <= 2) goto L174;
        int r5 = 6;
        r18.A08(6);
    L34:
        if ((r9 & 4) == 0) goto L36;
        r18.A08(r5);
    L36:
        if (r12 == true) goto L38;
    L40:
        if (r13 != 0) goto L68;
        if (r18.A0F() == false) goto L173;
        int r6 = 6;
        r18.A08(6);
    L44:
        if (r9 != 0) goto L49;
        if (r18.A0F() == false) goto L49;
        r18.A08(r6);
    L49:
        if (r18.A0F() == false) goto L51;
        r18.A08(r6);
    L51:
        int r7 = r18.A04(2);
        if (r7 != 1) goto L117;
        r18.A08(5);
    L55:
        if (r9 >= 2) goto L64;
        if (r18.A0F() == false) goto L59;
        r18.A08(14);
    L59:
        if (r9 != 0) goto L64;
        if (r18.A0F() == false) goto L64;
        r18.A08(14);
    L64:
        if (r18.A0F() == false) goto L68;
        if (r3 != 0) goto L111;
        r18.A08(5);
        goto L68
    L111:
        int r8 = 0;
    L112:
        if (r8 >= r10) goto L68;
        if (r18.A0F() == false) goto L116;
        r18.A08(5);
    L116:
        r8 = r8 + 1;
        goto L112
    L117:
        if (r7 != 2) goto L120;
        r18.A08(12);
        goto L55
    L120:
        if (r7 != 3) goto L55;
        int r17 = r18.A04(5);
        if (r18.A0F() == false) goto L155;
        r18.A08(5);
        if (r18.A0F() == false) goto L127;
        r18.A08(4);
    L127:
        if (r18.A0F() == false) goto L129;
        r18.A08(4);
    L129:
        boolean r11 = r18.A0F();
        String[] r19 = A01;
        String r20 = r19[1];
        String r21 = r19[0];
        if (r20.charAt(20) == r21.charAt(20)) goto L170;
        A01[2] = "kC";
        if (r11 == false) goto L135;
    L133:
        r18.A08(4);
    L135:
        if (r18.A0F() == false) goto L138;
        r18.A08(4);
    L138:
        if (r18.A0F() == false) goto L141;
        r18.A08(4);
    L141:
        if (r18.A0F() == false) goto L144;
        r18.A08(4);
    L144:
        if (r18.A0F() == false) goto L147;
        r18.A08(4);
    L147:
        if (r18.A0F() == false) goto L155;
        if (r18.A0F() == false) goto L152;
        r18.A08(4);
    L152:
        if (r18.A0F() == false) goto L155;
        r18.A08(4);
        goto L155
    L170:
        A01[2] = "vcp8LN0Hh9uJKmo";
        if (r11 == false) goto L135;
    L155:
        if (r18.A0F() == false) goto L165;
        r18.A08(5);
        String[] r22 = A01;
        String r23 = r22[3];
        String r24 = r22[4];
        if (r23.length() == r24.length()) goto L168;
        String[] r25 = A01;
        r25[1] = "LWpchFhzl4zZLaolhYStszHUjMzJpa2W";
        r25[0] = "6uYdOttcy9rqBmgvIK07scrDJCGtgIZT";
        if (r18.A0F() == false) goto L165;
    L160:
        r18.A08(7);
        if (r18.A0F() == false) goto L165;
        if (A01[6].charAt(31) == 'Q') goto L166;
        String[] r26 = A01;
        r26[3] = "efqTs5tkRdGBLzL99Y2zBy0";
        r26[4] = "";
        r18.A08(8);
        goto L165
    L166:
        r18.A08(8);
        goto L165
    L168:
        if (r18.A0F() == true) goto L160;
    L165:
        r18.A08((r17 + 2) * 8);
        r18.A05();
        goto L55
    L173:
        r6 = 6;
        goto L44
    L38:
        if (r18.A0F() == false) goto L40;
        r18.A08(5);
    L174:
        r5 = 6;
    L68:
        if (r18.A0F() == false) goto L110;
        r18.A08(5);
        if (r9 != 2) goto L73;
        r18.A08(4);
    L73:
        if (r9 < 6) goto L75;
        r18.A08(2);
    L75:
        boolean r27 = r18.A0F();
        if (A01[6].charAt(31) == 'Q') goto L200;
        A01[6] = "dl0wWt6J8L8AikPCmNhR7kaZE8RAZ0S5";
        if (r27 == false) goto L109;
        int r28 = 8;
        r18.A08(8);
    L80:
        if (r9 == 0) goto L82;
    L84:
        int r29 = 3;
        if (r2 >= 3) goto L87;
        r18.A06();
    L87:
        if (r13 != 0) goto L91;
        if (r3 == r29) goto L91;
        r18.A06();
    L91:
        if (r13 != 2) goto L108;
        if (r3 != r29) goto L94;
    L95:
        int r30 = 6;
        r18.A08(6);
    L96:
        String r110 = A0A(9, 10, 48);
        if (r18.A0F() == false) goto L106;
        int r31 = r18.A04(r30);
        String[] r32 = A01;
        String r33 = r32[3];
        String r34 = r32[4];
        if (r33.length() == r34.length()) goto L198;
        String[] r35 = A01;
        r35[1] = "3ApKKtyzWMiiSaP5bzYqsGtpnyYQD1rl";
        r35[0] = "8bIrpLiP8D9Hp4mjJ2yCsEloJ1XyNCEo";
        if (r31 != 1) goto L106;
        if (r18.A04(8) != 1) goto L106;
        r110 = A0A(19, 14, 124);
        goto L106
    L198:
        throw new RuntimeException();
    L106:
        return new AP(r110, r13, r14, r15, r16, r4, null);
    L94:
        if (r18.A0F() == true) goto L95;
        r30 = 6;
        goto L96
    L108:
        r30 = 6;
        goto L96
    L82:
        if (r18.A0F() == false) goto L84;
        r18.A08(r28);
        goto L84
    L109:
        r28 = 8;
    L200:
        throw new RuntimeException();
    L110:
        r29 = 3;
        goto L87
    L175:
        r3 = r18.A04(2);
        String[] r111 = A01;
        String r36 = r111[3];
        String r37 = r111[4];
        if (r36.length() == r37.length()) goto L178;
        String[] r112 = A01;
        r112[7] = "8hYjpgfNHnAwS9QM7NBT3rLslQs0BeQi";
        r112[5] = "JdPcmmaJKVXmYa4gXJhhMISDBvQK9V8e";
        r10 = A03[r3];
        r15 = A05[r2];
        goto L13
    L178:
        r10 = A03[r3];
        r15 = A05[r2];
        goto L13
    L179:
        r13 = 2;
        goto L10
    L180:
        r13 = 1;
        goto L10
    L181:
        r13 = 0;
        goto L10
    L182:
        r110 = A0A(0, 9, 26);
        r18.A08(32);
        int r38 = r18.A04(2);
        r16 = A01(r38, r18.A04(6));
        r18.A08(8);
        int r39 = r18.A04(3);
        if ((r39 & 1) != 0) goto L185;
    L195:
        int r40 = 2;
    L188:
        if ((r39 & 4) == 0) goto L190;
        r18.A08(r40);
    L190:
        if (r39 != r40) goto L192;
        r18.A08(r40);
    L192:
        r15 = A05[r38];
        r4 = 1536;
        boolean r41 = r18.A0F();
        int[] r42 = A04;
        if (A01[6].charAt(31) == 'Q') goto L200;
        A01[2] = "4KahRN";
        r14 = r42[r39] + (r41 ? 1 : 0);
        goto L106
    L185:
        if (r39 == 1) goto L195;
        r40 = 2;
        r18.A08(2);
        goto L188
    L196:
        r0 = false;
        goto L5
    }

    public static String A0A(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0B() {
        A00 = new byte[]{-69, -49, -66, -61, -55, -119, -69, -67, -115, -47, -27, -44, -39, -33, -97, -43, -47, -45, -93, 29, 49, 32, 37, 43, -21, 33, 29, 31, -17, -23, 38, 43, 31};
    }

    static {
        A01 = new String[]{"sCxx5L5gWudXPe4xp1ThsNryHSmynjHF", "9Nf9uybzHO2S6jQpjiGasa9ZwcLHyUhN", "2aneS77IEDbgq", "fX6HyBPcmxgssJA51nXZ3qA", "", "AlikR2RGcjs8IOnjMv6bsO9qZZebDHqD", "DHEXyDlkH8L0aTNQHdBgfWGXbAOYtdTx", "PJLs5pK7Ccf4tt9LWMwQ38VoV6l96kFD"};
        A0B();
        A03 = new int[]{1, 2, 3, 6};
        A05 = new int[]{48000, 44100, 32000};
        A06 = new int[]{24000, 22050, 16000};
        A04 = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        A02 = new int[]{32, 40, 48, 56, 64, 80, 96, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
        A07 = new int[]{69, 87, LocationRequest.PRIORITY_LOW_POWER, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    }

    public static int A00() {
        return 1536;
    }

    public static int A01(int r4, int r5) {
        int r3 = r5 / 2;
        if (r4 < 0) goto L9;
        int[] r2 = A05;
        int halfFrmsizecod = r2.length;
        if (r4 >= halfFrmsizecod) goto L25;
        if (r5 < 0) goto L26;
        int[] r1 = A07;
        int halfFrmsizecod2 = r1.length;
        if (r3 >= halfFrmsizecod2) goto L27;
        int bitrate = r2[r4];
        if (bitrate != 44100) goto L15;
        int halfFrmsizecod3 = r5 % 2;
        return (r1[r3] + halfFrmsizecod3) * 2;
    L15:
        int sampleRate = A02[r3];
        if (bitrate != 32000) goto L23;
        int r6 = sampleRate * 6;
        if (A01[6].charAt(31) == 81) goto L22;
        String[] r7 = A01;
        r7[3] = "qimZQilZsB2lt3Dt1pYE9Xl";
        r7[4] = "";
        return r6;
    L22:
        throw new RuntimeException();
    L23:
        int halfFrmsizecod4 = sampleRate * 4;
        return halfFrmsizecod4;
    L27:
        return -1;
    L26:
        return -1;
    L25:
        return -1;
    L9:
        return -1;
    }

    public static int A02(ByteBuffer r5) {
        int r4 = r5.position();
        int startIndex = r5.limit();
        int r3 = startIndex - 10;
        int i = r4;
    L3:
        if (i > r3) goto L9;
        int startIndex2 = i + 4;
        int endIndex = r5.getInt(startIndex2);
        if ((endIndex & (-16777217)) == (-1167101192)) goto L7;
        i = i + 1;
        goto L3
    L7:
        return i - r4;
    L9:
        String[] r2 = A01;
        String r1 = r2[7];
        String r6 = r2[5];
        int endIndex2 = r1.charAt(29);
        int startIndex3 = r6.charAt(29);
        if (endIndex2 == startIndex3) goto L14;
        A01[2] = "FkGXqBuH9rf";
        return -1;
    L14:
        throw new RuntimeException();
    }

    public static int A03(ByteBuffer r3) {
        int r1 = 6;
        if (((r3.get(r3.position() + 4) & 192) >> 6) != 3) goto L6;
    L4:
        int fscod = r1 * 256;
        return fscod;
    L6:
        int[] r2 = A03;
        int fscod2 = r3.position();
        r1 = r2[(r3.get(fscod2 + 4) & 48) >> 4];
        goto L4
    }

    public static int A04(ByteBuffer r2, int r3) {
        if ((r2.get((r2.position() + r3) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L11;
        boolean isMlp = true;
    L5:
        int r1 = r2.position() + r3;
        if (isMlp == false) goto L10;
        int r0 = 9;
    L9:
        return 40 << ((r2.get(r1 + r0) >> 4) & 7);
    L10:
        r0 = 8;
        goto L9
    L11:
        isMlp = false;
        goto L5
    }

    public static int A05(byte[] r3) {
        if (r3.length >= 5) goto L6;
        return -1;
    L6:
        int fscod = (r3[4] & 192) >> 6;
        int frmsizecod = r3[4] & Utf8.REPLACEMENT_BYTE;
        return A01(fscod, frmsizecod);
    }

    public static int A06(byte[] r5) {
        boolean isMlp = false;
        if (r5[4] == (-8)) goto L5;
    L10:
        return 0;
    L5:
        if (r5[5] != 114) goto L10;
        if (r5[6] != 111) goto L10;
        if ((r5[7] & 254) != 186) goto L10;
        if ((r5[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 187) goto L14;
        isMlp = true;
    L14:
        if (isMlp == false) goto L20;
        char r0 = '\t';
    L16:
        byte r3 = r5[r0];
        String[] r2 = A01;
        String r1 = r2[3];
        String r4 = r2[4];
        if (r1.length() == r4.length()) goto L22;
        String[] r6 = A01;
        r6[1] = "Qkic1459317rghhXW1uTsPZAwlwTKIiV";
        r6[0] = "TPYz26W0Cq4ZALktt0QhsmVlkvC9xybr";
        return 40 << ((r3 >> 4) & 7);
    L22:
        throw new RuntimeException();
    L20:
        r0 = '\b';
        goto L16
    }
}
