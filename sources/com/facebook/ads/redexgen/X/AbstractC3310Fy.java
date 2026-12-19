package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3310Fy {
    public static byte[] A00;
    public static String[] A01;
    public static final int A02 = 0;
    public static final int A03 = 0;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 55);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{56, 30, 26, 46, 15, 18, 23, 37, 53, 38, 80, 40, 46, 86, 91, 108, 84, 86, 79, 79, 86, 81, 88, 31, 77, 90, 82, 94, 86, 81, 91, 90, 77, 31, 80, 89, 31, 82, 94, 83, 89, 80, 77, 82, 90, 91, 31, 108, 122, 118, 31, 113, 126, 115, 31, 74, 81, 86, 75, 17};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A03(long r13, C3361Hz r15, C4[] r16) {
    L3:
        if (r15.A04() <= 1) goto L44;
        int r7 = A00(r15);
        int r6 = A00(r15);
        int r3 = r15.A06();
        if (A01[3].charAt(16) != 'B') goto L7;
        String[] r2 = A01;
        r2[4] = "sJRWMhzWyXWsYNwcYdMxu9waYeZJW4nD";
        r2[5] = "JDck5DNLGL8VXNpOftdo1S17ghv9bSuy";
        int r4 = r3 + r6;
        if (r6 != (-1)) goto L11;
    L12:
        Log.w(A01(0, 7, 76), A01(15, 45, 8));
        r4 = r15.A07();
    L13:
        r15.A0Y(r4);
        goto L3
    L11:
        if (r6 > r15.A04()) goto L12;
        if (r7 != 4) goto L13;
        if (r6 < 8) goto L13;
        int r10 = r15.A0E();
        int r9 = r15.A0I();
        int r8 = 0;
        if (r9 != 49) goto L21;
        r8 = r15.A08();
    L21:
        int r11 = r15.A0E();
        if (r9 != 47) goto L24;
        r15.A0Z(1);
    L24:
        int r5 = 0;
        if (r10 != 181) goto L43;
        if (r9 == 49) goto L29;
        if (r9 != 47) goto L43;
    L29:
        if (r11 != 3) goto L43;
        boolean r1 = true;
    L31:
        if (r9 == 49) goto L33;
    L38:
        if (r1 == false) goto L13;
        int r0 = r15.A0E() & 31;
        r15.A0Z(1);
        int r12 = r0 * 3;
        int r14 = r15.A06();
        int r17 = r16.length;
    L40:
        if (r5 >= r17) goto L13;
        C4 r18 = r16[r5];
        r15.A0Y(r14);
        r18.AFR(r15, r12);
        r18.AFS(r13, 1, r12, 0, null);
        r5 = r5 + 1;
        goto L40
    L33:
        if (r8 != A03) goto L35;
    L36:
        boolean r19 = true;
    L37:
        r1 = r1 & r19;
        goto L38
    L35:
        if (r8 == A02) goto L36;
        r19 = false;
    L43:
        r1 = false;
        goto L31
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"UAa0Z", "y84zlLC7EVblAi9s6IjzDwtWlv", "hWSmc3nAoC6lO20JdXQ8UQAJh4", "HAxIJdFwG2BHjJ6kBVBijNmfixc4v4eM", "sMFPtSIIwmEBUNkX5nfAspCddytOxG7k", "XuEZcwrwjFPAmN9wFCdffjeuCf3K5K0k", "0bJFkLVdjL4ExnLkyIfxNw93FYOhEgu9", "GtmYUKm65Uny9K5bn1TkELKUpeSnjSJ3"};
        A02();
        A03 = IF.A08(A01(11, 4, 88));
        A02 = IF.A08(A01(7, 4, 86));
    }

    public static int A00(C3361Hz r3) {
        int r2 = 0;
    L3:
        int value = r3.A04();
        if (value == 0) goto L6;
        int b = r3.A0E();
        r2 = r2 + b;
        if (b == 255) goto L3;
        return r2;
    L6:
        if (A01[0].length() != 5) goto L8;
        String[] r4 = A01;
        r4[2] = "XY7JbweA6fzPXsut6MPl2wkiFN";
        r4[1] = "9Cope1RtGoIRUkWui2tRq11YR8";
        return -1;
    L8:
        throw new RuntimeException();
    }
}
