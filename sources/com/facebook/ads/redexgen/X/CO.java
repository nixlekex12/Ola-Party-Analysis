package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class CO {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final int A03 = 0;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public static final int A06 = 0;
    public static final int A07 = 0;
    public static final int A08 = 0;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<long[], long[]> A05(XT r8) {
        if (r8 == null) goto L6;
        XS r0 = r8.A07(CJ.A0P);
        if (r0 == null) goto L6;
        C3361Hz r9 = r0.A00;
        r9.A0Y(8);
        int r7 = CJ.A01(r9.A08());
        int r6 = r9.A0H();
        long[] r5 = new long[r6];
        long[] r4 = new long[r6];
        int r3 = 0;
    L8:
        if (r3 >= r6) goto L23;
        if (r7 != 1) goto L19;
        long r1 = r9.A0N();
    L12:
        r5[r3] = r1;
        if (r7 != 1) goto L18;
        long r2 = r9.A0L();
    L15:
        r4[r3] = r2;
        if (r9.A0U() != 1) goto L21;
        r9.A0Z(2);
        r3 = r3 + 1;
        goto L8
    L21:
        throw new IllegalArgumentException(A0I(272, 23, 92));
    L18:
        r2 = r9.A08();
        goto L15
    L19:
        r1 = r9.A0M();
        goto L12
    L23:
        return Pair.create(r5, r4);
    L6:
        return Pair.create(null, null);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static CN A0B(C3361Hz r10) {
        int r4 = 8;
        r10.A0Y(8);
        int r9 = CJ.A01(r10.A08());
        if (r9 != 0) goto L9;
        int r0 = 8;
    L5:
        r10.A0Z(r0);
        int r5 = r10.A08();
        r10.A0Z(4);
        boolean r8 = true;
        String[] r2 = A01;
        String r1 = r2[0];
        String r3 = r2[5];
        if (r1.length() != r3.length()) goto L8;
        String[] r6 = A01;
        r6[0] = "r";
        r6[5] = "s";
        int r7 = r10.A06();
        if (r9 != 0) goto L13;
        r4 = 4;
    L13:
        int r11 = 0;
    L14:
        if (r11 >= r4) goto L18;
        if (r10.A00[r7 + r11] != (-1)) goto L17;
        r11 = r11 + 1;
        goto L14
    L17:
        r8 = false;
    L18:
        if (r8 == false) goto L43;
        r10.A0Z(r4);
        long r12 = -9223372036854775807L;
    L20:
        r10.A0Z(16);
        int r13 = r10.A08();
        int r14 = r10.A08();
        r10.A0Z(4);
        int r15 = r10.A08();
        int r16 = r10.A08();
        if (r13 != 0) goto L29;
        if (r14 != 65536) goto L29;
        if (r15 != (-65536)) goto L29;
        if (r16 != 0) goto L29;
        int r17 = 90;
    L28:
        return new CN(r5, r12, r17);
    L29:
        if (r13 != 0) goto L36;
        if (r14 != (-65536)) goto L36;
        if (r15 != 65536) goto L36;
        if (r16 != 0) goto L36;
        r17 = 270;
    L36:
        if (r13 != (-65536)) goto L42;
        if (r14 != 0) goto L42;
        if (r15 != 0) goto L42;
        if (r16 != (-65536)) goto L42;
        r17 = 180;
    L42:
        r17 = 0;
        goto L28
    L43:
        if (r9 != 0) goto L48;
        r12 = r10.A0M();
    L46:
        if (r12 != 0) goto L20;
        r12 = -9223372036854775807L;
        goto L20
    L48:
        r12 = r10.A0N();
        goto L46
    L8:
        throw new RuntimeException();
    L9:
        r0 = 16;
        goto L5
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3227Ce A0C(XT r18, XS r19, long r20, DrmInitData r22, boolean r23, boolean r24) throws C31699v {
        long r15 = r20;
        XT r3 = r18.A06(CJ.A0e);
        int r10 = A02(r3.A07(CJ.A0W).A00);
        if (r10 != (-1)) goto L5;
        return null;
    L5:
        CN r7 = A0B(r18.A07(CJ.A1K).A00);
        if (r15 != (-9223372036854775807L)) goto L8;
        r15 = CN.A02(r7);
    L8:
        long r13 = A04(r19.A00);
        if (A01[6].charAt(18) != 'y') goto L11;
        A01[7] = "VRI";
        if (r15 != (-9223372036854775807L)) goto L22;
        long r16 = -9223372036854775807L;
    L15:
        XT r4 = r3.A06(CJ.A0i).A06(CJ.A17);
        Pair<Long, String> r2 = A06(r3.A07(CJ.A0d).A00);
        CM r0 = A0A(r4.A07(CJ.A1B).A00, CN.A00(r7), CN.A01(r7), (String) r2.second, r22, r24);
        long[] r5 = null;
        long[] r6 = null;
        if (r23 == true) goto L19;
        Pair<long[], long[]> r1 = A05(r18.A06(CJ.A0O));
        r5 = (long[]) r1.first;
        r6 = (long[]) r1.second;
    L19:
        if (r0.A02 != null) goto L23;
        return null;
    L23:
        return new C3227Ce(CN.A00(r7), r10, ((Long) r2.first).longValue(), r13, r16, r0.A02, r0.A01, r0.A03, r0.A00, r5, r6);
    L22:
        r16 = IF.A0F(r15, 1000000, r13);
        goto L15
    L11:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3228Cf A0D(C3361Hz r12, int r13, int r14, String r15) {
        int r3 = r13 + 8;
    L4:
        if ((r3 - r13) >= r14) goto L25;
        r12.A0Y(r3);
        int r2 = r12.A08();
        if (r12.A08() == CJ.A1H) goto L7;
        r3 = r3 + r2;
        goto L4
    L7:
        int r0 = CJ.A01(r12.A08());
        boolean r5 = true;
        r12.A0Z(1);
        int r9 = 0;
        int r10 = 0;
        if (r0 != 0) goto L21;
        r12.A0Z(1);
    L11:
        if (r12.A0E() != 1) goto L20;
    L12:
        int r7 = r12.A0E();
        byte[] r8 = new byte[16];
        r12.A0c(r8, 0, r8.length);
        byte[] r11 = null;
        if (r5 == false) goto L19;
        if (r7 != 0) goto L19;
        int r4 = r12.A0E();
        if (A01[3].charAt(18) == 'y') goto L24;
        A01[6] = "4wz2pNpdOED2I1F7uwyPx7ja9AIbtNj6";
        r11 = new byte[r4];
        r12.A0c(r11, 0, r4);
        goto L19
    L24:
        throw new RuntimeException();
    L19:
        return new C3228Cf(r5, r15, r7, r8, r9, r10, r11);
    L20:
        r5 = false;
        goto L12
    L21:
        int r1 = r12.A0E();
        r9 = (r1 & 240) >> 4;
        r10 = r1 & 15;
        goto L11
    L25:
        return null;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3230Ch A0E(C3227Ce r35, XT r36, C3222Bw r37) throws C31699v {
        XS r1 = r36.A07(CJ.A1D);
        if (r1 == null) goto L9;
        CL r29 = new XR(r1);
    L5:
        int r16 = r29.A7o();
        if (r16 == 0) goto L8;
        boolean r7 = false;
        XS r0 = r36.A07(CJ.A18);
        if (r0 != null) goto L15;
        r7 = true;
        r0 = r36.A07(CJ.A0C);
    L15:
        C3361Hz r5 = r0.A00;
        C3361Hz r4 = r36.A07(CJ.A1A).A00;
        int r8 = CJ.A1E;
        if (A01[4].charAt(24) != 'i') goto L18;
        A01[3] = "VC45zkewNZzpqmaBl1H7tUMq9GmKccOG";
        C3361Hz r2 = r36.A07(r8).A00;
        XS r3 = r36.A07(CJ.A1C);
        C3361Hz r15 = null;
        if (r3 == null) goto L79;
        C3361Hz r14 = r3.A00;
    L22:
        XS r6 = r36.A07(CJ.A0D);
        if (r6 == null) goto L25;
        r15 = r6.A00;
    L25:
        CK r11 = new CK(r4, r5, r7);
        r2.A0Y(12);
        int r9 = r2.A0H() - 1;
        int r12 = r2.A0H();
        int r13 = r2.A0H();
        int r28 = 0;
        int r27 = 0;
        int r26 = 0;
        if (r15 == null) goto L28;
        r15.A0Y(12);
        r27 = r15.A0H();
    L28:
        int r17 = -1;
        int r10 = 0;
        if (r14 == null) goto L33;
        r14.A0Y(12);
        r10 = r14.A0H();
        if (r10 <= 0) goto L78;
        r17 = r14.A0H() - 1;
        goto L33
    L78:
        r14 = null;
    L33:
        boolean r18 = r29.A93();
        if (A01[7].length() == 14) goto L74;
        A01[4] = "hEJdTsd1BrdgtnhVHuIKNZxoiMcvZFQc";
        if (r18 == true) goto L38;
    L77:
        boolean r19 = false;
    L43:
        int r110 = 0;
        long r20 = 0;
        String r21 = A0I(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 11, 7);
        if (r19 == true) goto L96;
        long[] r111 = new long[r16];
        int[] r22 = new int[r16];
        long[] r23 = new long[r16];
        int[] r24 = new int[r16];
        long r25 = 0;
        int r30 = 0;
        int r31 = 0;
    L47:
        if (r31 >= r16) goto L80;
    L48:
        if (r30 != 0) goto L52;
        AbstractC3336Ha.A04(r11.A02());
        if (A01[2].charAt(2) == 't') goto L18;
        A01[7] = "3XDIuarfTH54Gh2sDFB8u";
        r25 = r11.A02;
        r30 = r11.A01;
        goto L48
    L52:
        if (r15 == null) goto L57;
    L53:
        if (r28 != 0) goto L56;
        if (r27 <= 0) goto L56;
        r28 = r15.A0H();
        r26 = r15.A08();
        r27 = r27 - 1;
    L56:
        r28 = r28 - 1;
    L57:
        r111[r31] = r25;
        r22[r31] = r29.AEN();
        if (r22[r31] <= r110) goto L60;
        r110 = r22[r31];
    L60:
        r23[r31] = r20 + ((long) r26);
        if (r14 != null) goto L73;
        int r32 = 1;
    L63:
        r24[r31] = r32;
        if (r31 != r17) goto L68;
        r24[r31] = 1;
        r10 = r10 - 1;
        if (r10 <= 0) goto L68;
        r17 = r14.A0H() - 1;
    L68:
        r20 = r20 + ((long) r13);
        r12 = r12 - 1;
        if (r12 != 0) goto L72;
        if (r9 <= 0) goto L72;
        r12 = r2.A0H();
        r13 = r2.A08();
        r9 = r9 - 1;
    L72:
        r25 = r25 + ((long) r22[r31]);
        r30 = r30 - 1;
        r31 = r31 + 1;
        goto L47
    L73:
        r32 = 0;
        goto L63
    L80:
        long r33 = r20 + ((long) r26);
        if (r28 != 0) goto L90;
        boolean r34 = true;
    L83:
        AbstractC3336Ha.A03(r34);
    L84:
        if (r27 <= 0) goto L91;
        if (r15.A0H() != 0) goto L89;
        boolean r38 = true;
    L88:
        AbstractC3336Ha.A03(r38);
        r15.A08();
        r27 = r27 - 1;
        goto L84
    L89:
        r38 = false;
        goto L88
    L91:
        if (r10 != 0) goto L95;
        if (r12 != 0) goto L95;
        if (r30 != 0) goto L95;
        if (r9 != 0) goto L95;
    L103:
        long r112 = IF.A0F(r33, 1000000, r35.A06);
        if (r35.A08 != null) goto L106;
    L107:
        IF.A0a(r23, 1000000, r35.A06);
        return new C3230Ch(r35, r111, r22, r110, r23, r24, r112);
    L106:
        if (r37.A03() == true) goto L107;
        if (r35.A08.length != 1) goto L129;
        if (r35.A03 != 1) goto L129;
        if (r23.length < 2) goto L129;
        long r210 = r35.A09[0];
        long r211 = r210 + IF.A0F(r35.A08[0], r35.A06, r35.A05);
        r23 = r23;
        if (A0N(r23, r33, r210, r211) == false) goto L129;
        long r39 = IF.A0F(r210 - r23[0], r35.A07.A0C, r35.A06);
        long r40 = IF.A0F(r33 - r211, r35.A07.A0C, r35.A06);
        if (r39 != 0) goto L123;
        if (r40 == 0) goto L129;
    L123:
        if (r39 > 2147483647L) goto L129;
        if (r40 > 2147483647L) goto L129;
        r37.A00 = (int) r39;
        r37.A01 = (int) r40;
        IF.A0a(r23, 1000000, r35.A06);
        return new C3230Ch(r35, r111, r22, r110, r23, r24, r112);
    L129:
        if (r35.A08.length != 1) goto L139;
        long[] r41 = r35.A08;
        if (A01[7].length() == 14) goto L199;
        String[] r42 = A01;
        r42[0] = "2";
        r42[5] = "c";
        if (r41[0] != 0) goto L139;
        long r43 = r35.A09[0];
        int r44 = 0;
    L136:
        if (r44 >= r23.length) goto L197;
        r23[r44] = IF.A0F(r23[r44] - r43, 1000000, r35.A06);
        r44 = r44 + 1;
        goto L136
    L197:
        return new C3230Ch(r35, r111, r22, r110, r23, r24, IF.A0F(r33 - r43, 1000000, r35.A06));
    L199:
        throw new RuntimeException();
    L139:
        if (r35.A03 != 1) goto L152;
        boolean r45 = true;
    L141:
        int r46 = 0;
        int r113 = 0;
        boolean r114 = false;
        int r47 = 0;
    L143:
        if (r47 >= r35.A08.length) goto L154;
        long r48 = r35.A09[r47];
        if (r48 == (-1)) goto L150;
        long r115 = IF.A0F(r35.A08[r47], r35.A06, r35.A05);
        int r49 = IF.A0A(r23, r48, true, true);
        int r50 = IF.A0A(r23, r48 + r115, r45, false);
        r46 = r46 + (r50 - r49);
        if (r113 == r49) goto L151;
        boolean r51 = true;
    L149:
        r114 = r114 | r51;
        r113 = r50;
        goto L150
    L151:
        r51 = false;
    L150:
        r47 = r47 + 1;
        goto L143
    L154:
        if (A01[1].length() == 12) goto L192;
        A01[6] = "kwnW70E81yVLGqt4h2ynIc7oXyulLjyz";
        if (r46 == r16) goto L195;
    L157:
        boolean r52 = true;
    L158:
        boolean r116 = r114 | r52;
        if (r116 == false) goto L191;
        long[] r117 = new long[r46];
    L161:
        if (r116 == false) goto L190;
        int[] r118 = new int[r46];
    L163:
        if (r116 == false) goto L165;
        r110 = 0;
    L165:
        if (r116 == false) goto L189;
        int[] r119 = new int[r46];
    L167:
        long[] r120 = new long[r46];
        long r310 = 0;
        int r53 = 0;
        int r54 = 0;
    L169:
        if (r54 >= r35.A08.length) goto L203;
        long r55 = r35.A09[r54];
        long r212 = r35.A08[r54];
        if (r55 == (-1)) goto L188;
        long r56 = IF.A0F(r212, r35.A06, r35.A05) + r55;
        int r57 = IF.A0A(r23, r55, true, true);
        int r58 = IF.A0A(r23, r56, r45, false);
        if (r116 == false) goto L175;
        int r59 = r58 - r57;
        System.arraycopy(r111, r57, r117, r53, r59);
        System.arraycopy(r22, r57, r118, r53, r59);
        System.arraycopy(r24, r57, r119, r53, r59);
    L175:
        if (r57 >= r58) goto L178;
        if ((r119[r53] & 1) != 0) goto L178;
        Log.w(r21, A0I(139, 59, 39));
        throw new XP();
    L178:
        if (r57 >= r58) goto L186;
        r120[r53] = IF.A0F(r310, 1000000, r35.A05) + IF.A0F(r23[r57] - r55, 1000000, r35.A06);
        if (r116 == false) goto L184;
        if (r118[r53] <= r110) goto L184;
        r110 = r22[r57];
    L184:
        r53 = r53 + 1;
        r57 = r57 + 1;
        goto L178
    L186:
        if (A01[7].length() == 14) goto L18;
        A01[7] = "ss";
    L188:
        r310 = r310 + r212;
        r54 = r54 + 1;
        goto L169
    L203:
        return new C3230Ch(r35, r117, r118, r110, r120, r119, IF.A0F(r310, 1000000, r35.A06));
    L189:
        r119 = r24;
        goto L167
    L190:
        r118 = r22;
        goto L163
    L191:
        r117 = r111;
    L195:
        r52 = false;
        goto L158
    L192:
        A01[4] = "IBcqblQzdyIwYrCXVHJIvpyFiJoNYMYn";
        if (r46 == r16) goto L195;
    L152:
        r45 = false;
    L95:
        Log.w(r21, A0I(198, 32, 66) + r35.A00 + A0I(94, 34, 29) + r10 + A0I(0, 35, 33) + r12 + A0I(35, 26, 27) + r30 + A0I(61, 33, 101) + r9);
        goto L103
    L90:
        r34 = false;
        goto L83
    L96:
        long[] r60 = new long[r11.A05];
        int[] r61 = new int[r11.A05];
    L98:
        if (r11.A02() == false) goto L100;
        r60[r11.A00] = r11.A02;
        r61[r11.A00] = r11.A01;
        goto L98
    L100:
        Format r62 = r35.A07;
        if (A01[6].charAt(18) == 'y') goto L109;
        CR r63 = CS.A00(IF.A05(r62.A0A, r35.A07.A05), r60, r61, r13);
        r111 = r63.A04;
        r22 = r63.A03;
        r110 = r63.A00;
        r23 = r63.A05;
        r24 = r63.A02;
        r33 = r63.A01;
        goto L103
    L109:
        String[] r64 = A01;
        r64[0] = "5";
        r64[5] = "P";
        CR r65 = CS.A00(IF.A05(r62.A0A, r35.A07.A05), r60, r61, r13);
        r111 = r65.A04;
        r22 = r65.A03;
        r110 = r65.A00;
        r23 = r65.A05;
        r24 = r65.A02;
        r33 = r65.A01;
    L38:
        if (A0I(492, 9, 73).equals(r35.A07.A0O) == false) goto L77;
        if (r9 != 0) goto L77;
        if (r27 != 0) goto L77;
        if (r10 != 0) goto L77;
        r19 = true;
        goto L43
    L74:
        A01[3] = "JmCEQgBO3I7S12cR5vZQ3WUXD6vvV57N";
        if (r18 == false) goto L77;
    L79:
        r14 = null;
    L18:
        throw new RuntimeException();
    L8:
        return new C3230Ch(r35, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
    L9:
        XS r66 = r36.A07(CJ.A1F);
        if (r66 == null) goto L205;
        r29 = new XQ(r66);
        goto L5
    L205:
        throw new C31699v(A0I(230, 42, 96));
    }

    public static String A0I(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 15);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0J() {
        A00 = new byte[]{92, 80, -94, -107, -99, -111, -103, -98, -103, -98, -105, -125, -111, -99, -96, -100, -107, -93, 113, -92, -124, -103, -99, -107, -93, -92, -111, -99, -96, 116, -107, -100, -92, -111, 80, 86, 74, -100, -113, -105, -117, -109, -104, -109, -104, -111, 125, -117, -105, -102, -106, -113, -99, 115, -104, 109, -110, -97, -104, -107, 74, -96, -108, -26, -39, -31, -43, -35, -30, -35, -30, -37, -56, -35, -31, -39, -25, -24, -43, -31, -28, -72, -39, -32, -24, -43, -73, -36, -43, -30, -37, -39, -25, -108, 102, 76, -98, -111, -103, -115, -107, -102, -107, -102, -109, 127, -91, -102, -113, -108, -98, -101, -102, -107, -90, -115, -96, -107, -101, -102, 127, -115, -103, -100, -104, -111, -97, 76, 87, -118, -123, -125, 102, 119, -120, -119, 123, -120, -119, 127, -99, -92, -91, -88, -97, -92, -99, 86, -101, -102, -97, -86, 86, -94, -97, -87, -86, 112, 86, -101, -102, -97, -86, 86, -102, -91, -101, -87, 86, -92, -91, -86, 86, -87, -86, -105, -88, -86, 86, -83, -97, -86, -98, 86, -105, 86, -87, -81, -92, -103, 86, -87, -105, -93, -90, -94, -101, 100, -102, -65, -76, -64, -65, -60, -70, -60, -59, -74, -65, -59, 113, -60, -59, -77, -67, 113, -77, -64, -55, 113, -73, -64, -61, 113, -59, -61, -78, -76, -68, 113, -61, -31, -48, -46, -38, -113, -41, -48, -30, -113, -35, -34, -113, -30, -48, -36, -33, -37, -44, -113, -29, -48, -47, -37, -44, -113, -30, -40, -23, -44, -113, -40, -35, -43, -34, -31, -36, -48, -29, -40, -34, -35, -64, -39, -34, -32, -37, -37, -38, -35, -33, -48, -49, -117, -40, -48, -49, -44, -52, -117, -35, -52, -33, -48, -103, -126, -111, -111, -115, -118, -124, -126, -107, -118, -112, -113, 80, -107, -107, -114, -115, 76, -103, -114, -115, -101, -86, -86, -90, -93, -99, -101, -82, -93, -87, -88, 105, -78, 103, -99, -101, -89, -97, -84, -101, 103, -89, -87, -82, -93, -87, -88, -88, -73, -73, -77, -80, -86, -88, -69, -80, -74, -75, 118, -65, 116, -76, -73, 123, 116, -86, -84, -88, 116, 125, 119, 127, 121, -120, -120, -124, -127, 123, 121, -116, -127, -121, -122, 71, -112, 69, -123, -120, 76, 69, -114, -116, -116, -89, -74, -74, -78, -81, -87, -89, -70, -81, -75, -76, 117, -66, 115, -73, -69, -81, -87, -79, -70, -81, -77, -85, 115, -70, -66, 121, -83, -96, -76, -93, -88, -82, 110, 114, -90, -81, -81, 126, -110, -127, -122, -116, 76, 126, -128, 80, -39, -19, -36, -31, -25, -89, -39, -28, -39, -37, 120, -116, 123, -128, -122, 70, 120, -124, -119, 68, -114, 121, -30, -10, -27, -22, -16, -80, -26, -30, -28, -76, -127, -107, -124, -119, -113, 79, -115, -112, 84, -127, 77, -116, -127, -108, -115, -49, -29, -46, -41, -35, -99, -37, -34, -45, -43, -71, -51, -68, -63, -57, -121, -54, -71, -49, -21, -1, -18, -13, -7, -71, 0, -8, -18, -72, -18, -2, -3, -96, -76, -93, -88, -82, 110, -75, -83, -93, 109, -93, -77, -78, 109, -89, -93, -36, -16, -33, -28, -22, -86, -15, -23, -33, -87, -33, -17, -18, -87, -29, -33, -74, -21, -19, -22, -31, -28, -25, -32, -72, -25, -35, -19, -69, -70, -69, -119, -17, -18, -17, -1, -65, -63, -54, -65, -65, -63, -54, -49, -55, -50, -49, -46, -54, -89, -38, -43, -45, -71, -49, -32, -53, -122, -39, -50, -43, -37, -46, -54, -122, -56, -53, -122, -42, -43, -39, -49, -38, -49, -36, -53, -127, -118, -127, -114, -123, -111, -116, -128, Utf8.REPLACEMENT_BYTE, -128, -109, -114, -116, Utf8.REPLACEMENT_BYTE, -120, -110, Utf8.REPLACEMENT_BYTE, -116, -128, -115, -125, -128, -109, -114, -111, -104, -12, -20, -5, -24, -114, 125, -113, -121, -8, -24, -19, -18, -91, -26, -7, -12, -14, -91, -18, -8, -91, -14, -26, -13, -23, -26, -7, -12, -9, -2, -8, -12, -6, -13, -31, -29, -48, -30, -76, -91, -82, -93, 96, -95, -76, -81, -83, 96, -87, -77, 96, -83, -95, -82, -92, -95, -76, -81, -78, -71, -58, -73, -54, -58, -74, -87, -92, -91, -61, -74, -79, -78, -68, 124, -128, -76, -67, -67, -112, -125, 126, 127, -119, 73, 123, -112, 125, -114, -127, 124, 125, -121, 71, -128, 125, -114, 123, -21, -34, -39, -38, -28, -92, -19, -94, -21, -29, -39, -93, -28, -29, -89, -93, -21, -27, -83, -95, -108, -113, -112, -102, 90, -93, 88, -95, -103, -113, 89, -102, -103, 93, 89, -95, -101, 100};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0K(C3361Hz r23, int r24, int r25, int r26, int r27, int r28, DrmInitData r29, CM r30, int r31) throws C31699v {
        DrmInitData r12 = r29;
        int r14 = r24;
        r23.A0Y((r25 + 8) + 8);
        r23.A0Z(16);
        int r19 = r23.A0I();
        int r20 = r23.A0I();
        boolean r18 = false;
        float r15 = 1.0f;
        r23.A0Z(50);
        int r8 = r23.A06();
        if (r14 != CJ.A0S) goto L88;
        Pair<Integer, C3228Cf> r2 = A09(r23, r25, r26);
        if (r2 == null) goto L10;
        r14 = ((Integer) r2.first).intValue();
        if (r12 != null) goto L86;
        r12 = null;
    L9:
        r30.A03[r31] = (C3228Cf) r2.second;
        goto L10
    L86:
        r12 = r12.A02(((C3228Cf) r2.second).A02);
    L10:
        r23.A0Y(r8);
    L11:
        List<byte[]> r5 = null;
        String r0 = null;
        byte[] r210 = null;
        int r211 = -1;
        String[] r3 = A01;
        String r4 = r3[0];
        String r1 = r3[5];
        if (r4.length() != r1.length()) goto L14;
        A01[4] = "jNZq0IwPPShJWAAKA9azFLLmiQKjz3bf";
    L17:
        if ((r8 - r25) >= r26) goto L22;
        r23.A0Y(r8);
        int r11 = r23.A06();
        int r7 = r23.A08();
        if (r7 == 0) goto L21;
    L24:
        boolean r17 = true;
        if (r7 <= 0) goto L85;
        boolean r6 = true;
    L27:
        AbstractC3336Ha.A05(r6, A0I(574, 32, 87));
        int r9 = r23.A08();
        if (r9 != CJ.A09) goto L35;
        if (r0 != null) goto L34;
    L30:
        AbstractC3336Ha.A04(r17);
        r0 = A0I(710, 9, 11);
        r23.A0Y(r11 + 8);
        IH r10 = IH.A00(r23);
        r5 = r10.A04;
        r30.A00 = r10.A02;
        if (r18 == true) goto L33;
        r15 = r10.A00;
    L33:
        r8 = r8 + r7;
        goto L17
    L34:
        r17 = false;
        goto L30
    L35:
        int r13 = CJ.A0Z;
        if (A01[1].length() == 12) goto L14;
        A01[7] = "trr";
        if (r9 != r13) goto L42;
        if (r0 != null) goto L41;
    L40:
        AbstractC3336Ha.A04(r17);
        r0 = A0I(719, 10, 9);
        r23.A0Y(r11 + 8);
        IN r16 = IN.A00(r23);
        r5 = r16.A01;
        r30.A00 = r16.A00;
        goto L33
    L41:
        r17 = false;
        goto L40
    L42:
        int r21 = CJ.A1V;
        if (A01[4].charAt(24) == 'i') goto L51;
        A01[4] = "BNWfK92Afgdig3u125odHn9NiRsm91NE";
        if (r9 != r21) goto L56;
    L46:
        if (r0 != null) goto L50;
    L47:
        AbstractC3336Ha.A04(r17);
        if (r14 != CJ.A1T) goto L54;
        r0 = A0I(729, 19, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        goto L33
    L54:
        r0 = A0I(748, 19, 28);
        goto L33
    L50:
        r17 = false;
    L56:
        if (r9 != CJ.A0E) goto L61;
        if (r0 != null) goto L59;
    L58:
        AbstractC3336Ha.A04(r17);
        r0 = A0I(700, 10, 62);
        goto L33
    L59:
        r17 = false;
        goto L58
    L61:
        if (r9 != CJ.A0T) goto L66;
        if (r0 != null) goto L64;
    L63:
        AbstractC3336Ha.A04(r17);
        Pair<String, byte[]> r22 = A07(r23, r11);
        r0 = (String) r22.first;
        r5 = Collections.singletonList((byte[]) r22.second);
        goto L33
    L64:
        r17 = false;
        goto L63
    L66:
        if (r9 != CJ.A0q) goto L69;
        r15 = A00(r23, r11);
        r18 = true;
        goto L33
    L69:
        if (r9 != CJ.A1G) goto L72;
        r210 = A0O(r23, r11, r7);
        goto L33
    L72:
        if (r9 != CJ.A16) goto L33;
        int r32 = r23.A0E();
        r23.A0Z(3);
        if (r32 != 0) goto L33;
        switch(r23.A0E()) {
            case 0: goto L84;
            case 1: goto L83;
            case 2: goto L82;
            case 3: goto L78;
            default: goto L33;
        };
    L78:
        r211 = 3;
        if (A01[1].length() == 12) goto L81;
        A01[2] = "ncqjdIo8Q7C9TEhGWLQwCcGeWNY5S9h6";
        goto L33
    L81:
        A01[2] = "dnuTGkt9wQcTbo6J7tdoKURT12LZQ83u";
        goto L33
    L82:
        r211 = 2;
        goto L33
    L83:
        r211 = 1;
        goto L33
    L84:
        r211 = 0;
        goto L33
    L51:
        String[] r110 = A01;
        r110[0] = "R";
        r110[5] = "z";
        if (r9 != r21) goto L56;
    L85:
        r6 = false;
        goto L27
    L21:
        if ((r23.A06() - r25) != r26) goto L24;
    L22:
        if (r0 != null) goto L90;
        return;
    L90:
        String r111 = r0;
        r30.A02 = Format.A04(Integer.toString(r27), r111, null, -1, -1, r19, r20, -1.0f, r5, r28, r15, r210, r211, null, r12);
        return;
    L14:
        throw new RuntimeException();
    L88:
        if (A01[7].length() == 14) goto L14;
        A01[2] = "PeJuctV1gZmOLx5oH2gSZJGQBpKTFEo9";
        goto L11
    }

    static {
        A01 = new String[]{"b", "1fRxwJ5XE31BEFto", "uScK6DjhwaakoKLKywWqQqJcG3f6AUTY", "4Hlq2lRki9cJUEzjlqXKmdMa0dcUUFBD", "g78w6vvkNWOU54nDIB5PtPh0iS7AkCQe", "b", "Krct3XGjvdQG30dTRHyGL58gGhCYlC87", "LauCO"};
        A0J();
        A08 = IF.A08(A0I(696, 4, 49));
        A05 = IF.A08(A0I(662, 4, 118));
        A07 = IF.A08(A0I(692, 4, 67));
        A04 = IF.A08(A0I(636, 4, 12));
        A06 = IF.A08(A0I(666, 4, 95));
        A02 = IF.A08(A0I(606, 4, 15));
        A03 = IF.A08(A0I(632, 4, 120));
    }

    public static float A00(C3361Hz r2, int r3) {
        r2.A0Y(r3 + 8);
        int vSpacing = r2.A0H();
        int hSpacing = r2.A0H();
        return vSpacing / hSpacing;
    }

    public static int A01(C3361Hz r3) {
        int r2 = r3.A0E();
        int size = r2 & 127;
    L4:
        if ((r2 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) != 128) goto L6;
        r2 = r3.A0E();
        int currentByte = r2 & 127;
        size = (size << 7) | currentByte;
        goto L4
    L6:
        return size;
    }

    public static int A02(C3361Hz r1) {
        r1.A0Y(16);
        int r2 = r1.A08();
        int trackType = A05;
        if (r2 != trackType) goto L6;
        return 1;
    L6:
        int trackType2 = A08;
        if (r2 != trackType2) goto L10;
        return 2;
    L10:
        int trackType3 = A07;
        if (r2 == trackType3) goto L18;
        int trackType4 = A04;
        if (r2 == trackType4) goto L26;
        int trackType5 = A06;
        if (r2 == trackType5) goto L27;
        int trackType6 = A02;
        if (r2 == trackType6) goto L28;
        int trackType7 = A03;
        if (r2 != trackType7) goto L24;
        return 4;
    L24:
        return -1;
    L28:
        return 3;
    L27:
        return 3;
    L26:
        return 3;
    L18:
        return 3;
    }

    public static int A03(C3361Hz r7, int r8, int r9) {
        int r3 = r7.A06();
    L3:
        int childAtomPosition = r3 - r8;
        if (childAtomPosition >= r9) goto L17;
        r7.A0Y(r3);
        int r6 = r7.A08();
        if (r6 <= 0) goto L16;
        boolean r4 = true;
    L8:
        int childAtomSize = A01[4].charAt(24);
        if (childAtomSize != 105) goto L11;
        A01[4] = "NygnrBLA11LVP9MJCR7n8rNii2RIBIyr";
        AbstractC3336Ha.A05(r4, A0I(574, 32, 87));
        int childAtomSize2 = r7.A08();
        int childAtomPosition2 = CJ.A0T;
        if (childAtomSize2 == childAtomPosition2) goto L14;
        r3 = r3 + r6;
        goto L3
    L14:
        return r3;
    L11:
        throw new RuntimeException();
    L16:
        r4 = false;
        goto L8
    L17:
        return -1;
    }

    public static long A04(C3361Hz r3) {
        int fullAtom = 8;
        r3.A0Y(8);
        if (CJ.A01(r3.A08()) != 0) goto L8;
    L4:
        r3.A0Z(fullAtom);
        int fullAtom2 = A01[1].length();
        if (fullAtom2 == 12) goto L10;
        A01[7] = "3W9G8I03JPUdsev";
        return r3.A0M();
    L10:
        throw new RuntimeException();
    L8:
        fullAtom = 16;
        goto L4
    }

    public static Pair<Long, String> A06(C3361Hz r7) {
        int version = 8;
        r7.A0Y(8);
        int fullAtom = CJ.A01(r7.A08());
        if (fullAtom != 0) goto L10;
        int languageCode = 8;
    L5:
        r7.A0Z(languageCode);
        long r5 = r7.A0M();
        if (fullAtom != 0) goto L8;
        version = 4;
    L8:
        r7.A0Z(version);
        int r4 = r7.A0I();
        StringBuilder r1 = new StringBuilder().append(A0I(0, 0, 85));
        int languageCode2 = r4 >> 10;
        StringBuilder r2 = r1.append((char) ((languageCode2 & 31) + 96));
        int languageCode3 = r4 >> 5;
        StringBuilder r3 = r2.append((char) ((languageCode3 & 31) + 96));
        int languageCode4 = r4 & 31;
        String r6 = r3.append((char) (languageCode4 + 96)).toString();
        return Pair.create(Long.valueOf(r5), r6);
    L10:
        languageCode = 16;
        goto L5
    }

    public static Pair<String, byte[]> A07(C3361Hz r7, int r8) {
        r7.A0Y((r8 + 8) + 4);
        r7.A0Z(1);
        A01(r7);
        r7.A0Z(2);
        int r6 = r7.A0E();
        if ((r6 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L5;
        r7.A0Z(2);
    L5:
        int r3 = r6 & 64;
        if (A01[6].charAt(18) != 'y') goto L8;
        A01[4] = "xKeFRQRG14ulCThjCTH6nGG5i69swr7b";
        if (r3 == 0) goto L13;
        r7.A0Z(r7.A0I());
    L13:
        if ((r6 & 32) == 0) goto L15;
        r7.A0Z(2);
    L15:
        r7.A0Z(1);
        A01(r7);
        String mimeType = AbstractC3354Hs.A03(r7.A0E());
        if (A0I(482, 10, 95).equals(mimeType) == false) goto L18;
    L21:
        Pair<String, byte[]> r4 = Pair.create(mimeType, null);
        int objectTypeIndication = A01[6].charAt(18);
        if (objectTypeIndication != 121) goto L24;
        String[] r2 = A01;
        r2[0] = "4";
        r2[5] = "i";
        return r4;
    L24:
        throw new RuntimeException();
    L18:
        if (A0I(501, 13, 123).equals(mimeType) == true) goto L21;
        if (A0I(514, 16, 48).equals(mimeType) == true) goto L21;
        r7.A0Z(12);
        r7.A0Z(1);
        int flags = A01(r7);
        byte[] r1 = new byte[flags];
        r7.A0c(r1, 0, flags);
        return Pair.create(mimeType, r1);
    L8:
        throw new RuntimeException();
    }

    public static Pair<Integer, C3228Cf> A08(C3361Hz r10, int r11, int r12) {
        int r7 = r11 + 8;
        int childAtomType = -1;
        int childAtomSize = 0;
        String r4 = null;
        Integer r3 = null;
    L3:
        int childPosition = r7 - r11;
        if (childPosition >= r12) goto L19;
        r10.A0Y(r7);
        int r8 = r10.A08();
        int schemeInformationBoxPosition = r10.A08();
        int childPosition2 = CJ.A0U;
        if (schemeInformationBoxPosition != childPosition2) goto L9;
        int childPosition3 = r10.A08();
        r3 = Integer.valueOf(childPosition3);
    L8:
        r7 = r7 + r8;
        goto L3
    L9:
        int childPosition4 = CJ.A10;
        if (schemeInformationBoxPosition != childPosition4) goto L12;
        r10.A0Z(4);
        r4 = r10.A0S(4);
        goto L8
    L12:
        int childPosition5 = CJ.A0z;
        if (schemeInformationBoxPosition != childPosition5) goto L8;
        childAtomType = r7;
        int schemeInformationBoxPosition2 = A01[1].length();
        if (schemeInformationBoxPosition2 == 12) goto L18;
        A01[4] = "1Dp8zcpsjMOU2LphvBo6Szkhi7qi1syu";
        childAtomSize = r8;
        goto L8
    L18:
        throw new RuntimeException();
    L19:
        int schemeInformationBoxPosition3 = A01[4].charAt(24);
        if (schemeInformationBoxPosition3 == 105) goto L44;
        A01[2] = "sI3X7CYNkWTnNUBuJepPqwY6PzAeX7x4";
        if (A0I(566, 4, 77).equals(r4) == false) goto L24;
    L29:
        boolean r9 = true;
        int schemeInformationBoxPosition4 = A01[3].charAt(18);
        if (schemeInformationBoxPosition4 == 121) goto L48;
        A01[4] = "c3g2qilHanrF8nzgjzcjaWK2icn944It";
        if (r3 == null) goto L43;
        boolean r13 = true;
    L34:
        AbstractC3336Ha.A05(r13, A0I(610, 22, 16));
        if (childAtomType == (-1)) goto L42;
        boolean r14 = true;
    L37:
        AbstractC3336Ha.A05(r14, A0I(640, 22, 118));
        C3228Cf r5 = A0D(r10, childAtomType, childAtomSize, r4);
        if (r5 == null) goto L41;
    L39:
        AbstractC3336Ha.A05(r9, A0I(670, 22, 49));
        return Pair.create(r3, r5);
    L41:
        r9 = false;
        goto L39
    L42:
        r14 = false;
        goto L37
    L43:
        r13 = false;
        goto L34
    L48:
        throw new RuntimeException();
    L24:
        if (A0I(558, 4, 73).equals(r4) == true) goto L29;
        if (A0I(570, 4, 77).equals(r4) == true) goto L29;
        if (A0I(562, 4, 125).equals(r4) == true) goto L29;
        return null;
    L44:
        A01[1] = "yPyTXv33PIzdo";
        if (A0I(566, 4, 77).equals(r4) == true) goto L29;
        goto L29
    }

    public static Pair<Integer, C3228Cf> A09(C3361Hz r6, int r7, int r8) {
        int r5 = r6.A06();
    L3:
        int r3 = r5 - r7;
        if (A01[3].charAt(18) == 'y') goto L20;
        A01[6] = "VuSqoU71mDFleviScFynwgGpV5GSmBmr";
        if (r3 >= r8) goto L17;
        r6.A0Y(r5);
        int r4 = r6.A08();
        if (r4 <= 0) goto L16;
        boolean r9 = true;
    L10:
        AbstractC3336Ha.A05(r9, A0I(574, 32, 87));
        int childAtomSize = r6.A08();
        int childPosition = CJ.A14;
        if (childAtomSize != childPosition) goto L15;
        Pair<Integer, C3228Cf> r0 = A08(r6, r5, r4);
        if (r0 == null) goto L15;
        return r0;
    L15:
        r5 = r5 + r4;
        goto L3
    L16:
        r9 = false;
        goto L10
    L17:
        return null;
    L20:
        throw new RuntimeException();
    }

    public static CM A0A(C3361Hz r23, int r24, int r25, String r26, DrmInitData r27, boolean r28) throws C31699v {
        r23.A0Y(12);
        int r3 = r23.A08();
        CM r13 = new CM(r3);
        int childStartPosition = 0;
    L3:
        if (childStartPosition >= r3) goto L86;
        int r7 = r23.A06();
        int r8 = r23.A08();
        if (r8 <= 0) goto L85;
        boolean r5 = true;
    L7:
        AbstractC3336Ha.A05(r5, A0I(574, 32, 87));
        int r6 = r23.A08();
        if (r6 == CJ.A07) goto L32;
        int r9 = CJ.A08;
        if (A01[4].charAt(24) != 'i') goto L12;
        A01[2] = "XfWsLr5EskpQolouThrY0L7T3EnzbtXq";
        if (r6 == r9) goto L32;
        if (r6 == CJ.A0S) goto L32;
        int r10 = CJ.A0m;
        if (A01[7].length() == 14) goto L12;
        String[] r2 = A01;
        r2[0] = "z";
        r2[5] = "6";
        if (r6 == r10) goto L32;
        if (r6 == CJ.A0Y) goto L32;
        if (r6 == CJ.A0X) goto L32;
        if (r6 == CJ.A0t) goto L32;
        if (r6 == CJ.A1T) goto L32;
        int r11 = CJ.A1U;
        if (A01[4].charAt(24) == 'i') goto L34;
        if (r6 == r11) goto L32;
    L38:
        if (r6 != CJ.A0l) goto L40;
    L67:
        A0M(r23, r6, r7, r8, r24, r26, r28, r27, r13, childStartPosition);
    L33:
        r23.A0Y(r7 + r8);
        childStartPosition = childStartPosition + 1;
        goto L3
    L40:
        if (r6 == CJ.A0R) goto L67;
        if (r6 == CJ.A05) goto L67;
        int r12 = CJ.A0N;
        if (A01[6].charAt(18) == 'y') goto L68;
        A01[7] = "sstJHJE2SSSA0gl";
        if (r6 == r12) goto L67;
    L48:
        if (r6 == CJ.A0J) goto L67;
        if (r6 == CJ.A0K) goto L67;
        if (r6 == CJ.A0L) goto L67;
        if (r6 == CJ.A0M) goto L67;
        if (r6 == CJ.A0w) goto L67;
        if (r6 == CJ.A0x) goto L67;
        if (r6 == CJ.A0b) goto L67;
        if (r6 == CJ.A15) goto L67;
        if (r6 == CJ.A04) goto L67;
        if (r6 == CJ.A06) goto L67;
        if (r6 != CJ.A03) goto L74;
    L81:
        r7 = r7;
        r8 = r8;
        A0L(r23, r6, r7, r8, r24, r26, r13);
        goto L33
    L74:
        if (r6 == CJ.A1P) goto L81;
        if (r6 == CJ.A1X) goto L81;
        if (r6 == CJ.A19) goto L81;
        if (r6 == CJ.A0A) goto L81;
        if (r6 != CJ.A0B) goto L33;
        r13.A02 = Format.A0B(Integer.toString(r24), A0I(315, 27, 43), null, -1, null);
        goto L33
    L68:
        A01[4] = "NowU1j8TXSe0umpE5Ib758xlieALevMk";
        if (r6 == r12) goto L67;
    L34:
        A01[6] = "2YqAUbM6XE3am7qEi8y8ENpTVaXzAM3G";
        if (r6 != r11) goto L38;
    L12:
        throw new RuntimeException();
    L32:
        A0K(r23, r6, r7, r8, r24, r25, r27, r13, childStartPosition);
        goto L33
    L85:
        r5 = false;
        goto L7
    L86:
        return r13;
    }

    public static Metadata A0F(XS r7, boolean r8) {
        if (r8 == false) goto L5;
        return null;
    L5:
        C3361Hz r5 = r7.A00;
        r5.A0Y(8);
    L7:
        if (r5.A04() < 8) goto L13;
        int atomPosition = r5.A06();
        int r2 = r5.A08();
        if (r5.A08() == CJ.A0h) goto L10;
        r5.A0Z(r2 - 8);
        goto L7
    L10:
        r5.A0Y(atomPosition);
        return A0H(r5, atomPosition + r2);
    L13:
        return null;
    }

    public static Metadata A0G(C3361Hz r2, int r3) {
        r2.A0Z(8);
        ArrayList r1 = new ArrayList();
    L4:
        if (r2.A06() >= r3) goto L9;
        Id3Frame r0 = CW.A04(r2);
        if (r0 == null) goto L4;
        r1.add(r0);
        goto L4
    L9:
        if (r1.isEmpty() == false) goto L18;
        return null;
    L18:
        return new Metadata(r1);
    }

    public static Metadata A0H(C3361Hz r4, int r5) {
        r4.A0Z(12);
    L3:
        int r3 = r4.A06();
        if (A01[2].charAt(2) == 't') goto L15;
        String[] r2 = A01;
        r2[0] = "B";
        r2[5] = "e";
        if (r3 >= r5) goto L12;
        int r6 = r4.A06();
        int atomType = r4.A08();
        int atomSize = r4.A08();
        int atomPosition = CJ.A0a;
        if (atomSize == atomPosition) goto L9;
        int atomPosition2 = atomType - 8;
        r4.A0Z(atomPosition2);
        goto L3
    L9:
        r4.A0Y(r6);
        return A0G(r4, r6 + atomType);
    L12:
        return null;
    L15:
        throw new RuntimeException();
    }

    public static void A0L(C3361Hz r14, int r15, int r16, int r17, int r18, String r19, CM r20) throws C31699v {
        r14.A0Y((r16 + 8) + 8);
        List r13 = null;
        long r11 = Long.MAX_VALUE;
        if (r15 != CJ.A03) goto L8;
        String r4 = A0I(295, 20, 18);
    L5:
        r20.A02 = Format.A09(Integer.toString(r18), r4, null, -1, 0, r19, -1, null, r11, r13);
        return;
    L8:
        if (r15 != CJ.A1P) goto L11;
        r4 = A0I(388, 28, 55);
        int r3 = (r17 - 8) - 8;
        byte[] r2 = new byte[r3];
        r14.A0c(r2, 0, r3);
        r13 = Collections.singletonList(r2);
        goto L5
    L11:
        if (r15 != CJ.A1X) goto L14;
        r4 = A0I(367, 21, 9);
        goto L5
    L14:
        if (r15 != CJ.A19) goto L17;
        r4 = A0I(295, 20, 18);
        r11 = 0;
        goto L5
    L17:
        if (r15 != CJ.A0A) goto L20;
        r4 = A0I(342, 25, 56);
        r20.A01 = 1;
        goto L5
    L20:
        throw new IllegalStateException();
    }

    public static void A0M(C3361Hz r31, int r32, int childPosition, int r34, int r35, String mimeType, boolean r37, DrmInitData r38, CM r39, int r40) throws C31699v {
        DrmInitData drmInitData = r38;
        int childPosition2 = r32;
        r31.A0Y((childPosition + 8) + 8);
        int quickTimeSoundDescriptionVersion = 0;
        if (r37 == false) goto L65;
        quickTimeSoundDescriptionVersion = r31.A0I();
        r31.A0Z(6);
    L6:
        if (quickTimeSoundDescriptionVersion == 0) goto L8;
        if (quickTimeSoundDescriptionVersion == 1) goto L8;
        if (quickTimeSoundDescriptionVersion != 2) goto L119;
        r31.A0Z(16);
        int r14 = (int) Math.round(r31.A03());
        int r20 = r31.A0H();
        r31.A0Z(20);
    L11:
        int channelCount = r31.A06();
        List r23 = null;
        if (childPosition2 != CJ.A0R) goto L22;
        Pair<Integer, C3228Cf> r9 = A09(r31, childPosition, r34);
        if (A01[2].charAt(2) == 't') goto L118;
        A01[1] = "rXJd0uQKTdLTB";
        if (r9 == null) goto L21;
        childPosition2 = ((Integer) r9.first).intValue();
        if (drmInitData != null) goto L62;
        drmInitData = null;
    L20:
        r39.A03[r40] = (C3228Cf) r9.second;
        goto L21
    L62:
        drmInitData = drmInitData.A02(((C3228Cf) r9.second).A02);
    L21:
        r31.A0Y(channelCount);
        goto L22
    L118:
        throw new RuntimeException();
    L22:
        String r0 = null;
        if (childPosition2 != CJ.A05) goto L30;
        r0 = A0I(426, 9, 14);
    L25:
        byte[] r1 = null;
        int atomType = A01[4].charAt(24);
        if (atomType != 105) goto L28;
        A01[6] = "QyfbMcdO26pfDQU6rlymYH0CLTjMRKBW";
    L68:
        if ((channelCount - childPosition) >= r34) goto L104;
        r31.A0Y(channelCount);
        int childAtomSize = r31.A08();
        if (childAtomSize <= 0) goto L100;
        boolean r11 = true;
    L72:
        AbstractC3336Ha.A05(r11, A0I(574, 32, 87));
        int atomType2 = r31.A08();
        if (atomType2 == CJ.A0T) goto L78;
        if (r37 == true) goto L76;
    L86:
        int r12 = CJ.A0F;
        if (A01[2].charAt(2) == 't') goto L102;
        String[] r13 = A01;
        r13[0] = "Q";
        r13[5] = "M";
        if (atomType2 != r12) goto L92;
        r31.A0Y(channelCount + 8);
        r39.A02 = AQ.A07(r31, Integer.toString(r35), mimeType, drmInitData);
    L84:
        channelCount = channelCount + childAtomSize;
        goto L68
    L92:
        if (atomType2 != CJ.A0I) goto L95;
        r31.A0Y(channelCount + 8);
        r39.A02 = AQ.A08(r31, Integer.toString(r35), mimeType, drmInitData);
        goto L84
    L95:
        if (atomType2 != CJ.A0H) goto L98;
        r39.A02 = Format.A07(Integer.toString(r35), r0, null, -1, -1, r20, r14, null, drmInitData, 0, mimeType);
        goto L84
    L98:
        if (atomType2 != CJ.A06) goto L84;
        r1 = new byte[childAtomSize];
        r31.A0Y(channelCount);
        r31.A0c(r1, 0, childAtomSize);
        goto L84
    L102:
        throw new RuntimeException();
    L76:
        if (atomType2 != CJ.A1W) goto L86;
    L78:
        if (atomType2 != CJ.A0T) goto L85;
        int r8 = channelCount;
    L80:
        if (r8 == (-1)) goto L84;
        Pair<String, byte[]> r2 = A07(r31, r8);
        r0 = (String) r2.first;
        r1 = (byte[]) r2.second;
        if (A0I(467, 15, 17).equals(r0) == false) goto L84;
        Pair<Integer, Integer> r10 = AbstractC3340He.A03(r1);
        r14 = ((Integer) r10.first).intValue();
        r20 = ((Integer) r10.second).intValue();
        goto L84
    L85:
        r8 = A03(r31, channelCount, childAtomSize);
        goto L80
    L100:
        r11 = false;
        goto L72
    L104:
        if (r39.A02 != null) goto L130;
        if (r0 != null) goto L107;
        return;
    L107:
        if (A0I(492, 9, 73).equals(r0) == false) goto L114;
        int atomType3 = 2;
    L109:
        String r15 = Integer.toString(r35);
        if (r1 != null) goto L113;
    L111:
        r39.A02 = Format.A06(r15, r0, null, -1, -1, r20, r14, atomType3, r23, drmInitData, 0, mimeType);
        return;
    L113:
        r23 = Collections.singletonList(r1);
        goto L111
    L114:
        atomType3 = -1;
        goto L109
    L130:
        return;
    L28:
        throw new RuntimeException();
    L30:
        if (childPosition2 != CJ.A0N) goto L33;
        r0 = A0I(457, 10, 114);
        goto L25
    L33:
        if (childPosition2 != CJ.A0J) goto L36;
        r0 = A0I(501, 13, 123);
        goto L25
    L36:
        if (childPosition2 != CJ.A0L) goto L38;
    L39:
        r0 = A0I(514, 16, 48);
        goto L25
    L38:
        if (childPosition2 == CJ.A0M) goto L39;
        if (childPosition2 != CJ.A0K) goto L44;
        r0 = A0I(530, 28, 108);
        goto L25
    L44:
        if (childPosition2 != CJ.A0w) goto L47;
        r0 = A0I(416, 10, 48);
        goto L25
    L47:
        if (childPosition2 != CJ.A0x) goto L50;
        r0 = A0I(445, 12, 8);
        goto L25
    L50:
        if (childPosition2 != CJ.A0b) goto L52;
    L53:
        r0 = A0I(492, 9, 73);
        goto L25
    L52:
        if (childPosition2 == CJ.A15) goto L53;
        if (childPosition2 != CJ.A04) goto L57;
        r0 = A0I(482, 10, 95);
        goto L25
    L57:
        int atomType4 = CJ.A06;
        int atomType5 = A01[7].length();
        if (atomType5 == 14) goto L116;
        A01[1] = "HdbKXAaE1rDpPSyLEE9ktT";
        if (childPosition2 != atomType4) goto L25;
        r0 = A0I(435, 10, LocationRequest.PRIORITY_NO_POWER);
        goto L25
    L116:
        throw new RuntimeException();
    L119:
        return;
    L8:
        r20 = r31.A0I();
        r31.A0Z(6);
        r14 = r31.A0F();
        if (quickTimeSoundDescriptionVersion != 1) goto L11;
        r31.A0Z(16);
        goto L11
    L65:
        r31.A0Z(8);
        goto L6
    }

    public static boolean A0N(long[] r6, long r7, long r9, long r11) {
        int r3 = r6.length - 1;
        int latestDelayIndex = IF.A06(3, 0, r3);
        int lastIndex = r6.length;
        int r4 = IF.A06(lastIndex - 3, 0, r3);
        if (r6[0] <= r9) goto L5;
    L11:
        return false;
    L5:
        if (r9 >= r6[latestDelayIndex]) goto L11;
        if (r6[r4] >= r11) goto L11;
        if (r11 > r7) goto L11;
        return true;
    }

    public static byte[] A0O(C3361Hz r7, int r8, int r9) {
        int r3 = r8 + 8;
    L3:
        int r4 = r3 - r8;
        String[] r2 = A01;
        String r1 = r2[0];
        String r0 = r2[5];
        int r5 = r1.length();
        int childPosition = r0.length();
        if (r5 != childPosition) goto L6;
        A01[2] = "hiyhCkw83qioTZht4ycME2aPtqNlSya0";
        if (r4 >= r9) goto L17;
        r7.A0Y(r3);
        int r6 = r7.A08();
        int r10 = r7.A08();
        int r11 = CJ.A0r;
        int childAtomSize = A01[2].charAt(2);
        if (childAtomSize == 116) goto L6;
        String[] r12 = A01;
        r12[0] = "K";
        r12[5] = "V";
        if (r10 == r11) goto L13;
        r3 = r3 + r6;
        goto L3
    L13:
        int childPosition2 = r3 + r6;
        return Arrays.copyOfRange(r7.A00, r3, childPosition2);
    L17:
        if (A01[4].charAt(24) == 'i') goto L19;
        return null;
    L19:
        A01[6] = "op0Xll27WP2wTMdM3NyEU8fL7oyu7ROp";
        return null;
    L6:
        throw new RuntimeException();
    }
}
