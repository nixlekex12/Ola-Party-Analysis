package com.facebook.ads.redexgen.X;

import android.content.Context;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LW {
    public static byte[] A00;
    public static final Pattern A01 = null;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{89, 45, 2, 90, 16, 5, 45, 2, 90, 42, 16, 92, 11, 95, 44, 90, 88, 42, 48, 92, 43, 44, 95, 91, 120, 78, 73, 73, 94, 85, 79, 27, 72, 79, 90, 88, 80, 27, 79, 73, 90, 88, 94, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int r4) {
        if (r4 > 0) goto L5;
        return null;
    L5:
        float rate = new Random().nextFloat();
        if (rate < (1.0f / r4)) goto L8;
        return null;
    L8:
        return A00();
    }

    public static String A03(Context r3, Throwable r4) {
        int r2 = C3369Ih.A0I(r3);
        int maxStacktraceLines = C3369Ih.A02(r3);
        return A06(r4, r2, maxStacktraceLines, C3369Ih.A1G(r3));
    }

    public static String A04(String r2) {
        Matcher r1 = A01.matcher(r2);
        if (r1.matches() == true) goto L5;
        return r2;
    L5:
        return r1.group(1);
    }

    public static /* synthetic */ String A05(String r0) {
        return A04(r0);
    }

    public static String A06(Throwable r5, int r6, int r7, boolean r8) {
        String r4 = A02(0, 0, 122);
        if (r5 != null) goto L15;
        return r4;
    L15:
        C3674Uh r2 = new C3674Uh(null);     // Catch: Exception -> L14
        LU r3 = r2;
        if (r7 < 0) goto L8;
        r3 = new C3672Uf(r3, r7);     // Catch: Exception -> L14
    L8:
        if (r6 < 0) goto L10;
        r3 = new C3671Ue(r3, r6, r6);     // Catch: Exception -> L14
    L10:
        if (r8 == false) goto L12;
        r3 = new C3673Ug(r3);     // Catch: Exception -> L14
    L12:
        C3675Ui r1 = new C3675Ui(r2, 1, r3);     // Catch: Exception -> L14
        r5.printStackTrace(new PrintWriter(new LV(r1)));     // Catch: Exception -> L14
        r1.flush();     // Catch: Exception -> L14
        return r2.toString();
    L14:
        return r4;
    }

    public static boolean A08(LT r4) {
        String middle = r4.A02();
        if (middle != null) goto L6;
        return false;
    L6:
        if (A0A(middle) == false) goto L8;
        return true;
    L8:
        Iterator<String> r1 = r4.A01().iterator();
    L10:
        if (r1.hasNext() == false) goto L14;
        if (A0A(r1.next()) == false) goto L10;
        return true;
    L14:
        Iterator<String> r2 = r4.A00().iterator();
    L16:
        if (r2.hasNext() == false) goto L20;
        if (A0A(r2.next()) == false) goto L16;
        return true;
    L20:
        return false;
    }

    public static /* synthetic */ boolean A09(LT r0) {
        return A08(r0);
    }

    public static boolean A0A(String r3) {
        return r3.contains(A02(43, 16, 62));
    }

    public static /* synthetic */ boolean A0B(String r0) {
        return A0A(r0);
    }
}
