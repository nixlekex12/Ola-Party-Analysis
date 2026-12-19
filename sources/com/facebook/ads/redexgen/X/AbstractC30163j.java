package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC30163j {
    public static byte[] A00;
    public static final C30153i A01 = null;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{115, 114, 82, 121, 111, 104, 121, 120, 76, 110, 121, 79, 127, 110, 115, 112, 112, 6, 7, 39, 12, 26, 29, 12, 13, 58, 10, 27, 6, 5, 5, 119, 118, 86, 125, 107, 108, 125, 124, 75, 123, 106, 119, 116, 116, 89, 123, 123, 125, 104, 108, 125, 124, 126, 127, 66, 101, 112, 99, 101, 95, 116, 98, 101, 116, 117, 66, 114, 99, 126, 125, 125, 85, 84, 105, 78, 85, 74, 116, 95, 73, 78, 95, 94, 105, 89, 72, 85, 86, 86};
    }

    static {
        A01();
        if (Build.VERSION.SDK_INT < 21) goto L7;
        A01 = new C3286Ey();
        return;
    L7:
        if (Build.VERSION.SDK_INT < 19) goto L9;
        A01 = new C3815Zx();
        return;
    L9:
        A01 = new C30153i();
    }

    public static void A02(ViewParent r1, View r2, int r3) {
        if (0 != 0) goto L5;
        if (r3 != 0) goto L9;
        A01.A03(r1, r2);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(72, 18, 122));
    }

    public static void A03(ViewParent r1, View r2, int r3, int r4, int r5, int r6, int r7) {
        if (0 != 0) goto L5;
        if (r7 != 0) goto L9;
        A01.A04(r1, r2, r3, r4, r5, r6);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(17, 14, 41));
    }

    public static void A04(ViewParent r1, View r2, int r3, int r4, int[] r5, int r6) {
        if (0 != 0) goto L5;
        if (r6 != 0) goto L9;
        A01.A05(r1, r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(0, 17, 92));
    }

    public static void A05(ViewParent r1, View r2, View r3, int r4, int r5) {
        if (0 != 0) goto L5;
        if (r5 != 0) goto L9;
        A01.A06(r1, r2, r3, r4);
        return;
    L9:
        return;
    L5:
        throw new NullPointerException(A00(31, 22, 88));
    }

    public static boolean A06(ViewParent r1, View r2, float r3, float r4) {
        return A01.A07(r1, r2, r3, r4);
    }

    public static boolean A07(ViewParent r1, View r2, float r3, float r4, boolean r5) {
        return A01.A08(r1, r2, r3, r4, r5);
    }

    public static boolean A08(ViewParent r1, View r2, View r3, int r4, int r5) {
        if (0 != 0) goto L5;
        if (r5 == 0) goto L8;
        return false;
    L8:
        return A01.A09(r1, r2, r3, r4);
    L5:
        throw new NullPointerException(A00(53, 19, 81));
    }
}
