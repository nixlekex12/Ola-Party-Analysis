package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DR {
    public static int A00;
    public static byte[] A01;
    public static String[] A02;
    public static final SparseIntArray A03 = null;
    public static final SparseIntArray A04 = null;
    public static final DG A05 = null;
    public static final HashMap<DO, List<DG>> A06 = null;
    public static final Map<String, Integer> A07 = null;
    public static final Pattern A08 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00() throws DP {
        if (A00 != (-1)) goto L15;
        int r4 = 0;
        int r3 = 0;
        DG r0 = A06(A07(1006, 9, 38), false);
        if (r0 == null) goto L13;
        MediaCodecInfo.CodecProfileLevel[] r2 = r0.A0J();
        int r1 = r2.length;
    L7:
        if (r3 >= r1) goto L10;
        r4 = Math.max(A01(r2[r3].level), r4);
        r3 = r3 + 1;
        goto L7
    L10:
        if (IF.A02 < 21) goto L16;
        int r5 = 345600;
    L12:
        r4 = Math.max(r4, r5);
        goto L13
    L16:
        r5 = 172800;
    L13:
        A00 = r4;
    L15:
        return A00;
    }

    public static String A07(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 109);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static ArrayList<DG> A08(DO r18, DQ r19, String r20) throws DP {
        ArrayList<DG> r7 = new ArrayList();     // Catch: Exception -> L53
        String r6 = r18.A00;     // Catch: Exception -> L53
        int r17 = r19.A6U();     // Catch: Exception -> L53
        boolean r5 = r19.AFf();     // Catch: Exception -> L53
        int r4 = 0;
    L4:
        if (r4 >= r17) goto L52;
        MediaCodecInfo r10 = r19.A6V(r4);     // Catch: Exception -> L53
        String r9 = r10.getName();     // Catch: Exception -> L53
    L50:
        e = e;
    L55:
        throw new DP(e, null);
    L7:
        if (A0C(r10, r9, r5, r20) == false) goto L46;
        String[] r3 = r10.getSupportedTypes();     // Catch: Exception -> L50
        int r0 = r3.length;     // Catch: Exception -> L50
        int r11 = 0;
    L10:
        if (r11 >= r0) goto L46;
        String r12 = r3[r11];     // Catch: Exception -> L50
        if (r12.equalsIgnoreCase(r6) == false) goto L45;
        MediaCodecInfo.CodecCapabilities r14 = r10.getCapabilitiesForType(r12);     // Catch: Exception -> L38
        boolean r15 = r19.A9H(r6, r14);     // Catch: Exception -> L38
        boolean r13 = A0D(r9);     // Catch: Exception -> L38
        if (r5 == true) goto L64;
    L20:
        if (r5 == false) goto L58;
    L32:
        if (r5 == true) goto L45;
        if (r15 == false) goto L45;
        r7.add(DG.A02(r9 + A07(46, 7, 0), r6, r14, r13, true));     // Catch: Exception -> L36
    L36:
        e = e;
    L39:
        int r16 = IF.A02;     // Catch: Exception -> L50
        String r1 = A07(425, 14, 38);
        if (r16 > 23) goto L48;
        if (r7.isEmpty() == true) goto L48;
        Log.e(r1, A07(780, 15, 115) + r9 + A07(2, 31, 118));     // Catch: Exception -> L50
    L48:
        Log.e(r1, A07(167, 22, 9) + r9 + A07(0, 2, 58) + r12 + A07(33, 1, 97));     // Catch: Exception -> L50
        throw e;     // Catch: Exception -> L50
    L47:
        return r7;
    L58:
        if (r18.A01 == true) goto L32;
    L62:
        r7.add(DG.A02(r9, r6, r14, r13, false));     // Catch: Exception -> L36
    L24:
        e = e;
        String[] r2 = A02;
        if (r2[3].length() == r2[0].length()) goto L31;
        A02[5] = "MyzIrPx41nvhJUnfD";
    L31:
        throw new RuntimeException();
    L64:
        boolean r8 = r18.A01;     // Catch: Exception -> L16
        if (A02[7].length() != 9) goto L31;
        String[] r110 = A02;
        r110[3] = "CD";
        r110[0] = "ZBY";
        if (r8 == r15) goto L62;
    L16:
        e = e;
    L38:
        e = e;
    L45:
        r11 = r11 + 1;     // Catch: Exception -> L50
    L46:
        r4 = r4 + 1;     // Catch: Exception -> L50
        goto L4
    L52:
        return r7;
    L53:
        e = e;
        goto L55
    }

    public static void A0A() {
        if (A02[4].charAt(9) != 'O') goto L5;
        A02[1] = "WfhNiOeVQzQSnYcncz46tqnXb";
        A01 = new byte[]{-57, -49, 3, 11, 73, 68, 76, 79, 72, 71, 3, 87, 82, 3, 84, 88, 72, 85, 92, 3, 70, 68, 83, 68, 69, 76, 79, 76, 87, 76, 72, 86, 12, -9, -92, -106, -73, -23, -23, -21, -29, -33, -28, -35, -80, -106, -101, -32, -46, -48, -30, -33, -46, -1, -28, 30, 26, 30, 61, 45, 13, 13, 15, 16, 49, 47, 59, 48, 49, 62, -29, -47, -43, -48, -44, 10, -8, -4, -9, -4, -44, -62, -57, -63, -59, -31, -49, -44, -50, -45, -73, -86, -86, -92, -90, -65, -78, -78, -84, -81, -13, -26, -26, -32, -26, -72, -85, -85, -90, -85, -61, -55, -48, -63, -63, -61, -60, -27, -29, -17, -28, -27, -14, -45, -39, -32, -47, -35, -30, -34, -46, -44, -11, -13, -1, -12, -11, 2, 43, 49, 56, 53, 56, 27, 44, 77, 75, 87, 76, 77, 90, -36, -30, -23, -17, 8, 11, -5, 2, 12, -35, -2, -4, 8, -3, -2, 11, -68, -41, -33, -30, -37, -38, -106, -22, -27, -106, -25, -21, -37, -24, -17, -106, -39, -27, -38, -37, -39, -106, -67, -90, -89, -91, 49, 26, 27, 28, 25, 2, 6, 1, 48, 25, 29, 27, -31, -54, -50, -49, -64, -87, -80, -88, -60, -83, -76, -81, 18, -5, 2, 0, -3, -24, -27, -5, -23, -29, 44, 26, 23, -75, -90, -99, 18, 3, -3, 19, 24, -20, 10, 17, 18, 21, 12, 17, 10, -61, 16, 4, 15, 9, 18, 21, 16, 8, 7, -61, -28, -7, -26, -61, 6, 18, 7, 8, 6, -61, 22, 23, 21, 12, 17, 10, -35, -61, -18, 12, 19, 20, 23, 14, 19, 12, -59, 18, 6, 17, 11, 20, 23, 18, 10, 9, -59, -19, -22, -5, -24, -59, 8, 20, 9, 10, 8, -59, 24, 25, 23, 14, 19, 12, -33, -59, 8, -19, -18, -20, -35, -62, -61, -60, -17, -44, -40, -45, 6, -21, -17, -19, 3, -24, -20, -19, -61, -88, -81, -89, -5, -32, -25, -30, -50, -77, -70, -72, 5, -20, -23, -20, -45, -42, 8, -6, -28, -34, -62, -84, -87, 28, 9, 0, -1, -20, -26, 32, 35, 6, 23, 56, 54, 66, 55, 56, 69, 10, 34, 33, 38, 30, 0, 44, 33, 34, 32, 9, 38, 48, 49, -35, -2, 13, 6, -35, 33, 38, 33, 43, -28, 49, -35, 41, 38, 48, 49, -35, 48, 34, 32, 50, 47, 34, -35, 33, 34, 32, 44, 33, 34, 47, -35, 35, 44, 47, -9, -35, -32, -8, -9, -4, -12, -42, 2, -9, -8, -10, -24, 7, -4, -1, -58, -35, -16, -19, -21, -104, -87, -88, 48, 37, 51, 48, 42, 37, 14, 57, 54, 20, 6, 4, 15, -27, -4, 47, 48, 37, 38, 42, -27, -8, -8, -6, -27, -5, 28, 26, 38, 27, 28, 41, 1, -1, 10, -32, -9, 42, 43, 32, 33, 37, -32, -13, 8, -11, -32, -10, 23, 21, 33, 22, 23, 36, 12, 10, 21, -21, 2, 53, 54, 43, 44, 48, -21, -2, 19, 0, -21, 1, 34, 32, 44, 33, 34, 47, -21, 48, 34, 32, 50, 47, 34, -54, -56, -45, -87, -56, -49, -58, -87, -68, -48, -65, -60, -54, -87, -65, -64, -66, -54, -65, -64, -51, -87, -68, -68, -66, 8, 6, 17, -25, 6, 13, 4, -25, -6, 14, -3, 2, 8, -25, -3, -2, -4, 8, -3, -2, 11, -25, -3, 12, 9, -6, -4, -20, 43, 41, 52, 10, 41, 48, 39, 10, 29, 49, 32, 37, 43, 10, 32, 33, 31, 43, 32, 33, 46, 10, 46, 29, 51, -38, -40, -29, -71, -34, -48, -50, -71, -40, -37, -66, -71, -49, -16, -18, -6, -17, -16, -3, -15, -17, -6, -48, -11, -25, -27, -48, 3, 3, 5, -48, 6, 7, 5, -62, -64, -53, -95, -58, -72, -74, -95, -23, -29, -85, -95, -41, -40, -42, -7, -9, 2, -40, 17, 25, 25, 17, 22, 15, -40, 28, 11, 33, -40, 14, 15, 13, 25, 14, 15, 28, 11, 9, 20, -22, 45, 31, 43, 41, -22, 29, 49, 32, 37, 43, -22, 32, 33, 31, 43, 32, 33, 46, -22, 29, 29, 31, 14, 12, 23, -19, 48, 34, 46, 44, -19, 32, 52, 35, 40, 46, -19, 35, 36, 34, 46, 35, 36, 49, -19, 44, 47, -14, 24, 22, 33, -9, 58, 44, 56, 54, -9, Utf8.REPLACEMENT_BYTE, 50, 45, 46, 56, -9, 45, 46, 44, 56, 45, 46, 59, -9, Utf8.REPLACEMENT_BYTE, 57, 1, Utf8.REPLACEMENT_BYTE, 47, 25, 28, 32, 51, -32, -48, -70, -67, -62, -44, 49, 33, 52, 17, 15, 56, 52, 18, 21, 23, 42, 51, 75, 73, 80, 80, 73, 78, 71, 0, 67, 79, 68, 69, 67, 0, -23, 2, -1, 2, 3, 11, 2, -76, -43, -22, -41, -76, 0, -7, 10, -7, 0, -50, -76, 44, 69, 66, 69, 70, 78, 69, -9, 24, 45, 26, -9, 71, 73, 70, 61, 64, 67, 60, 17, -9, 12, 37, 34, 37, 38, 46, 37, -41, -1, -4, 13, -6, -41, 35, 28, 45, 28, 35, -41, 42, 43, 41, 32, 37, 30, -15, -41, 50, 75, 72, 75, 76, 84, 75, -3, 37, 34, 51, 32, -3, 77, 79, 76, 67, 70, 73, 66, -3, 80, 81, 79, 70, 75, 68, 23, -3, -7, 10, 2, 16, 14, 10, 30, -16, -34, -36, -60, -65, -88, -36, -28, -85, -87, -92, 62, 20, 13, 25, 45, 28, 33, 39, -25, 29, 25, 27, -21, 0, 20, 3, 8, 14, -50, 4, 0, 2, -46, -52, 9, 14, 2, -25, -4, -23, -73, 66, 87, 68, 19, 73, 23, 4, 12, 24, 21, 42, 40, 40, -18, -21, -4, -73, -9, 5, -14, -64, 17, 13, 19, 27, 12, -8, -20, -3, -12, -7, -16, -9, -1, -16, -20, -1, -1, 12, 14, 11, 16, 11, 17, -20, -38, -26, -20, -18, -25, -32, -29, -47, -34, -28, -33, -29, -6, -20, -7, 
        -7, -24, -11, -10, -3, -71, 9, -4, -9, -8, 2, -62, -12, 9, -10, 43, 30, 33, 33, 26, 42, 29, 32, 32, 25, 23, -26, 53, 40, 43, 43, 36, 47, 43, 52, 50, 2, -19, -10, -12, -4, -19, 96, 75, 88, 85, 76, 82, 90, 75, 2, -19, -6, -9, -12, -4, -19};
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"BAY", "ymxL57jYYv0jjQRcHQbZ4WAbO", "V4mYndI5uaXc7arEQ3TceizUtwuJpZsP", "bZ", "bvLsrur7DOWvoKolroRaEPylJxsC8CBw", "pPHP1LRPBsm50pfT1", "f9saOCuwOfCGSEN51CDIZYerwD3UjJFW", "NB4ZEOXNx"};
        A0A();
        A05 = DG.A01(A07(657, 22, 61));
        A08 = Pattern.compile(A07(899, 10, 19));
        A06 = new HashMap();
        A00 = -1;
        SparseIntArray r3 = new SparseIntArray();
        A04 = r3;
        r3.put(66, 1);
        r3.put(77, 2);
        r3.put(88, 4);
        r3.put(100, 8);
        SparseIntArray r1 = new SparseIntArray();
        A03 = r1;
        r1.put(10, 1);
        r1.put(11, 4);
        r1.put(12, 8);
        r1.put(13, 16);
        r1.put(20, 32);
        r1.put(21, 64);
        r1.put(22, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        r1.put(30, 256);
        r1.put(31, 512);
        r1.put(32, Segment.SHARE_MINIMUM);
        r1.put(40, 2048);
        r1.put(41, 4096);
        r1.put(42, Segment.SIZE);
        r1.put(50, 16384);
        r1.put(51, 32768);
        r1.put(52, 65536);
        HashMap r4 = new HashMap();
        A07 = r4;
        r4.put(A07(345, 3, 76), 1);
        r4.put(A07(352, 3, 65), 4);
        r4.put(A07(355, 3, 9), 16);
        r4.put(A07(358, 3, 99), 64);
        r4.put(A07(361, 3, 70), 256);
        r4.put(A07(313, 4, 79), Integer.valueOf(Segment.SHARE_MINIMUM));
        r4.put(A07(317, 4, 36), 4096);
        r4.put(A07(321, 4, 54), 16384);
        r4.put(A07(325, 4, 77), 65536);
        r4.put(A07(329, 4, 74), 262144);
        r4.put(A07(333, 4, 10), 1048576);
        r4.put(A07(337, 4, 66), 4194304);
        r4.put(A07(341, 4, 21), 16777216);
        r4.put(A07(221, 3, 72), 2);
        r4.put(A07(224, 3, 70), 8);
        r4.put(A07(227, 3, 119), 32);
        r4.put(A07(230, 3, 0), Integer.valueOf(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3));
        r4.put(A07(233, 3, 93), 512);
        r4.put(A07(189, 4, 8), 2048);
        r4.put(A07(193, 4, 124), Integer.valueOf(Segment.SIZE));
        r4.put(A07(197, 4, 100), 32768);
        r4.put(A07(201, 4, 123), 131072);
        r4.put(A07(205, 4, 44), 524288);
        r4.put(A07(209, 4, 11), 2097152);
        r4.put(A07(213, 4, 15), 8388608);
        r4.put(A07(217, 4, 93), 33554432);
    }

    public DR() {
    }

    public static int A01(int r5) {
        switch(r5) {
            case 1: goto L26;
            case 2: goto L25;
            case 8: goto L24;
            case 16: goto L23;
            case 32: goto L22;
            case 64: goto L20;
            case 128: goto L19;
            case 256: goto L18;
            case 512: goto L16;
            case 1024: goto L14;
            case 2048: goto L13;
            case 4096: goto L12;
            case 8192: goto L10;
            case 16384: goto L8;
            case 32768: goto L7;
            case 65536: goto L6;
            default: goto L4;
        };
    L4:
        return -1;
    L6:
        return 9437184;
    L7:
        return 9437184;
    L8:
        return 5652480;
    L10:
        return 2228224;
    L12:
        return 2097152;
    L13:
        return 2097152;
    L14:
        return 1310720;
    L16:
        return 921600;
    L18:
        return 414720;
    L19:
        return 414720;
    L20:
        return 202752;
    L22:
        return 101376;
    L23:
        return 101376;
    L24:
        return 101376;
    L25:
        return 25344;
    L26:
        return 25344;
    }

    public static Pair<Integer, Integer> A02(String r9) {
        if (r9 != null) goto L5;
        return null;
    L5:
        String[] r3 = r9.split(A07(897, 2, 85));
        byte r5 = 0;
        String r4 = r3[0];
        switch(r4.hashCode()) {
            case 3006243: goto L24;
            case 3006244: goto L21;
            case 3199032: goto L18;
            case 3214780: goto L10;
            default: goto L7;
        };
    L7:
        r5 = -1;
    L8:
        switch(r5) {
            case 0: goto L29;
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L27;
            default: goto L9;
        };
    L9:
        return null;
    L27:
        return A03(r9, r3);
    L29:
        return A04(r9, r3);
    L10:
        String[] parts = A02;
        if (parts[4].charAt(9) != 'O') goto L13;
        String[] r2 = A02;
        r2[2] = "MmTCu4eMbW5HStPFtCsv7ZFMn3CvoIap";
        r2[6] = "LZKP0I4cIbW5T2P3pagUWnAfz2n8Y4ic";
        if (r4.equals(A07(957, 4, 34)) == false) goto L7;
        r5 = 1;
        goto L8
    L13:
        throw new RuntimeException();
    L18:
        if (r4.equals(A07(953, 4, 25)) == false) goto L7;
    L21:
        if (r4.equals(A07(940, 4, 116)) == false) goto L7;
        r5 = 3;
        goto L8
    L24:
        if (r4.equals(A07(936, 4, 25)) == false) goto L7;
        r5 = 2;
        goto L8
    }

    public static Pair<Integer, Integer> A03(String r8, String[] r9) {
        int r5 = r9.length;
        String r3 = A07(238, 37, 54);
        String r1 = A07(425, 14, 38);
        if (r5 >= 2) goto L27;
        Log.w(r1, r3 + r8);
        return null;
    L27:
    L25:
        Log.w(r1, r3 + r8);
        return null;
    L8:
        if (r9[1].length() != 6) goto L11;
        Integer r6 = Integer.valueOf(Integer.parseInt(r9[1].substring(0, 2), 16));     // Catch: NumberFormatException -> L25
        Integer r7 = Integer.valueOf(Integer.parseInt(r9[1].substring(4), 16));     // Catch: NumberFormatException -> L25
    L13:
        int r4 = A04.get(r6.intValue(), -1);
        if (r4 != (-1)) goto L17;
        Log.w(r1, A07(814, 21, 106) + r6);
        return null;
    L17:
        int r0 = A03.get(r7.intValue(), -1);
        if (r0 != (-1)) goto L22;
        Log.w(r1, A07(795, 19, 39) + r7);
        return null;
    L22:
        return new Pair(Integer.valueOf(r4), Integer.valueOf(r0));
    L11:
        if (r9.length < 3) goto L23;
        r6 = Integer.valueOf(Integer.parseInt(r9[1]));     // Catch: NumberFormatException -> L25
        r7 = Integer.valueOf(Integer.parseInt(r9[2]));     // Catch: NumberFormatException -> L25
        goto L13
    L23:
        Log.w(r1, r3 + r8);     // Catch: NumberFormatException -> L25
        return null;
    }

    public static Pair<Integer, Integer> A04(String r9, String[] r10) {
        int r4 = r10.length;
        String r6 = A07(275, 38, 56);
        String r5 = A07(425, 14, 38);
        if (r4 >= 4) goto L6;
        Log.w(r5, r6 + r9);
        return null;
    L6:
        Pattern r7 = A08;
        String r3 = r10[1];
        if (A02[7].length() != 9) goto L9;
        String[] r2 = A02;
        r2[3] = "2f";
        r2[0] = "5sj";
        Matcher r8 = r7.matcher(r3);
        if (r8.matches() == true) goto L14;
        Log.w(r5, r6 + r9);
        return null;
    L14:
        String r11 = r8.group(1);
        if (A07(53, 1, 97).equals(r11) == false) goto L27;
        int r12 = 1;
    L17:
        Integer level = A07.get(r10[3]);
        if (A02[5].length() == 17) goto L23;
        String[] r13 = A02;
        r13[2] = "NDllh4Gk9AYylWORiKA9sy5i8NPghk70";
        r13[6] = "TYaXTXlX2Wnboxk1WLU2nbrnETYd3GkV";
        Integer level2 = level;
        if (level2 != null) goto L30;
    L21:
        Log.w(r5, A07(835, 27, 74) + r8.group(1));
        return null;
    L30:
        return new Pair(Integer.valueOf(r12), level2);
    L23:
        A02[4] = "pDNfPE2mBOJDzsLiT7ZaRh6hSLEh4IuG";
        level2 = level;
        if (level2 != null) goto L30;
    L27:
        if (A07(54, 1, 69).equals(r11) == false) goto L31;
        r12 = 2;
        goto L17
    L31:
        Log.w(r5, A07(862, 29, 112) + r11);
        return null;
    L9:
        throw new RuntimeException();
    }

    public static DG A05() {
        return A05;
    }

    public static DG A06(String r0, boolean r1) throws DP {
        List<DG> r2 = A09(r0, r1);
        if (r2.isEmpty() == false) goto L7;
        return null;
    L7:
        return r2.get(0);
    }

    public static synchronized List<DG> A09(String r10, boolean r11) throws DP {
        monitor-enter(DR.class);
        DO r4 = new DO(r10, r11);     // Catch: Throwable -> L29
        HashMap<DO, List<DG>> r3 = A06;     // Catch: Throwable -> L29
        List<DG> r0 = r3.get(r4);     // Catch: Throwable -> L29
        if (r0 == null) goto L9;
        monitor-exit(DR.class);
        return r0;
    L9:
        if (IF.A02 < 21) goto L26;
        DQ r6 = new C3723Wi(r11);     // Catch: Throwable -> L29
    L11:
        ArrayList<DG> r5 = A08(r4, r6, r10);     // Catch: Throwable -> L29
        if (r11 == false) goto L23;
        if (r5.isEmpty() == false) goto L23;
        if (21 > IF.A02) goto L23;
        if (IF.A02 > 23) goto L23;
        r6 = new C3724Wj(null);     // Catch: Throwable -> L29
        r5 = A08(r4, r6, r10);     // Catch: Throwable -> L29
        if (r5.isEmpty() == true) goto L23;
        Log.w(A07(425, 14, 38), A07(374, 51, 80) + r10 + A07(34, 12, 9) + r5.get(0).A02);     // Catch: Throwable -> L29
    L23:
        if (A07(922, 14, 50).equals(r10) == false) goto L25;
        DO key = new DO(A07(912, 10, 75), r4.A01);     // Catch: Throwable -> L29
        r5.addAll(A08(key, r6, r10));     // Catch: Throwable -> L29
    L25:
        A0B(r5);     // Catch: Throwable -> L29
        List<DG> r1 = Collections.unmodifiableList(r5);     // Catch: Throwable -> L29
        r3.put(r4, r1);     // Catch: Throwable -> L29
        monitor-exit(DR.class);
        return r1;
    L26:
        r6 = new C3724Wj(null);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    public static void A0B(List<DG> r6) {
        if (IF.A02 < 26) goto L5;
        return;
    L5:
        if (r6.size() <= 1) goto L19;
        String r3 = r6.get(0).A02;
        if (A07(583, 25, 111).equals(r3) == false) goto L20;
        int r4 = 1;
    L10:
        if (r4 >= r6.size()) goto L21;
        DG r5 = r6.get(r4);
        if (A07(657, 22, 61).equals(r5.A02) == true) goto L13;
        r4 = r4 + 1;
        goto L10
    L13:
        r6.remove(r4);
        r6.add(0, r5);
        return;
    L21:
        return;
    L20:
        return;
    }

    public static boolean A0C(MediaCodecInfo r7, String r8, boolean r9, String r10) {
        if (r7.isEncoder() == true) goto L7;
        if (r9 == true) goto L9;
        if (r8.endsWith(A07(46, 7, 0)) == true) goto L7;
    L9:
        if (IF.A02 >= 21) goto L33;
        if (A02[7].length() != 9) goto L13;
        A02[7] = "hakUGYeRw";
        if (A07(110, 13, 19).equals(r8) == false) goto L17;
    L28:
        return false;
    L17:
        if (A07(138, 13, 123).equals(r8) == true) goto L28;
        if (A07(151, 16, 44).equals(r8) == true) goto L28;
        if (A02[4].charAt(9) != 'O') goto L23;
        String[] r2 = A02;
        r2[2] = "EEwaDdP6hCUFsSlrf0IgL40CqnGWtmyD";
        r2[6] = "0sHU723LRgirr3xWcDqxLM5fqrJixtiS";
        if (A07(123, 15, 35).equals(r8) == true) goto L28;
    L25:
        if (A07(60, 10, 95).equals(r8) == true) goto L28;
        if (A07(364, 10, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).equals(r8) == false) goto L33;
    L23:
        if (A07(123, 15, 35).equals(r8) == true) goto L28;
    L13:
        throw new RuntimeException();
    L33:
        if (IF.A02 >= 18) goto L38;
        if (A07(608, 19, 30).equals(r8) == false) goto L38;
        return false;
    L38:
        if (IF.A02 >= 18) goto L58;
        String r3 = A07(530, 25, 14);
        if (A02[5].length() == 17) goto L49;
        A02[1] = "I2XnTXPHshEGYaXC6U4zicLut";
        if (r3.equals(r8) == false) goto L58;
    L43:
        String r4 = IF.A03;
        if (A07(909, 3, 112).equals(r4) == true) goto L56;
        String r5 = IF.A05;
        boolean r6 = A07(891, 6, 52).equals(r5);
        if (A02[7].length() != 9) goto L48;
        A02[1] = "ikTWzPZnBqNKNF5U8hE3rEiIh";
        if (r6 == false) goto L58;
        if (IF.A03.startsWith(A07(236, 2, 94)) == false) goto L58;
    L48:
        throw new RuntimeException();
    L56:
        return false;
    L49:
        A02[1] = "WA2DMfsAb4qPRbwhTckvxt3Oj";
        if (r3.equals(r8) == true) goto L43;
    L58:
        if (IF.A02 == 16) goto L60;
    L86:
        int r11 = IF.A02;
        if (A02[1].length() != 25) goto L13;
        A02[7] = "tnRGvETTi";
        if (r11 == 16) goto L92;
    L107:
        int r12 = IF.A02;
        if (A02[4].charAt(9) != 'O') goto L13;
        String[] r13 = A02;
        r13[3] = "Ia";
        r13[0] = "P3O";
        String r14 = A07(984, 7, 12);
        if (r12 >= 24) goto L145;
        boolean r15 = A07(627, 15, 53).equals(r8);
        if (A02[1].length() == 25) goto L142;
        A02[7] = "KiHLQPnXR";
        if (r15 == false) goto L117;
    L118:
        String r16 = IF.A05;
        if (A02[1].length() != 25) goto L121;
        A02[7] = "xnGQuYocR";
        if (r14.equals(r16) == false) goto L145;
    L123:
        if (IF.A03.startsWith(A07(1042, 8, 121)) == false) goto L125;
    L138:
        return false;
    L125:
        if (IF.A03.startsWith(A07(1050, 7, 27)) == true) goto L138;
        if (IF.A03.startsWith(A07(1036, 6, 27)) == true) goto L138;
        String r17 = IF.A03;
        if (A07(763, 6, 32).equals(r17) == true) goto L138;
        String r18 = IF.A03;
        if (A07(966, 12, 30).equals(r18) == true) goto L138;
        String r19 = IF.A03;
        if (A07(55, 5, 125).equals(r19) == true) goto L138;
        String r20 = IF.A03;
        if (A07(757, 6, 127).equals(r20) == true) goto L138;
        String r21 = IF.A03;
        if (A07(769, 5, 113).equals(r21) == false) goto L145;
    L121:
        if (r14.equals(r16) == false) goto L145;
    L117:
        if (A07(457, 22, 74).equals(r8) == false) goto L145;
    L142:
        A02[1] = "37Lb1d6thx8YO69UbmwcSx6lm";
        if (r15 == true) goto L118;
    L145:
        int r22 = IF.A02;
        String r23 = A07(961, 5, 58);
        if (r22 > 19) goto L168;
        if (A07(642, 15, 6).equals(r8) == false) goto L168;
        String r24 = IF.A05;
        if (A02[1].length() != 25) goto L152;
        A02[5] = "blvbufqIPxoQJr0fY";
        if (r14.equals(r24) == false) goto L168;
    L154:
        if (IF.A03.startsWith(A07(944, 2, 120)) == false) goto L156;
    L163:
        return false;
    L156:
        if (IF.A03.startsWith(A07(997, 7, 26)) == true) goto L163;
        if (IF.A03.startsWith(r23) == true) goto L163;
        if (IF.A03.startsWith(A07(991, 6, 3)) == true) goto L163;
        if (IF.A03.startsWith(A07(1004, 2, 28)) == false) goto L168;
    L152:
        if (r14.equals(r24) == true) goto L154;
    L168:
        if (IF.A02 > 19) goto L175;
        if (IF.A03.startsWith(r23) == false) goto L175;
        if (A07(731, 26, 92).equals(r8) == false) goto L175;
        return false;
    L175:
        if (A07(922, 14, 50).equals(r10) == true) goto L177;
        return true;
    L177:
        if (A07(555, 28, 76).equals(r8) == false) goto L181;
        return false;
    L181:
        return true;
    L92:
        if (A07(679, 26, 79).equals(r8) == false) goto L107;
        String r25 = IF.A03;
        if (A07(70, 5, 51).equals(r25) == true) goto L103;
        String r26 = IF.A03;
        if (A07(75, 5, 90).equals(r26) == true) goto L103;
        String r27 = IF.A03;
        if (A02[5].length() == 17) goto L104;
        String[] r28 = A02;
        r28[3] = "Sr";
        r28[0] = "zUD";
        if (A07(80, 3, 3).equals(r27) == true) goto L103;
    L101:
        String r29 = IF.A03;
        if (A07(85, 5, 49).equals(r29) == false) goto L107;
    L104:
        A02[1] = "DeHWw2fWCjgMmVyUN9OyqRVSX";
        if (A07(80, 5, 36).equals(r27) == false) goto L101;
    L103:
        return false;
    L60:
        if (A07(705, 26, 82).equals(r8) == false) goto L86;
        String r30 = IF.A03;
        if (A07(946, 4, 51).equals(r30) == true) goto L85;
        String r31 = IF.A03;
        if (A07(978, 6, 47).equals(r31) == true) goto L85;
        String r32 = IF.A03;
        if (A07(1015, 5, 72).equals(r32) == true) goto L85;
        String r33 = IF.A03;
        if (A07(1027, 9, 82).equals(r33) == true) goto L85;
        String r34 = IF.A03;
        if (A07(1020, 7, 71).equals(r34) == true) goto L85;
        if (IF.A03.startsWith(A07(950, 3, 86)) == true) goto L85;
        String r35 = IF.A03;
        if (A07(90, 5, 7).equals(r35) == true) goto L85;
        String r36 = IF.A03;
        if (A07(95, 5, 15).equals(r36) == true) goto L85;
        String r37 = IF.A03;
        if (A07(100, 5, 67).equals(r37) == true) goto L85;
        String r38 = IF.A03;
        if (A07(LocationRequest.PRIORITY_NO_POWER, 5, 8).equals(r38) == true) goto L85;
        String r39 = IF.A03;
        if (A07(348, 4, 51).equals(r39) == true) goto L85;
        String r40 = IF.A03;
        if (A07(774, 6, 120).equals(r40) == false) goto L86;
    L85:
        return false;
    L7:
        return false;
    }

    public static boolean A0D(String r4) {
        if (IF.A02 > 22) goto L14;
        String r3 = IF.A06;
        if (A07(447, 10, 116).equals(r3) == true) goto L9;
        if (A07(439, 8, 11).equals(IF.A06) == false) goto L14;
    L9:
        if (A07(479, 22, 69).equals(r4) == false) goto L11;
    L12:
        return true;
    L11:
        if (A07(501, 29, 80).equals(r4) == true) goto L12;
    L14:
        return false;
    }
}
