package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class GS {
    public static byte[] A00;
    public static String[] A01;
    public static final Pattern A02 = null;
    public static final Pattern A03 = null;

    public static String A02(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[4].charAt(7) == 'a') goto L11;
        A01[4] = "NgHJChfDsWA9aQDgFnI07vXtmTssrLt0";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 103);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A00 = new byte[]{7, -39, -35, 16, 8, -3, -5, 12, -3, -4, -72, -17, -35, -38, -18, -20, -20, -58, -72, -33, 7, 12, -72, -12, 9, 22, 7, 9, 18, 24, 5, 11, 9, 23, -60, 17, 25, 23, 24, -60, 9, 18, 8, -60, 27, 13, 24, 12, -60, -55, -45, -91, 55, 39, 40, 45, 30, 1, 1, -7, 85, -30, 2, 7, 3, 2, 24, -3, -27, 118, 66, 70, -58, -34, -52, -55, -35, -37, -37, -81, -81, -89, 3, -112, -80, -75, -79, -80, -58, -85};
    }

    static {
        A01 = new String[]{"mrSAwXtvA48pKDbYm7Wldl5aXQuRkGdI", "fbJ004pbEzPzRxWccwuVKG55hrVCh", "rUGvTWjAKrexOA4wkcPi8vLiUWrJjNTX", "GXri66PfJCwBQDboa2OTJvm", "EWHNad80frv4tcDt6njDAOtFLZM1nox1", "w8DKXrbkod7LTDg6ra7kwJaOsoQJy0WV", "9chw5e5", "pdwJMmZou7a5Bc5N0u9b6z7FU4fjoJm4"};
        A03();
        A02 = Pattern.compile(A02(52, 16, 114));
        A03 = Pattern.compile(A02(68, 22, 32));
    }

    public static float A00(String r3) throws NumberFormatException {
        if (r3.endsWith(A02(0, 1, 123)) == false) goto L7;
        return Float.parseFloat(r3.substring(0, r3.length() - 1)) / 100.0f;
    L7:
        throw new NumberFormatException(A02(23, 27, 61));
    }

    public static long A01(String r10) throws NumberFormatException {
        long r8 = 0;
        String[] r6 = IF.A0m(r10, A02(50, 2, 16));
        int r7 = 0;
        String[] r5 = IF.A0l(r6[0], A02(1, 1, 56));
        int r4 = r5.length;
    L3:
        if (r7 >= r4) goto L5;
        long value = Long.parseLong(r5[r7]);
        r8 = (60 * r8) + value;
        r7 = r7 + 1;
        goto L3
    L5:
        long r9 = r8 * 1000;
        if (r6.length != 2) goto L9;
        long value2 = Long.parseLong(r6[1]);
        r9 = r9 + value2;
    L9:
        return 1000 * r9;
    }

    public static void A04(C3361Hz r4) throws C3301Fp {
        String r5 = r4.A0P();
        if (r5 != null) goto L5;
    L7:
        StringBuilder r3 = new StringBuilder();
        String line = A02(2, 21, 49);
        throw new C3301Fp(r3.append(line).append(r5).toString());
    L5:
        if (A03.matcher(r5).matches() == false) goto L7;
    }
}
