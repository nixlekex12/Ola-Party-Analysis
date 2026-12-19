package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3357Hv {
    public static byte[] A00;
    public static int[] A01;
    public static String[] A02;
    public static final byte[] A03 = null;
    public static final float[] A04 = null;
    public static final Object A05 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3356Hu A06(byte[] r19, int r20, int r21) {
        I0 r6 = new I0(r19, r20, r21);
        r6.A07(8);
        int r7 = r6.A05(8);
        r6.A07(16);
        int r12 = r6.A04();
        int r4 = 1;
        boolean r16 = false;
        if (r7 != 100) goto L5;
    L28:
        r4 = r6.A04();
        if (r4 != 3) goto L31;
        r16 = r6.A0A();
    L31:
        r6.A04();
        r6.A04();
        r6.A06();
        if (r6.A0A() == false) goto L48;
        if (r4 == 3) goto L45;
        int r2 = 8;
    L35:
        int r1 = 0;
    L36:
        if (r1 >= r2) goto L48;
        if (r6.A0A() == false) goto L43;
        if (r1 >= 6) goto L44;
        int r0 = 16;
    L42:
        A09(r6, r0);
        goto L43
    L44:
        r0 = 64;
    L43:
        r1 = r1 + 1;
        goto L36
    L45:
        r2 = 12;
    L48:
        int r18 = r6.A04() + 4;
        int r9 = r6.A04();
        int r22 = 0;
        boolean r23 = false;
        int r3 = 1;
        if (r9 != 0) goto L90;
        r22 = r6.A04() + 4;
        if (A02[4].charAt(6) == 's') goto L89;
    L52:
        r6.A04();
        r6.A06();
        int r8 = r6.A04() + 1;
        int r5 = r6.A04() + 1;
        boolean r17 = r6.A0A();
        int r10 = (2 - (r17 ? 1 : 0)) * r5;
        if (r17 == true) goto L55;
        r6.A06();
    L55:
        r6.A06();
        int r13 = r8 * 16;
        int r14 = r10 * 16;
        if (r6.A0A() == false) goto L85;
        int r11 = r6.A04();
        int r15 = r6.A04();
        int r24 = r6.A04();
        int r25 = r6.A04();
        if (r4 != 0) goto L79;
        int r26 = 1;
        int r27 = 2 - (r17 ? 1 : 0);
    L60:
        int r110 = (r11 + r15) * r26;
        if (A02[2].length() == 30) goto L7;
        String[] r28 = A02;
        r28[6] = "K9ZSRxGlh7Ws8i4c0lKuIdr8XNNG4vGX";
        r28[1] = "z3Vhx6GLQ83q5V050JhbnsU4vD8C98vT";
        r13 = r13 - r110;
        r14 = r14 - ((r24 + r25) * r27);
    L63:
        float r111 = 1.0f;
        if (r6.A0A() == false) goto L74;
        if (r6.A0A() == false) goto L74;
        int r29 = r6.A05(8);
        if (r29 != 255) goto L75;
        int r30 = r6.A05(16);
        int r31 = r6.A05(16);
        if (r30 == 0) goto L74;
        if (r31 == 0) goto L74;
        r111 = r30 / r31;
        goto L74
    L75:
        float[] r32 = A04;
        if (r29 >= r32.length) goto L78;
        r111 = r32[r29];
        goto L74
    L78:
        Log.w(A07(0, 11, 38), A07(11, 35, 89) + r29);
    L74:
        return new C3356Hu(r12, r13, r14, r111, r16, r17, r18, r9, r22, r23);
    L7:
        throw new RuntimeException();
    L79:
        if (r4 != 3) goto L84;
        r26 = 1;
    L81:
        if (r4 != 1) goto L83;
        r3 = 2;
    L83:
        r27 = (2 - (r17 ? 1 : 0)) * r3;
        goto L60
    L84:
        r26 = 2;
        goto L81
    L85:
        String[] r33 = A02;
        if (r33[6].charAt(16) == r33[1].charAt(16)) goto L88;
        String[] r34 = A02;
        r34[6] = "rEmuJ6sFB5gWWdCI0T7L47ZB03FBkEHD";
        r34[1] = "kUZJy2qQtWdVgeJj0t3oDkGmETEmhFuj";
        goto L63
    L88:
        String[] r35 = A02;
        r35[5] = "DSl3hQKuabn38CmnzrECcwmRq5HwdYpG";
        r35[0] = "fA6X51zRtxq1lySt2ARPPLPLlCaXaXco";
        goto L63
    L89:
        String[] r36 = A02;
        r36[6] = "0FcrA39w8cpWUUBY0PhZdDl2WVIzmr3H";
        r36[1] = "bEwoHyJue3o3gWd30VLAmFgh8fIWiG5R";
        goto L52
    L90:
        if (r9 != 1) goto L52;
        r23 = r6.A0A();
        r6.A03();
        r6.A03();
        long r37 = r6.A04();
        int r112 = 0;
    L93:
        if (r112 >= r37) goto L52;
        r6.A04();
        r112 = r112 + 1;
        goto L93
    L5:
        if (A02[4].charAt(6) != 's') goto L7;
        String[] r38 = A02;
        r38[5] = "yVhhMtRnqXgY1Kb3O7KmUsZDbX87nSR0";
        r38[0] = "CScaMkkS4ynj4HoVSfcs8Df7mB4vIw2E";
        if (r7 == 110) goto L28;
        if (r7 == 122) goto L28;
        if (r7 == 244) goto L28;
        if (r7 == 44) goto L28;
        if (r7 == 83) goto L28;
        if (r7 == 86) goto L28;
        String[] r39 = A02;
        if (r39[5].charAt(21) == r39[0].charAt(21)) goto L46;
        A02[2] = "JhuiEkWh4gR2K7eJg";
        if (r7 == 118) goto L28;
    L25:
        if (r7 == 128) goto L28;
        if (r7 != 138) goto L48;
    L46:
        if (r7 == 118) goto L28;
        goto L28
    }

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 29);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A08() {
        A00 = new byte[]{117, 90, 87, 110, 85, 82, 79, 110, 79, 82, 87, 17, 42, 33, 60, 52, 33, 39, 48, 33, 32, 100, 37, 55, 52, 33, 39, 48, 27, 54, 37, 48, 45, 43, 27, 45, 32, 39, 100, 50, 37, 40, 49, 33, 126, 100, 30, 1, 12, 13, 7, 71, 9, 30, 11, 85, 74, 71, 70, 76, 12, 75, 70, 85, 64};
    }

    static {
        A02 = new String[]{"NtIRWyZV8H4fZGcEpCmcKf3IqD05aRmR", "GeJrrdqpTOChTmOZ0a7zD9rW5xWuwwPC", "fB9woPX", "60Ey3AJYIgulbHGVt5ok32wwr6OtRAhs", "ywmal8sml3QBlriqnsJwUXbJL0wOA6tO", "h15JbuXclRunjao1u8Y3u6XMQgnEqNxE", "VnL2Csv3rCYD2ISe0PbhclEmcnjJ2Dil", "pqWxkCx1Owc6AlIW11IRV9LZfrwFezHs"};
        A08();
        A03 = new byte[]{0, 0, 0, 1};
        A04 = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        A05 = new Object();
        A01 = new int[10];
    }

    public static int A00(byte[] r1, int r2) {
        return (r1[r2 + 3] & 126) >> 1;
    }

    public static int A01(byte[] r1, int r2) {
        return r1[r2 + 3] & 31;
    }

    public static int A02(byte[] r8, int r9) {
        Object r7 = A05;
        monitor-enter(r7);
        int scratchEscapeCount = 0;
        int i = 0;
    L5:
        if (scratchEscapeCount >= r9) goto L12;
        scratchEscapeCount = A03(r8, scratchEscapeCount, r9);     // Catch: Throwable -> L18
        if (scratchEscapeCount >= r9) goto L5;
        int[] r1 = A01;     // Catch: Throwable -> L18
        if (r1.length > i) goto L11;
        A01 = Arrays.copyOf(r1, r1.length * 2);     // Catch: Throwable -> L18
    L11:
        A01[i] = scratchEscapeCount;     // Catch: Throwable -> L18
        scratchEscapeCount = scratchEscapeCount + 3;     // Catch: Throwable -> L18
        i = i + 1;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L12:
        int r10 = r9 - i;     // Catch: Throwable -> L18
        int unescapedPosition = 0;
        int escapedPosition = 0;
        int unescapedLength = 0;
    L13:
        if (unescapedLength >= i) goto L15;
        int scratchEscapeCount2 = A01[unescapedLength];     // Catch: Throwable -> L18
        int scratchEscapeCount3 = scratchEscapeCount2 - unescapedPosition;     // Catch: Throwable -> L18
        System.arraycopy(r8, unescapedPosition, r8, escapedPosition, scratchEscapeCount3);     // Catch: Throwable -> L18
        int escapedPosition2 = escapedPosition + scratchEscapeCount3;     // Catch: Throwable -> L18
        int position = escapedPosition2 + 1;     // Catch: Throwable -> L18
        r8[escapedPosition2] = 0;     // Catch: Throwable -> L18
        escapedPosition = position + 1;     // Catch: Throwable -> L18
        r8[position] = 0;     // Catch: Throwable -> L18
        unescapedPosition = unescapedPosition + (scratchEscapeCount3 + 3);     // Catch: Throwable -> L18
        unescapedLength = unescapedLength + 1;     // Catch: Throwable -> L18
        goto L13
    L15:
        System.arraycopy(r8, unescapedPosition, r8, escapedPosition, r10 - escapedPosition);     // Catch: Throwable -> L18
        monitor-exit(r7);     // Catch: Throwable -> L18
        return r10;
    }

    public static int A03(byte[] r2, int r3, int r4) {
    L2:
        int i = r4 - 2;
        if (r3 >= i) goto L12;
        int i2 = r2[r3];
        if (i2 != 0) goto L11;
        int i3 = r3 + 1;
        if (r2[i3] != 0) goto L11;
        int i4 = r3 + 2;
        if (r2[i4] != 3) goto L11;
        return r3;
    L11:
        r3 = r3 + 1;
        goto L2
    L12:
        return r4;
    }

    public static int A04(byte[] r8, int r9, int r10, boolean[] r11) {
        int r5 = r10 - r9;
        boolean r7 = false;
        if (r5 < 0) goto L8;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        if (r5 != 0) goto L10;
        return r10;
    L10:
        if (r11 != null) goto L12;
    L31:
        int r2 = r10 - 1;
        int r1 = r9 + 2;
    L32:
        if (r1 >= r2) goto L49;
        int length = r8[r1];
        if ((length & 254) != 0) goto L35;
        int length2 = r1 - 2;
        if (r8[length2] != 0) goto L48;
        int length3 = r1 - 1;
        if (r8[length3] != 0) goto L48;
        int length4 = r8[r1];
        if (length4 != 1) goto L48;
        if (r11 == null) goto L44;
        A0B(r11);
    L44:
        int r3 = r1 - 2;
        if (A02[2].length() == 30) goto L56;
        String[] r4 = A02;
        r4[5] = "cwZIqZ1AW63JkQ3pIqo9DKAUVDIU8B2n";
        r4[0] = "C4ULzJ2O8tT1dK0koFoE4t7X4OAunQC5";
        return r3;
    L56:
        throw new RuntimeException();
    L48:
        r1 = r1 - 2;
    L35:
        r1 = r1 + 3;
        goto L32
    L49:
        if (r11 == null) goto L90;
        if (r5 <= 2) goto L57;
        int length5 = r10 - 3;
        if (r8[length5] != 0) goto L98;
        int length6 = r10 - 2;
        byte r6 = r8[length6];
        String[] r12 = A02;
        String r13 = r12[6];
        String r14 = r12[1];
        int r15 = r13.charAt(16);
        int length7 = r14.charAt(16);
        if (r15 != length7) goto L56;
        String[] r16 = A02;
        r16[5] = "3nijOMlfzKgjywxgx1aIEuQEOVvcrnGF";
        r16[0] = "mhxYTAHU7iRAJ8bI14cg8xnokscJO5gc";
        if (r6 != 0) goto L98;
        int length8 = r10 - 1;
        byte r17 = r8[length8];
        String[] r18 = A02;
        String r19 = r18[5];
        String r20 = r18[0];
        int r21 = r19.charAt(21);
        int length9 = r20.charAt(21);
        if (r21 == length9) goto L100;
        String[] r22 = A02;
        r22[3] = "9ZCFGjZIw1dXFFVp2oTHQfikOa97hWgs";
        r22[7] = "4W5bkIHCCYZDsaIH6FljQxOPKIhpSySs";
        if (r17 != 1) goto L98;
        boolean r23 = true;
    L79:
        r11[0] = r23;
        if (r5 <= 1) goto L93;
        int length10 = r10 - 2;
        if (r8[length10] != 0) goto L91;
        int length11 = r10 - 1;
        if (r8[length11] != 0) goto L91;
        boolean r24 = true;
    L86:
        r11[1] = r24;
        int length12 = r10 - 1;
        if (r8[length12] != 0) goto L89;
        r7 = true;
    L89:
        r11[2] = r7;
    L91:
        r24 = false;
        goto L86
    L93:
        if (r11[2] == false) goto L97;
        int length13 = r10 - 1;
        if (r8[length13] != 0) goto L97;
        r24 = true;
    L97:
        r24 = false;
        goto L86
    L100:
        throw new RuntimeException();
    L98:
        r23 = false;
        goto L79
    L57:
        if (r5 != 2) goto L67;
        if (r11[2] == false) goto L65;
        int length14 = r10 - 2;
        if (r8[length14] != 0) goto L65;
        int length15 = r10 - 1;
        if (r8[length15] != 1) goto L65;
        r23 = true;
    L65:
        r23 = false;
        goto L79
    L67:
        if (r11[1] == false) goto L71;
        int length16 = r10 - 1;
        if (r8[length16] != 1) goto L71;
        r23 = true;
    L71:
        r23 = false;
    L90:
        return r10;
    L12:
        if (r11[0] == false) goto L15;
        A0B(r11);
        int length17 = r9 - 3;
        return length17;
    L15:
        if (r5 > 1) goto L17;
    L22:
        if (r5 <= 2) goto L31;
        if (r11[2] == false) goto L31;
        int length18 = r8[r9];
        if (length18 != 0) goto L31;
        int length19 = r9 + 1;
        if (r8[length19] != 1) goto L31;
        A0B(r11);
        int length20 = r9 - 1;
        return length20;
    L17:
        if (r11[1] == false) goto L22;
        int length21 = r8[r9];
        if (length21 != 1) goto L22;
        A0B(r11);
        int length22 = r9 - 2;
        return length22;
    L8:
        r0 = false;
        goto L5
    }

    public static C3355Ht A05(byte[] r2, int r3, int r4) {
        I0 r1 = new I0(r2, r3, r4);
        r1.A07(8);
        int r5 = r1.A04();
        int seqParameterSetId = r1.A04();
        r1.A06();
        return new C3355Ht(r5, seqParameterSetId, r1.A0A());
    }

    public static void A09(I0 r6, int r7) {
        int r5 = 8;
        int deltaScale = 8;
        int r4 = 0;
    L3:
        if (r4 >= r7) goto L13;
        if (deltaScale == 0) goto L6;
        int lastScale = r6.A03();
        deltaScale = ((lastScale + r5) + 256) % 256;
    L6:
        if (deltaScale != 0) goto L12;
    L7:
        String[] r2 = A02;
        String r1 = r2[6];
        String r3 = r2[1];
        int nextScale = r1.charAt(16);
        int lastScale2 = r3.charAt(16);
        if (nextScale != lastScale2) goto L10;
        String[] r8 = A02;
        r8[3] = "KXMRoqtdhshm8G74asFo5uqDFob0Iegs";
        r8[7] = "VTZDrARlCd8p2vM8k7YrNOP12vylJmks";
        r4 = r4 + 1;
        goto L3
    L10:
        throw new RuntimeException();
    L12:
        r5 = deltaScale;
        goto L7
    }

    public static void A0A(ByteBuffer r8) {
        int r4 = r8.position();
        int r6 = 0;
        int r5 = 0;
    L3:
        int length = r5 + 1;
        if (length >= r4) goto L26;
        int length2 = r8.get(r5);
        int value = length2 & 255;
        if (r6 != 3) goto L19;
        int consecutiveZeros = A02[4].charAt(6);
        if (consecutiveZeros != 115) goto L10;
        A02[2] = "cLm552F16buuPP9xMufxVHaN";
        if (value != 1) goto L21;
        int length3 = r5 + 1;
        int consecutiveZeros2 = r8.get(length3) & 31;
        if (consecutiveZeros2 != 7) goto L21;
        ByteBuffer r1 = r8.duplicate();
        int length4 = r5 - 3;
        r1.position(length4);
        r1.limit(r4);
        r8.position(0);
        r8.put(r1);
        int consecutiveZeros3 = A02[4].charAt(6);
        if (consecutiveZeros3 == 115) goto L24;
        String[] r2 = A02;
        r2[3] = "6nmXEFQWU8IXvuDOHtOk9CPNFswxHRRs";
        r2[7] = "sRzFReGlCKeKmBP91kaLZyOllIcQLpOs";
        return;
    L24:
        String[] r3 = A02;
        r3[5] = "MM5ABksrrLy98KCtfJajpuklss5i1OmF";
        r3[0] = "sCLzk23Fd4ag3qXWex39LdUh6FJSiknG";
        return;
    L21:
        if (value == 0) goto L23;
        r6 = 0;
    L23:
        r5 = r5 + 1;
        goto L3
    L10:
        throw new RuntimeException();
    L19:
        if (value != 0) goto L21;
        r6 = r6 + 1;
        goto L21
    L26:
        r8.clear();
    }

    public static void A0B(boolean[] r2) {
        r2[0] = false;
        r2[1] = false;
        r2[2] = false;
    }

    public static boolean A0C(String r4, byte r5) {
        if (A07(46, 9, 117).equals(r4) == false) goto L7;
        if ((r5 & 31) != 6) goto L7;
        return true;
    L7:
        if (A07(55, 10, 62).equals(r4) == true) goto L9;
    L11:
        return false;
    L9:
        if (((r5 & 126) >> 1) != 39) goto L11;
        return true;
    }
}
