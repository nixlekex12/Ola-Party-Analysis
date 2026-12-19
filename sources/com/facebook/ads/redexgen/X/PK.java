package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum PK extends Enum<PK> {
    public static byte[] A01;
    public static final /* synthetic */ PK[] A02 = null;
    public static final PK A03 = null;
    public static final PK A04 = null;
    public static final PK A05 = null;
    public static final PK A06 = null;
    public static final PK A07 = null;
    public static final PK A08 = null;
    public static final PK A09 = null;
    public static final PK A0A = null;
    public static final PK A0B = null;
    public static final PK A0C = null;
    public static final PK A0D = null;
    public static final PK A0E = null;
    public static final PK A0F = null;
    public static final PK A0G = null;
    public static final PK A0H = null;
    public static final PK A0I = null;
    public static final PK A0J = null;
    public static final PK A0K = null;
    public static final PK A0L = null;
    public static final PK A0M = null;
    public static final PK A0N = null;
    public static final PK A0O = null;
    public static final PK A0P = null;
    public final String A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 92);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{-21, -12, -9, -5, -19, 7, -22, -6, -9, -1, -5, -19, -6, -44, -43, -46, -27, -41, -82, -77, -67, -85, -84, -74, -81, -55, -84, -85, -83, -75, -55, -84, -65, -66, -66, -71, -72, -25, -16, -29, -28, -18, -25, 1, -28, -29, -27, -19, 1, -28, -9, -10, -10, -15, -16, -40, -27, -27, -30, -27, -12, 3, -6, -6, 1, -15, 0, -13, -13, -4, 22, 37, 30, 30, 21, 28, -41, -48, -35, -45, -37, -44, -18, -46, -29, -48, -62, -69, -56, -66, -58, -65, -39, -64, -68, -52, -48, 20, 21, 16, 17, 43, 34, 21, 16, 17, 27, 21, 25, 28, 30, 17, 31, 31, 21, 27, 26, 25, 14, 34, 27, 16, 21, 44, 14, 17, 44, 31, 18, 29, 28, 31, 33, 22, 27, 20, -22, -19, -27, -30, -22, -23, -38, -12, -21, -34, -39, -38, -28, -33, -42, -24, -16, -41, -26, -33, -33, -42, -35, -24, -23, -34, -25, -8, -27, -30, -25, -28, -31, -46, -26, -28, -42, -16, -25, -38, -43, -42, -32, -20, -24, -35, -11, -5, -14, -27, -32, -31, -21, 28, 15, 11, 14, 41, 29, 30, 28, 19, 24, 17, -2, -15, 3, -19, -2, -16, 11, -17, -5, -7, -4, -8, -15, 0, -15, -75, -83, -85, -78, -63, -72, -85, -90, -89, -79, -36, -43, -46, -43, -42, -34, -43, -37, -42, -51, -40, -55, -29, -41, -40, -42, -51, -46, -53, 11, 20, 23, 27, 13, 7, 10, 26, 23, 31, 27, 13, 26, -62, -61, -64, -45, -59, -45, -40, -30, -48, -47, -37, -44, -50, -47, -48, -46, -38, -50, -47, -28, -29, -29, -34, -35, 42, 51, 38, 39, 49, 42, 36, 39, 38, 40, 48, 36, 39, 58, 57, 57, 52, 51, -62, -49, -49, -52, -49, 19, 34, 27, 27, 18, 25, -47, -54, -41, -51, -43, -50, -56, -52, -35, -54, 33, 26, 39, 29, 37, 30, 24, 31, 27, 43, 47, 23, 24, 19, 20, 14, 37, 24, 19, 20, 30, -20, -16, -13, -11, -24, -10, -10, -20, -14, -15, 40, 29, 49, 42, 31, 36, 27, 29, 32, 27, 46, 33, 44, 43, 46, 48, 37, 42, 35, 27, 34, 40, 43, 51, -44, -41, -49, -35, -27, -28, -43, -49, -26, -39, -44, -43, -33, -40, -49, -31, -55, -48, -33, -40, -40, -49, -42, -37, -36, -47, -38, -53, -40, -43, -38, -41, 69, 54, 74, 72, 58, 52, 75, 62, 57, 58, 68, -14, -18, -29, -5, -31, -8, -21, -26, -25, -15, -32, -30, -43, -29, -43, -34, -28, -49, -42, -27, -36, -36, -29, -45, -30, -43, -43, -34, -39, -52, -56, -53, -58, -38, -37, -39, -48, -43, -50, 69, 56, 74, 52, 69, 55, 50, 54, 66, 64, 67, Utf8.REPLACEMENT_BYTE, 56, 71, 56, -45, -53, -55, -48, -65, -42, -55, -60, -59, -49, 57, 52, 43, 54, 39, 33, 53, 54, 52, 43, 48, 41};
    }

    static {
        A02();
        PK r27 = new PK(A01(76, 10, 51), 0, A01(310, 10, 13));
        A0A = r27;
        PK r26 = new PK(A01(117, 19, 113), 1, A01(351, 24, 96));
        A0E = r26;
        PK r25 = new PK(A01(0, 13, 76), 2, A01(244, 13, 76));
        A03 = r25;
        PK r24 = new PK(A01(37, 18, 70), 3, A01(281, 18, LocationRequest.PRIORITY_NO_POWER));
        A06 = r24;
        PK r23 = new PK(A01(18, 19, 14), 4, A01(262, 19, 19));
        A05 = r23;
        PK r22 = new PK(A01(107, 10, 112), 5, A01(341, 10, 39));
        A0D = r22;
        PK r21 = new PK(A01(136, 3, 66), 6, A01(375, 3, 12));
        A0F = r21;
        PK r20 = new PK(A01(13, 5, 52), 7, A01(257, 5, 2));
        A04 = r20;
        PK r19 = new PK(A01(70, 6, 116), 8, A01(304, 6, 81));
        A09 = r19;
        PK r18 = new PK(A01(149, 10, 53), 9, A01(388, 10, 14));
        A0H = r18;
        PK r14 = new PK(A01(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 15, 80), 10, A01(457, 15, 119));
        A0M = r14;
        PK r13 = new PK(A01(55, 5, 55), 11, A01(299, 5, 1));
        A07 = r13;
        PK r12 = new PK(A01(139, 10, 57), 12, A01(378, 10, 20));
        A0G = r12;
        PK r11 = new PK(A01(97, 10, 112), 13, A01(331, 10, 83));
        A0C = r11;
        PK r10 = new PK(A01(215, 10, 6), 14, A01(472, 10, 4));
        A0N = r10;
        PK r9 = new PK(A01(179, 10, 64), 15, A01(418, 10, 38));
        A0K = r9;
        PK r8 = new PK(A01(168, 11, 53), 16, A01(407, 11, 121));
        A0J = r8;
        PK r7 = new PK(A01(232, 12, 40), 17, A01(482, 12, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        A0P = r7;
        PK r6 = new PK(A01(189, 11, 110), 18, A01(446, 11, 11));
        A0L = r6;
        PK r5 = new PK(A01(86, 11, 30), 19, A01(320, 11, 93));
        A0B = r5;
        PK r4 = new PK(A01(60, 10, 82), 20, A01(428, 18, 20));
        A08 = r4;
        PK r3 = new PK(A01(159, 9, 61), 21, A01(398, 9, 16));
        A0I = r3;
        PK r15 = new PK(A01(225, 7, 43), 22, A01(0, 0, 107));
        A0O = r15;
        A02 = new PK[]{r27, r26, r25, r24, r23, r22, r21, r20, r19, r18, r14, r13, r12, r11, r10, r9, r8, r7, r6, r5, r4, r3, r15};
    }

    public PK(String r1, int r2, String r3) {
        super(r1, r2);
        this.A00 = r3;
    }

    public static PK A00(String r5) {
        PK[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L9;
        PK r1 = r4[r2];
        if (r1.A00.equalsIgnoreCase(r5) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L9:
        return A0O;
    }

    public static PK valueOf(String r1) {
        return (PK) Enum.valueOf(PK.class, r1);
    }

    public static PK[] values() {
        return (PK[]) A02.clone();
    }
}
