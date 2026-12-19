package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29561b {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[3].charAt(30) != 'w') goto L6;
        A01[0] = "2ucutjIi0db0Y5lwkQhEiYj5DZ";
        if (r7 >= r8) goto L13;
        r3[r7] = (byte) ((r3[r7] - r6) - 90);
        if (A01[5].length() == 26) goto L6;
        String[] r2 = A01;
        r2[7] = "yFgBEeCsPvrqNYYpqLUckp";
        r2[2] = "OqUlVlD6dU1uZ6pPsuYDm2OxFFgTM2s";
        r7 = r7 + 1;
        goto L3
    L13:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A0C() {
        A00 = new byte[]{11, 52, 55, 59, 45, -24, 9, 44, 11, 55, 54, 60, 49, 54, 61, 45, -24, 31, 41, 60, 43, 48, 49, 54, 47, 2, 46, 45, 51, 40, 45, 52, 36, -33, 54, 32, 51, 34, 39, 40, 45, 38, -33, 51, 46, -33, 49, 36, 34, 36, 40, 53, 36, -33, 32, 45, -33, 40, 45, -20, 38, 32, 44, 36, -33, 49, 36, 54, 32, 49, 35, -2, 42, 41, 47, 36, 41, 48, 32, -37, 50, 28, 47, 30, 35, 36, 41, 34, -37, 47, 42, -37, 45, 32, 30, 32, 36, 49, 32, -37, 54, 44, 48, 28, 41, 47, 36, 47, 52, 56, 54, 30, 48, 45, 45, 32, 41, 30, 52, 56, -86, -53, -64, -55, -60, -55, -62, 123, -60, -55, 123, -74, -50, -64, -66, -50, -72, -50, -10, 23, 12, 21, 16, 21, 14, -57, 16, 21, -43, -43, -43, -32, -13, 5, -17, 0, -14, -82, -9, -4, -82, -23, 1, -13, -15, 1, -21, 1, 7, 31, 29, 36, 8, 37, 36, 35, 40, 36, 39, 26, 25, -51, -31, -32, -37, -49, -40, -43, -49, -41, -53, -43, -38, -53, -28, 52, 72, 71, 66, 54, Utf8.REPLACEMENT_BYTE, 60, 54, 62, 50, 66, 67, 56, 65, 60, 65, 58, -5, 4, 7, 11, -3, -9, -7, -4, 21, 33, 32, 38, 27, 32, 39, 23, 17, 41, 19, 38, 21, 26, 27, 32, 25, 54, 66, 65, 71, 60, 65, 72, 56, 50, 74, 52, 71, 54, 59, 60, 65, 58, 50, 57, 66, 69, 50, 69, 56, 74, 52, 69, 55, -33, -35, -26, -35, -22, -31, -37, -41, -22, -35, -17, -39, -22, -36, 9, 7, 16, 7, 20, 11, 5, 1, 22, 7, 26, 22, 71, 58, 76, 54, 71, 57, 52, 62, 67, 52, 77, 70, 62, 60, 67, 5, 2, 1, 0, 5, 1, 4, -9, -10};
    }

    static {
        A01 = new String[]{"supQtyS8W3onVuHqEhPkAVSqBybkIcHU", "ff4vqjx7fpIi29JjE6r", "RJO08Ilt3bxePyobo0aBvpyFdtgNFIs", "R3lU2DY6GPkOKTyjngiZTwzyGAILDPw1", "PTr0crZaDt8NiWq0Xd4", "se", "v6JOSQzBecuGYHkCCuEqCb8OFKq6lcaT", "KM7IQOG2bb6CTRDJ7wtiRs"};
        A0C();
    }

    public static C1X A00(JSONObject r2) {
        return new C1W().A06(A08(r2)).A07(A07(r2)).A05(A09(r2)).A04(A06(r2)).A08();
    }

    public static C29611g A01(JSONObject r2) {
        return new C29601f().A06(A0A(r2)).A07(A0B(r2)).A05(A05(r2)).A04(A04(r2)).A08();
    }

    public static String A03(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(172, 9, 91);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(306, 9, 56), r3);
    }

    public static String A04(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(120, 18, 1);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(181, 14, 18), r3);
    }

    public static String A05(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(138, 13, 77);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(195, 17, 121), r3);
    }

    public static String A06(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(0, 8, 110);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(212, 8, 62), r3);
    }

    public static String A07(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(71, 49, 97);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(237, 28, 121), r3);
    }

    public static String A08(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(25, 46, 101);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(265, 14, 30), r3);
    }

    public static String A09(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(8, 17, 110);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(220, 17, 88), r3);
    }

    public static String A0A(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(279, 12, 72));
        String r3 = A02(151, 17, 52);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(291, 11, 123), r3);
    }

    public static String A0B(JSONObject r5) {
        JSONObject r6 = r5.optJSONObject(A02(279, 12, 72));
        String r4 = A02(168, 4, 90);
        if (r6 != null) goto L6;
        return r4;
    L6:
        if (A01[5].length() == 26) goto L9;
        A01[6] = "TCZjzw6sPrB30puBIiA7RO8MkqmMxMbX";
        return r6.optString(A02(302, 4, 121), r4);
    L9:
        throw new RuntimeException();
    }
}
