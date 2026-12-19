package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.17, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass17 {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AnonymousClass14 A01(C3780Yn r55, JSONObject r56, String r57, boolean r58, int r59, int r60) {
        if (r56 == null) goto L5;
        L4.A02(r55, A02(0, 23, 77));
        String r37 = r56.optString(A02(371, 10, 84));
        int r38 = r56.optInt(A02(116, 12, 73), 0);
        String r39 = r56.optString(A02(253, 13, 84));
        String r2 = LJ.A02(r56, A02(266, 12, 117));
        if (TextUtils.isEmpty(r2) == false) goto L20;
        Uri r40 = null;
    L9:
        String r9 = LJ.A02(r56, A02(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 4, 27));
        String r8 = LY.A01(r9);
        String r10 = LJ.A02(r56, A02(101, 15, 115));
        String r11 = LJ.A02(r56, A02(485, 5, 93));
        String r12 = LJ.A02(r56, A02(477, 8, 5));
        String r13 = LJ.A02(r56, A02(278, 8, 19));
        String r14 = LJ.A02(r56, A02(431, 14, 38));
        String r15 = LJ.A02(r56, A02(295, 16, 116));
        String r16 = LJ.A02(r56, A02(445, 21, 93));
        String r17 = LJ.A02(r56, A02(87, 14, 42));
        String r18 = LJ.A02(r56, A02(351, 20, 77));
        String r19 = LJ.A02(r56, A02(335, 16, 70));
        String r20 = LJ.A02(r56, A02(318, 17, 98));
        String r21 = LJ.A02(r56, A02(132, 14, 22));
        FT r23 = FT.A02(r56, r55);
        JP r24 = JP.A00(r56.optJSONObject(A02(286, 4, 64)));
        JP r25 = JP.A00(r56.optJSONObject(A02(290, 5, 93)));
        JQ r26 = JQ.A00(r56.optJSONObject(A02(466, 11, 125)));
        String r41 = LJ.A02(r56, A02(490, 15, 84));
        boolean r42 = r56.optBoolean(A02(238, 15, 6));
        boolean r43 = r56.optBoolean(A02(219, 19, 21));
        int r45 = r56.optInt(A02(406, 25, 21), 4);
        int r44 = r56.optInt(A02(381, 25, 112), 0);
        int r46 = r56.optInt(A02(569, 31, 30), 0);
        int r47 = r56.optInt(A02(600, 26, 108), 1000);
        JSONObject r1 = r56.optJSONObject(A02(53, 15, 6));
        JP r22 = null;
        if (r1 == null) goto L12;
        r22 = JP.A00(r1);
    L12:
        String r7 = LJ.A02(r56, A02(68, 19, 17));
        EnumC29390j r48 = AbstractC29410l.A00(r56);
        Collection<String> r49 = AbstractC29410l.A03(r55, r56);
        String r27 = LJ.A02(r56, A02(560, 9, 56));
        long r29 = r56.optLong(A02(536, 24, 95), -1);
        String r28 = LJ.A02(r56, A02(527, 9, 77));
        String r3 = A02(505, 22, 61);
        if (r56.has(r3) == true) goto L17;
        JU r31 = JU.A03;
    L15:
        boolean r51 = r56.optBoolean(A02(190, 29, 72));
        int r50 = r56.optInt(A02(154, 36, 110), 100);
        ArrayList r35 = null;
        JSONArray r4 = r56.optJSONArray(A02(146, 8, 0));     // Catch: JSONException -> L34
        if (r4 == null) goto L39;
        if (r4.length() <= 0) goto L39;
        int r5 = r4.length();     // Catch: JSONException -> L34
        ArrayList r6 = new ArrayList(r5);     // Catch: JSONException -> L34
        int r0 = 0;
    L26:
        if (r0 >= r5) goto L33;
        r6.add(A01(r55, r4.getJSONObject(r0), r57, true, r0, r5));     // Catch: JSONException -> L28
        r0 = r0 + 1;     // Catch: JSONException -> L28
    L28:
        e = e;
        if (A01[6].charAt(19) != 'e') goto L32;
        String[] r30 = A01;
        r30[0] = "nA4Cb";
        r30[5] = "npWbY";
        r35 = r6;
    L37:
        AnonymousClass89 r32 = r55.A07();
        int r33 = C8A.A2A;
        C8B r34 = new C8B(e);
        r32.A9a(A02(311, 7, 91), r33, r34);
        Log.e(C3898bK.A0E, A02(23, 30, 50), e);
        goto L39
    L32:
        throw new RuntimeException();
    L33:
        r35 = r6;
    L39:
        return new AnonymousClass14(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r31, r58, r59, r60, r35, r57, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51);
    L34:
        e = e;
        goto L37
    L17:
        if (r56.optBoolean(r3) == false) goto L19;
        r31 = JU.A05;
        goto L15
    L19:
        r31 = JU.A04;
        goto L15
    L20:
        r40 = AbstractC3431Ky.A00(r2);
        goto L9
    L5:
        return new AnonymousClass14();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 112);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-2, 50, 33, 38, 34, 43, 32, 34, -35, 11, 34, 49, 52, 44, 47, 40, -35, 9, 44, 30, 33, 34, 33, -9, 16, 3, 4, 14, 7, -62, 22, 17, -62, 18, 3, 20, 21, 7, -62, 5, 3, 20, 17, 23, 21, 7, 14, -62, 6, 3, 22, 3, -48, -41, -38, -43, -39, -34, -27, -33, -39, -37, -23, -43, -33, -39, -27, -28, -30, -27, -32, -28, -23, -16, -22, -28, -26, -12, -32, -19, -22, -17, -20, -32, -10, -13, -19, -5, -2, -7, 14, 12, -5, 8, 13, 6, -5, 14, 3, 9, 8, 68, 71, 89, 72, 85, 87, 76, 86, 72, 85, 66, 81, 68, 80, 72, 26, 39, 24, 37, 40, 32, 40, 24, 45, 50, 41, 30, -19, -6, -17, 4, -23, -25, -14, -14, -27, -6, -11, -27, -25, -23, -6, -17, -11, -12, -45, -47, -30, -33, -27, -29, -43, -36, 65, 77, 76, 82, Utf8.REPLACEMENT_BYTE, 71, 76, 67, 80, 61, 84, 71, 67, 85, Utf8.REPLACEMENT_BYTE, 64, 71, 74, 71, 82, 87, 61, 65, 70, 67, 65, 73, 61, 71, 76, 82, 67, 80, 84, Utf8.REPLACEMENT_BYTE, 74, 27, 39, 38, 44, 25, 33, 38, 29, 42, 23, 46, 33, 29, 47, 25, 26, 33, 36, 33, 44, 49, 23, 29, 38, 25, 26, 36, 29, 28, -22, -13, -26, -25, -15, -22, -28, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -37, -28, -41, -40, -30, -37, -43, -20, -33, -37, -19, -43, -30, -27, -35, 41, 50, 39, 54, 61, 52, 56, 41, 40, 35, 39, 52, 49, 75, 71, 70, 73, 68, 72, 84, 82, 82, 70, 83, 73, -21, -24, -28, -25, -17, -20, -15, -24, 25, 19, 31, 30, 54, 58, 46, 52, 50, 80, 77, 82, 79, 67, 72, 73, 87, 71, 86, 77, 84, 88, 77, 83, 82, 59, 44, 61, 62, 52, 57, 50, 66, 51, 71, 69, 55, 49, 70, 68, 51, 64, 69, 62, 51, 70, 59, 65, 64, 38, 34, 23, 47, 21, 42, 40, 23, 36, 41, 34, 23, 42, 31, 37, 36, 45, 47, 44, 42, 44, 49, 34, 33, 28, 49, 47, 30, 43, 48, 41, 30, 49, 38, 44, 43, 54, 41, 53, 57, 41, 55, 56, 35, 45, 40, 83, 78, 65, 80, 83, 72, 79, 84, Utf8.REPLACEMENT_BYTE, 67, 79, 77, 80, 82, 69, 83, 83, Utf8.REPLACEMENT_BYTE, 81, 85, 65, 76, 73, 84, 89, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -28, -23, -22, -15, -26, -2, -28, -8, -22, -24, -12, -13, -23, 9, 5, -7, -1, -9, 2, -11, -7, 5, 4, 10, -5, 14, 10, 64, 61, 60, 59, 64, 60, Utf8.REPLACEMENT_BYTE, 50, 49, 44, 65, Utf8.REPLACEMENT_BYTE, 46, 59, 64, 57, 46, 65, 54, 60, 59, 96, 97, 78, 95, 76, 95, 78, 97, 86, 91, 84, -24, -22, -41, -23, -34, -23, -31, -38, 65, 54, 65, 57, 50, 57, 55, 41, 40, 35, 54, 41, 52, 51, 54, 56, 35, 57, 54, 48, 35, 22, 17, 18, 28, 12, 14, 34, 33, 28, 29, 25, 14, 38, 12, 18, 27, 14, 15, 25, 18, 17, 51, 38, 33, 34, 44, 28, 42, 45, 33, 69, 56, 51, 52, 62, 46, Utf8.REPLACEMENT_BYTE, 65, 52, 59, 62, 48, 51, 46, 66, 56, 73, 52, 46, 49, 72, 67, 52, 66, 30, 17, 12, 13, 23, 7, 29, 26, 20, 4, -9, -13, 5, -17, -16, -9, -6, -9, 2, 7, -19, -15, -10, -13, -15, -7, -19, -9, -4, -9, 2, -9, -17, -6, -19, -14, -13, -6, -17, 7, 82, 69, 65, 83, 61, 62, 69, 72, 69, 80, 85, 59, Utf8.REPLACEMENT_BYTE, 68, 65, Utf8.REPLACEMENT_BYTE, 71, 59, 69, 74, 80, 65, 78, 82, 61, 72};
        String[] r2 = A01;
        String r1 = r2[1];
        String r3 = r2[4];
        if (r1.charAt(29) != r3.charAt(29)) goto L5;
        String[] r4 = A01;
        r4[0] = "aYUm7";
        r4[5] = "aSssW";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"qHmRz", "buvn2cesYrN8zmkoMAJdpkbnyQRY3iAF", "x7vS8I9TWcDRkC3QyQGWlMzhObF4g2wW", "AIjy2jeTbkREqnWnmOA9dVfWABJZ", "IfUpOWHYsX9n2UOxpamTmBNI3XVXxi7a", "s9Ktc", "3piv7SWQV7vtTtwTZRFeo4G9v1NaSSob", "iW7v8IxehIW1LC67DBoujqNPrB3dw9pM"};
        A03();
    }

    public static AnonymousClass14 A00(C3780Yn r6, JSONObject r7, String r8) {
        return A01(r6, r7, r8, false, -1, 0);
    }
}
