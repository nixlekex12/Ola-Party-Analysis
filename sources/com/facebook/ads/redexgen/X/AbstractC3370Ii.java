package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3370Ii {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 118);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{123, 126, 116, 109, 69, 123, 116, 126, 104, 117, 115, 126, 69, 123, 118, 118, 117, 109, 69, 115, 123, 120, 69, 121, 117, 116, 110, 127, 98, 110, 69, 109, 104, 123, 106, 106, 127, 104, 69, 121, 104, 127, 123, 110, 115, 117, 116, 100, 97, 107, 114, 90, 100, 107, 97, 119, 106, 108, 97, 90, 96, 107, 100, 103, 105, 96, 90, 108, 107, 90, 100, 117, 117, 90, 103, 119, 106, 114, 118, 96, 119, 90, 99, 108, 105, 96, 90, 102, 109, 106, 106, 118, 96, 119, 119, 114, 120, 97, 73, 119, 120, 114, 100, 121, 127, 114, 73, 115, 120, 119, 116, 122, 115, 73, 127, 120, 73, 119, 102, 102, 73, 116, 100, 121, 97, 101, 115, 100, 73, 120, 119, 96, 127, 113, 119, 98, 127, 121, 120, 101, 96, 106, 115, 91, 101, 106, 96, 118, 107, 109, 96, 91, 109, 101, 102, 91, 109, 105, 116, 118, 107, 114, 97, 91, 102, 118, 107, 115, 119, 109, 106, 99, 91, 103, 101, 116, 101, 102, 109, 104, 109, 112, 109, 97, 119, 76, 73, 67, 90, 114, 72, 67, 76, 79, 65, 72, 114, 68, 76, 79};
    }

    public static boolean A02(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A00(0, 47, 108), true);
    }

    public static boolean A03(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A00(47, 47, 115), false);
    }

    public static boolean A04(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A00(139, 46, 114), false);
    }

    public static boolean A05(Context r5) {
        if (Build.VERSION.SDK_INT >= 19) goto L5;
        return false;
    L5:
        if (C3369Ih.A0R(r5).A2Z(A00(185, 15, 91), false) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean A06(Context r3) {
        return C3369Ih.A0R(r3).A2Z(A00(94, 45, 96), false);
    }
}
