package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class K9 {
    public static byte[] A00;
    public static String[] A01;
    public static final AtomicReference<String> A02 = null;
    public static final AtomicReference<String> A03 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A09() {
        A00 = new byte[]{118, 98, 123, 116, 126, 116, 120, 126, 116, 121, 125, 116, 116, 122, 116, 125, 124, 98, 47, 56, 42, 62, 72, 6, 3, 9, 16, 56, 11, 8, 0, 0, 14, 9, 0, 72, 12, 66, 71, 77, 84, 124, 80, 90, 77, 64, 17, 111, 46, 37, 52, 55, 47, 50, 43, 31, 33, 36, 51, 31, 35, 47, 45, 45, 47, 46, 88, 68, 68, 64, 67, 10, 31, 31, 87, 66, 81, 64, 88, 21, 67, 30, 86, 81, 83, 85, 82, 95, 95, 91, 30, 83, 95, 93, 4, 24, 24, 28, 31, 86, 67, 67, 27, 27, 27, 73, 31, 66, 10, 13, 15, 9, 14, 3, 3, 7, 66, 15, 3, 1, 83, 83, 83};
    }

    static {
        A01 = new String[]{"DRlsPwjpEwtNoZv5ySnxf", "lqEqsXUgP0JMZJfgrKxewN2wIWHzYKcc", "dBjDOWAGvP7mSKAaP52zl", "ype", "mP5mKraLiX8XnVkHST8LkS5AYOMnukgh", "WxiRHArz5NNbCsZRJT7jzOWIY3Iz", "jBZrwNF22PwjCa8Ii6ulb8rFZ5hC5AS6", "qRbUwr6kgq5VO8gbp3xyKAMHfEJZ"};
        A09();
        A02 = new AtomicReference();
        A03 = new AtomicReference();
    }

    public static String A01(C31087f r3) {
        return A05(r3) + A00(47, 19, 24);
    }

    public static String A02(C31087f r3) {
        String loggingEndpointPrefix = C3369Ih.A0T(r3);
        StringBuilder r4 = new StringBuilder().append(A07(r3, loggingEndpointPrefix));
        String loggingEndpointPrefix2 = A00(22, 14, 63);
        return r4.append(loggingEndpointPrefix2).toString();
    }

    public static String A03(C31087f r3) {
        return A05(r3) + A00(1, 21, 21);
    }

    public static String A04(C31087f r3) {
        String syncEndpointPrefix = C3369Ih.A0U(r3);
        StringBuilder r4 = new StringBuilder().append(A07(r3, syncEndpointPrefix));
        String syncEndpointPrefix2 = A00(36, 11, 123);
        return r4.append(syncEndpointPrefix2).toString();
    }

    public static String A05(C31087f r3) {
        String r1 = A02.get();
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return r1;
    L5:
        String urlOverride = A00(66, 28, LocationRequest.PRIORITY_LOW_POWER);
        return A06(r3, urlOverride);
    }

    public static String A06(C31087f r6, String r7) {
        String r8 = r6.A04().A8F();
        Locale r5 = Locale.US;
        Object[] r4 = new Object[1];
        if (TextUtils.isEmpty(r8) == false) goto L9;
        String r1 = A00(0, 0, 29);
    L5:
        r4[0] = r1;
        if (A01[4].charAt(27) == 'a') goto L11;
        A01[1] = "Rtsd39h1DjNUt9rd7OM3RjcgvmtBKqBR";
        String prefix = String.format(r5, r7, r4);
        return prefix;
    L11:
        throw new RuntimeException();
    L9:
        StringBuilder r3 = new StringBuilder();
        String prefix2 = A00(0, 1, 0);
        r1 = r3.append(prefix2).append(r8).toString();
        goto L5
    }

    public static String A07(C31087f r3, String r4) {
        String r1 = A03.get();
        if (TextUtils.isEmpty(r1) == true) goto L5;
        return r1;
    L5:
        String urlOverride = A00(94, 26, 52);
        return A08(A06(r3, urlOverride), r4);
    }

    public static String A08(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r3;
    L6:
        return r3.replace(A00(120, 3, 124), r4);
    }
}
