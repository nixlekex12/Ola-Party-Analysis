package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3354Hs {
    public static byte[] A00;
    public static String[] A01;
    public static final ArrayList<C3353Hr> A02 = null;

    public static String A04(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[4].length() == 2) goto L11;
        A01[6] = "B0XYBYFpMcx2";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 15);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A08() {
        A00 = new byte[]{92, -127, -119, 116, 127, 124, 119, 51, -128, 124, -128, 120, 51, -121, -116, -125, 120, 77, 51, -56, -54, -108, -102, -32, -17, -17, -21, -24, -30, -32, -13, -24, -18, -19, -82, -30, -28, -32, -84, -75, -81, -73, -89, -74, -74, -78, -81, -87, -89, -70, -81, -75, -76, 117, -87, -85, -89, 115, 125, 118, 126, -55, -40, -40, -44, -47, -53, -55, -36, -47, -41, -42, -105, -52, -34, -54, -37, -35, -54, -37, -101, -86, -86, -90, -93, -99, -101, -82, -93, -87, -88, 105, -93, -98, 109, -81, -66, -66, -70, -73, -79, -81, -62, -73, -67, -68, 125, -66, -75, -63, -85, -70, -70, -74, -77, -83, -85, -66, -77, -71, -72, 121, -66, -66, -73, -74, 117, -62, -73, -74, -127, -112, -112, -116, -119, -125, -127, -108, -119, -113, -114, 79, -106, -113, -126, -109, -107, -126, -96, -81, -81, -85, -88, -94, -96, -77, -88, -82, -83, 110, -73, 108, -94, -96, -84, -92, -79, -96, 108, -84, -82, -77, -88, -82, -83, -40, -25, -25, -29, -32, -38, -40, -21, -32, -26, -27, -90, -17, -92, -36, -28, -22, -34, -18, -3, -3, -7, -10, -16, -18, 1, -10, -4, -5, -68, 5, -70, -6, -3, -63, -70, -16, -14, -18, -70, -61, -67, -59, -70, -55, -55, -59, -62, -68, -70, -51, -62, -56, -57, -120, -47, -122, -58, -55, -115, -122, -49, -51, -51, -100, -85, -85, -89, -92, -98, -100, -81, -92, -86, -87, 106, -77, 104, -84, -80, -92, -98, -90, -81, -92, -88, -96, 104, -81, -77, 110, -94, -93, -78, -78, -82, -85, -91, -93, -74, -85, -79, -80, 113, -70, 111, -76, -93, -71, -91, -91, 119, -122, -122, -126, 127, 121, 119, -118, 127, -123, -124, 69, -114, 67, -119, 121, -118, 123, 73, 75, 124, -117, -117, -121, -124, 126, 124, -113, -124, -118, -119, 74, -109, 72, -114, -112, 125, -115, -124, -117, -42, -22, -39, -34, -28, -59, -39, -56, -51, -45, -109, -59, -57, -105, -113, -93, -110, -105, -99, 93, -109, -113, -111, 97, -125, -105, -122, -117, -111, 81, -121, -125, -123, 85, 79, -116, -111, -123, 116, -120, 119, 124, -126, 66, -128, -125, 71, 116, 64, 127, 116, -121, -128, -62, -42, -59, -54, -48, -112, -50, -47, -58, -56, -128, -108, -125, -120, -114, 78, -114, -113, -108, -110, -105, -85, -102, -97, -91, 101, -86, -88, -85, -101, 99, -98, -102, -109, -89, -106, -101, -95, 97, -88, -96, -106, 96, -106, -90, -91, -52, -32, -49, -44, -38, -102, -31, -39, -49, -103, -49, -33, -34, -103, -45, -49, -61, -41, -58, -53, -47, -111, -40, -47, -44, -60, -53, -43, -88, -67, -86, 120, -23, -2, -21, -69, -35, -23, -34, -33, -35, -54, -20, -33, -32, -29, -14, -115, -118, -116, 92, -27, -26, -28, -76, -26, -10, -11, -27, -99, -83, -84, -98, 122, -118, -119, 126, -54, -38, -39, -46, -36, -38, -94, -86, -124, -126, 76, 82, -126, 127, -112, 75, -59, -45, -64, -114, -39, -43, -39, -47, -64, -27, -36, -47, -60, -57, -117, -72, -102, -99, 97, -114, 91, -87, -86, -81, -83, -14, -29, -10, -14, -42, -55, -60, -59, -49, -97, -110, -115, -114, -104, 88, -118, -97, -116, -41, -54, -59, -58, -48, -112, -55, -58, -41, -60, -116, 127, 122, 123, -123, 69, -125, -122, 74, -116, 67, 123, -119, -109, -122, -127, -126, -116, 76, -118, -115, -126, -124, -45, -58, -63, -62, -52, -116, -54, -51, -62, -60, -113, -18, -31, -36, -35, -25, -89, -17, -18, -37, -87, -31, -44, -49, -48, -38, -102, -29, -104, -31, -39, -49, -103, -38, -39, -99, -103, -31, -37, -93, -23, -36, -41, -40, -30, -94, -21, -96, -23, -31, -41, -95, -30, -31, -91, -95, -23, -29, -84, -33, -40, -37, -53, -46, -36, -10, -16, -80, -72, -53, -59, -123, -114, -12, -18, -74, -15, -21, -76};
    }

    static {
        A01 = new String[]{"ieRwpCtuK3Uo85cjZEKrdCd37bpimhtY", "SWj8fz5xlO0E25uIaEG5QR97PjyPRjqc", "qo9VJyE5iR063JUt4OVQofS18tUFAamR", "Gteq1bVQSr5XKs4A7OlOChfT", "PlUSU1U83lKSeB2O5clYiMU4GGCz", "temwCY24a07Ffi16KYvyo8ZHegbdFSBA", "rqFjIUeqZXsH", "sifdD3H0nhYqlD5Nup1ZT"};
        A08();
        A02 = new ArrayList();
    }

    public static int A00(String r5) {
        switch(r5.hashCode()) {
            case -2123537834: goto L23;
            case -1095064472: goto L20;
            case 187078296: goto L17;
            case 1504578661: goto L14;
            case 1505942594: goto L11;
            case 1556697186: goto L8;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L37;
            case 1: goto L35;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L26;
            default: goto L6;
        };
    L6:
        return 0;
    L31:
        return 8;
    L33:
        return 7;
    L35:
        return 6;
    L37:
        return 5;
    L26:
        if (A01[0].charAt(10) != 'U') goto L28;
        A01[4] = "";
        return 14;
    L28:
        throw new RuntimeException();
    L8:
        if (r5.equals(A04(399, 13, 39)) == false) goto L4;
        r0 = 5;
        goto L5
    L11:
        if (r5.equals(A04(425, 16, 92)) == false) goto L4;
        r0 = 4;
        goto L5
    L14:
        if (r5.equals(A04(340, 10, 31)) == false) goto L4;
        r0 = 1;
        goto L5
    L17:
        if (r5.equals(A04(331, 9, 85)) == false) goto L4;
        r0 = 0;
        goto L5
    L20:
        if (r5.equals(A04(412, 13, 35)) == false) goto L4;
        r0 = 3;
        goto L5
    L23:
        if (r5.equals(A04(350, 14, 19)) == false) goto L4;
        r0 = 2;
        goto L5
    }

    public static int A01(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return -1;
    L7:
        if (A09(r5) == false) goto L11;
        return 1;
    L11:
        if (A0B(r5) == false) goto L15;
        return 2;
    L15:
        if (A0A(r5) == false) goto L17;
        return 3;
    L17:
        if (A04(23, 19, 112).equals(r5) == false) goto L19;
        return 3;
    L19:
        if (A01[3].length() == 9) goto L64;
        String[] r2 = A01;
        r2[1] = "LJhw0AyNjlY1daGtGtEMPB4ZWI4lLjxq";
        r2[2] = "Jpqt6rhjDWOI2VL5M75U9AGCLzRFcI9K";
        if (A04(42, 19, 55).equals(r5) == false) goto L23;
        return 3;
    L23:
        if (A04(193, 25, 126).equals(r5) == false) goto L25;
        return 3;
    L25:
        if (A04(306, 20, 12).equals(r5) == false) goto L27;
        return 3;
    L27:
        if (A04(110, 20, 59).equals(r5) == false) goto L29;
        return 3;
    L29:
        if (A04(239, 28, 44).equals(r5) == false) goto L31;
        return 3;
    L31:
        if (A04(218, 21, 74).equals(r5) == false) goto L33;
        return 3;
    L33:
        if (A04(267, 19, 51).equals(r5) == false) goto L35;
        return 3;
    L35:
        if (A04(130, 18, 17).equals(r5) == false) goto L37;
        return 3;
    L37:
        if (A04(95, 15, 63).equals(r5) == false) goto L39;
        return 3;
    L39:
        if (A04(61, 19, 89).equals(r5) == false) goto L43;
        return 3;
    L43:
        if (A04(80, 15, 43).equals(r5) == false) goto L45;
        return 4;
    L45:
        if (A01[6].length() == 12) goto L54;
        A01[5] = "rwbag1QSJlT1yZsbEhClTGvMhp5yspb0";
        if (A04(175, 5, 84).equals(r5) == false) goto L49;
        return 4;
    L49:
        if (A04(286, 20, 7).equals(r5) == true) goto L77;
        boolean r3 = A04(148, 27, 48).equals(r5);
        if (A01[0].charAt(10) != 'U') goto L53;
        A01[4] = "H9g3dImLmMl";
        if (r3 == false) goto L62;
        return 4;
    L62:
        return A02(r5);
    L53:
        throw new RuntimeException();
    L77:
        return 4;
    L54:
        String[] r4 = A01;
        r4[1] = "oiEUm8Pa8xqbloGyO2Igjyb7THZFd6q8";
        r4[2] = "XLA61hR1gHB686GQiHbqHMaGrNzQ5Lyu";
        if (A04(175, 18, LocationRequest.PRIORITY_LOW_POWER).equals(r5) == false) goto L49;
        return 4;
    L64:
        throw new RuntimeException();
    }

    public static int A02(String r2) {
        int customMimeTypeCount = A02.size();
        if (0 >= customMimeTypeCount) goto L6;
        A02.get(0);
        throw new NullPointerException(A04(512, 8, 93));
    L6:
        return -1;
    }

    public static String A03(int r2) {
        switch(r2) {
            case 32: goto L32;
            case 33: goto L30;
            case 35: goto L28;
            case 64: goto L26;
            case 96: goto L24;
            case 97: goto L24;
            case 98: goto L24;
            case 99: goto L24;
            case 100: goto L24;
            case 101: goto L24;
            case 102: goto L26;
            case 103: goto L26;
            case 104: goto L26;
            case 105: goto L22;
            case 106: goto L20;
            case 107: goto L22;
            case 163: goto L18;
            case 165: goto L16;
            case 166: goto L14;
            case 169: goto L12;
            case 170: goto L10;
            case 171: goto L10;
            case 172: goto L12;
            case 173: goto L8;
            case 177: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return A04(624, 19, 100);
    L8:
        return A04(389, 10, 16);
    L10:
        return A04(425, 16, 92);
    L12:
        return A04(412, 13, 35);
    L14:
        return A04(340, 10, 31);
    L16:
        return A04(331, 9, 85);
    L18:
        return A04(595, 10, LocationRequest.PRIORITY_NO_POWER);
    L20:
        return A04(574, 10, 14);
    L22:
        return A04(379, 10, 82);
    L24:
        return A04(584, 11, 78);
    L26:
        return A04(364, 15, 4);
    L28:
        return A04(551, 10, 82);
    L30:
        return A04(542, 9, 26);
    L32:
        return A04(561, 13, 7);
    }

    public static String A05(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        String r3 = r7.trim();
        if (r3.startsWith(A04(453, 4, 56)) == false) goto L8;
    L9:
        String[] r2 = A01;
        String r1 = r2[1];
        String r4 = r2[2];
        if (r1.charAt(18) == r4.charAt(18)) goto L32;
        A01[6] = "dBf8LPxRTZfA";
        return A04(542, 9, 26);
    L32:
        throw new RuntimeException();
    L8:
        if (r3.startsWith(A04(457, 4, 121)) == true) goto L9;
        if (r3.startsWith(A04(504, 4, 11)) == true) goto L18;
        if (r3.startsWith(A04(508, 4, 78)) == true) goto L18;
        if (r3.startsWith(A04(660, 3, 108)) == true) goto L24;
        if (r3.startsWith(A04(653, 4, 70)) == true) goto L24;
        if (r3.startsWith(A04(657, 3, 111)) == true) goto L30;
        if (r3.startsWith(A04(649, 4, 113)) == true) goto L30;
        if (r3.startsWith(A04(520, 4, 72)) == false) goto L45;
        String r5 = null;
        String mimeType = A01[7];
        if (mimeType.length() == 21) goto L42;
        String mimeType2 = A04(524, 5, 30);
        if (r3.startsWith(mimeType2) == false) goto L51;
    L39:
        String r6 = r3.substring(5);
        if (r6.length() < 2) goto L51;
        String objectTypeString = IF.A0N(r6.substring(0, 2));     // Catch: NumberFormatException -> L92
        r5 = A03(Integer.parseInt(objectTypeString, 16));     // Catch: NumberFormatException -> L92
    L51:
        if (r5 == null) goto L53;
        return r5;
    L53:
        return A04(364, 15, 4);
    L42:
        A01[0] = "ymRJewdyBBUw0Z4KdSSTlQuR9QXQD1Bs";
        String mimeType3 = A04(524, 5, 30);
        if (r3.startsWith(mimeType3) == false) goto L51;
    L45:
        String r8 = A04(19, 4, 88);
        if (A01[6].length() != 12) goto L32;
        A01[4] = "7flMggQ72b";
        if (r3.startsWith(r8) == true) goto L59;
        if (r3.startsWith(A04(472, 4, 26)) == true) goto L59;
        if (r3.startsWith(A04(500, 4, 16)) == true) goto L65;
        if (r3.startsWith(A04(476, 4, 114)) == true) goto L65;
        if (r3.startsWith(A04(496, 4, LocationRequest.PRIORITY_LOW_POWER)) == false) goto L71;
        return A04(350, 14, 19);
    L71:
        if (r3.startsWith(A04(480, 4, 115)) == true) goto L75;
        if (r3.startsWith(A04(484, 4, 42)) == true) goto L75;
        if (r3.startsWith(A04(488, 4, 7)) == true) goto L81;
        if (r3.startsWith(A04(492, 4, 87)) == true) goto L81;
        if (r3.startsWith(A04(529, 4, 43)) == false) goto L87;
        return A04(389, 10, 16);
    L87:
        if (r3.startsWith(A04(643, 6, 90)) == false) goto L91;
        return A04(441, 12, 83);
    L91:
        return A06(r3);
    L81:
        return A04(425, 16, 92);
    L75:
        return A04(412, 13, 35);
    L65:
        return A04(340, 10, 31);
    L59:
        return A04(331, 9, 85);
    L30:
        if (A01[0].charAt(10) != 'U') goto L32;
        A01[4] = "N4y1wlrnUtzUy4IbT1xu4qgz3N7JO";
        return A04(605, 19, 92);
    L24:
        return A04(624, 19, 100);
    L18:
        return A04(551, 10, 82);
    }

    public static String A06(String r2) {
        int customMimeTypeCount = A02.size();
        if (0 >= customMimeTypeCount) goto L6;
        A02.get(0);
        throw new NullPointerException(A04(461, 11, 107));
    L6:
        return null;
    }

    public static String A07(String r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r1 = r4.indexOf(47);
        if (r1 == (-1)) goto L10;
        return r4.substring(0, r1);
    L10:
        throw new IllegalArgumentException(A04(0, 19, 4) + r4);
    }

    public static boolean A09(String r3) {
        return A04(326, 5, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY).equals(A07(r3));
    }

    public static boolean A0A(String r3) {
        return A04(533, 4, 111).equals(A07(r3));
    }

    public static boolean A0B(String r3) {
        return A04(537, 5, 81).equals(A07(r3));
    }
}
