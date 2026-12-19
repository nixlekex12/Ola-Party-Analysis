package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum J5 extends Enum<J5> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ J5[] A03 = null;
    public static final J5 A04 = null;
    public static final J5 A05 = null;
    public static final J5 A06 = null;
    public static final J5 A07 = null;
    public static final J5 A08 = null;
    public static final J5 A09 = null;
    public static final J5 A0A = null;
    public static final J5 A0B = null;
    public static final J5 A0C = null;
    public static final J5 A0D = null;
    public static final J5 A0E = null;
    public static final J5 A0F = null;
    public static final J5 A0G = null;
    public static final J5 A0H = null;
    public static final J5 A0I = null;
    public static final J5 A0J = null;
    public static final J5 A0K = null;
    public static final J5 A0L = null;
    public static final J5 A0M = null;
    public static final J5 A0N = null;
    public static final J5 A0O = null;
    public static final J5 A0P = null;
    public static final J5 A0Q = null;
    public static final J5 A0R = null;
    public static final J5 A0S = null;
    public static final J5 A0T = null;
    public static final J5 A0U = null;
    public static final J5 A0V = null;
    public static final J5 A0W = null;
    public static final J5 A0X = null;
    public String A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 28);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{36, 33, 58, 55, 32, 53, 42, 55, 49, 44, 43, 34, 108, 105, 114, 126, 104, 97, 104, 110, 121, 100, 98, 99, 43, 59, 38, 62, 58, 44, 59, 54, 58, 44, 58, 58, 32, 38, 39, 53, 58, Utf8.REPLACEMENT_BYTE, 53, 61, 41, 49, 35, 55, 36, 50, 26, 21, 22, 10, 28, 8, 7, 4, 24, 14, 20, 9, 25, 4, 28, 24, 14, 20, 29, 2, 14, 28, 100, 101, 98, 117, 103, 41, 52, 35, 44, 32, 36, 46, 50, 62, 41, 38, 50, 33, 44, 52, 40, Utf8.REPLACEMENT_BYTE, 50, 40, 59, 40, 35, 57, 21, 6, 29, 29, 22, 31, 12, 31, 28, 20, 20, 26, 29, 20, 41, 45, 48, 50, 37, 51, 51, 41, 47, 46, 73, 78, 86, 65, 76, 73, 68, 65, 84, 73, 79, 78, 107, 98, 116, 116, 120, 116, 115, 117, 110, 100, 115, 120, 116, 98, 100, 104, 105, 99, 120, 100, 111, 102, 105, 105, 98, 107, 120, 110, 106, 119, 117, 98, 116, 116, 110, 104, 105, 98, 109, 120, 101, 122, 105, 115, 122, 101, 105, 123, 49, 62, 41, 54, 56, 62, 43, 54, 48, 49, 5, 9, 31, 6, 31, 25, 118, 127, 127, 102, 109, 120, 107, 126, 124, 109, 102, 122, 117, 112, 122, 114, 29, 2, 23, 28, 13, 30, 27, 28, 25, 12, 16, 29, 5, 29, 30, 16, 25, 3, 17, 25, 8, 14, 21, 31, 15, 65, 67, 84, 71, 88, 84, 70, 78, 88, 92, 65, 67, 84, 66, 66, 88, 94, 95, 11, 29, 27, 23, 22, 28, 7, 27, 16, 25, 22, 22, 29, 20, 7, 17, 21, 8, 10, 29, 11, 11, 17, 23, 22, 40, 62, 56, 52, 53, Utf8.REPLACEMENT_BYTE, 36, 56, 51, 58, 53, 53, 62, 55, 36, 45, 50, Utf8.REPLACEMENT_BYTE, 62, 52, 52, 47, 40, 48, 56, 38, 35, 56, 36, 38, 43, 43, 34, 35, 95, 88, 67, 94, 73, 109, 105, 119, 110, 123, 97, 106, 113, 97, 125, 114, 119, 125, 117, 99, 114, 100, 99, 20, 23, 15, 31, 19, 20, 5, 16, 120, 123, 99, 115, 127, 120, 105, 124, 115, 111, 109, 98, 111, 105, 96, 44, 42, 60, 43, 38, 43, 60, 45, 44, 43, 55, 116, 107, 102, 103, 109, 10, 28, 9, 30, 21, 2, 28, 19, 25, 2, 5, 2, 16, 20, 19, 20, 16, 20, 7, 24, 25, 23, 18, 41, 5, 19, 26, 19, 21, 2, 31, 25, 24, 16, 0, 29, 5, 1, 23, 45, 4, 27, 23, 5, 45, 17, 30, 29, 1, 23, 22, 11, 27, 6, 30, 26, 12, 27, 54, 26, 12, 26, 26, 0, 6, 7, 9, 6, 3, 9, 1, 53, 13, 31, 11, 24, 14, 121, 118, 117, 105, 127, 96, 97, 102, 113, 99, 78, 83, 68, 75, 71, 67, 73, 117, 89, 78, 65, 117, 70, 75, 83, 79, 88, 117, 79, 92, 79, 68, 94, 99, 103, 122, 120, 111, 121, 121, 99, 101, 100, 123, 124, 100, 115, 126, 123, 118, 115, 102, 123, 125, 124, 73, 64, 86, 86, 122, 86, 81, 87, 76, 70, 81, 122, 86, 64, 70, 74, 75, 65, 122, 70, 77, 68, 75, 75, 64, 73, 122, 76, 72, 85, 87, 64, 86, 86, 76, 74, 75, 75, 68, 81, 76, 83, 64, 122, 83, 76, 64, 82, 83, 92, 75, 84, 90, 92, 73, 84, 82, 83, 18, 30, 8, 17, 8, 14, 72, 65, 65, 120, 83, 70, 85, 64, 66, 83, 120, 68, 75, 78, 68, 76, 53, 42, Utf8.REPLACEMENT_BYTE, 52, 5, 54, 51, 52, 49, 12, 16, 29, 5, 29, 30, 16, 25, 35, 17, 25, 8, 14, 21, 31, 15, 99, 97, 118, 101, 122, 118, 100, 76, 122, 126, 99, 97, 118, 96, 96, 122, 124, 125, 30, 8, 14, 2, 3, 9, 50, 14, 5, 12, 3, 3, 8, 1, 50, 4, 0, 29, 31, 8, 30, 30, 4, 2, 3, 4, 18, 20, 24, 25, 19, 40, 20, 31, 22, 25, 25, 18, 27, 40, 1, 30, 19, 18, 24, 31, 4, 3, 27, 51, 13, 8, 51, 15, 13, 0, 0, 9, 8, 2, 5, 30, 3, 20, 38, 34, 60, 37, 48, 10, 54, 57, 60, 54, 62, 58, 43, 61, 58, 108, 111, 119, 71, 107, 108, 125, 104, 71, 123, 121, 118, 123, 125, 116, 72, 75, 83, 99, 79, 72, 89, 76, 99, 88, 85, 93, 80, 83, 91, 38, 32, 54, 33, 12, 33, 54, 39, 38, 33, 61, 25, 20, 51, 10, 25, 2, 2, 9, 0, 90, 69, 72, 73, 67, 114, 100, 113, 102, 109, 90, 100, 107, 97, 90, 125, 90, 104, 108, 107, 108, 104, 108, 127, 96, 97, 122, 93, 109, 119, 118};
    }

    static {
        A02 = new String[]{"pTWsWF2qz8Xr2QvNaoeX4WQy7B5K1AFD", "7iAt0ZQxlGPQ5tCLEuhHxDXKOxsROBn5", "RGBijebKMO9pnGzWLafy", "8GKiNnUVprvv3BQA7RRGlTYk7sqsrZd2", "dbszNjxVwRAY2WZF", "mcSvbra1TWloRdhWTFL80td7BovB7Z6D", "FcsNCE2HBJuao8xA2rTiJTUxq38jGWif", "poMRnmB7rAFaE3bMUxI6O2dxmVQ0Moe"};
        A02();
        J5 r34 = new J5(A01(337, 4, 43), 0, A01(710, 4, 82));
        A0S = r34;
        J5 r33 = new J5(A01(24, 15, 117), 1, A01(431, 15, 117));
        A06 = r33;
        J5 r32 = new J5(A01(50, 5, 69), 2, A01(457, 5, 6));
        A08 = r32;
        J5 r31 = new J5(A01(304, 14, 123), 3, A01(680, 14, 112));
        A0P = r31;
        J5 r30 = new J5(A01(114, 10, 124), 4, A01(490, 10, 22));
        A0D = r30;
        J5 r29 = new J5(A01(259, 25, 68), 5, A01(635, 25, 113));
        A0N = r29;
        J5 r28 = new J5(A01(284, 20, 103), 6, A01(660, 20, 107));
        A0O = r28;
        J5 r27 = new J5(A01(136, 37, 59), 7, A01(512, 37, 57));
        A0F = r27;
        J5 r26 = new J5(A01(124, 12, 28), 8, A01(500, 12, 14));
        A0E = r26;
        J5 r25 = new J5(A01(318, 5, 16), 9, A01(694, 5, 109));
        A0Q = r25;
        J5 r24 = new J5(A01(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 16, 37), 10, A01(576, 16, 59));
        A0J = r24;
        J5 r23 = new J5(A01(216, 9, 78), 11, A01(592, 9, 70));
        A0K = r23;
        J5 r22 = new J5(A01(173, 11, 48), 12, A01(549, 11, 57));
        A0G = r22;
        J5 r21 = new J5(A01(375, 5, 62), 13, A01(764, 5, 48));
        A0W = r21;
        J5 r20 = new J5(A01(364, 11, 101), 14, A01(744, 11, 79));
        A0V = r20;
        J5 r19 = new J5(A01(0, 12, 121), 15, A01(790, 5, 30));
        A04 = r19;
        J5 r18 = new J5(A01(241, 18, 13), 16, A01(617, 18, 15));
        A0M = r18;
        J5 r14 = new J5(A01(12, 12, 49), 17, A01(401, 12, 106));
        A05 = r14;
        J5 r13 = new J5(A01(39, 11, 106), 18, A01(446, 11, 118));
        A07 = r13;
        J5 r12 = new J5(A01(341, 8, 92), 19, A01(729, 15, 32));
        A0T = r12;
        J5 r11 = new J5(A01(349, 15, 48), 20, A01(714, 15, 4));
        A0U = r11;
        J5 r10 = new J5(A01(323, 14, 34), 21, A01(699, 11, 73));
        A0R = r10;
        J5 r9 = new J5(A01(55, 17, 87), 22, A01(413, 18, 110));
        A09 = r9;
        J5 r8 = new J5(A01(380, 21, 65), 23, A01(769, 21, 25));
        A0X = r8;
        J5 r7 = new J5(A01(100, 14, 79), 24, A01(755, 9, 112));
        A0C = r7;
        J5 r6 = new J5(A01(225, 16, 64), 25, A01(601, 16, 96));
        A0L = r6;
        J5 r5 = new J5(A01(77, 23, 113), 26, A01(467, 23, 54));
        A0B = r5;
        J5 r4 = new J5(A01(194, 6, 86), 27, A01(570, 6, 97));
        A0I = r4;
        J5 r3 = new J5(A01(72, 5, 60), 28, A01(462, 5, 24));
        A0A = r3;
        J5 r15 = new J5(A01(184, 10, 99), 29, A01(560, 10, 33));
        A0H = r15;
        A03 = new J5[]{r34, r33, r32, r31, r30, r29, r28, r27, r26, r25, r24, r23, r22, r21, r20, r19, r18, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r15};
    }

    public J5(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static J5 A00(String r5) {
        J5[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        J5 r1 = r4[r2];
        if (r1.A00.equalsIgnoreCase(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        String[] r6 = A02;
        String r7 = r6[3];
        String r8 = r6[6];
        if (r7.charAt(21) != r8.charAt(21)) goto L11;
        A02[7] = "xhmlKR2vVr43obLaG";
        return null;
    L11:
        throw new RuntimeException();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static J5 valueOf(String r1) {
        return (J5) Enum.valueOf(J5.class, r1);
    }

    public static J5[] values() {
        return (J5[]) A03.clone();
    }
}
