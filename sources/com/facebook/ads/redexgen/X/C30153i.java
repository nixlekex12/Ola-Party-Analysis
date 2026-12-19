package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30153i {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[4].length() == 2) goto L11;
        String[] r2 = A01;
        r2[1] = "srEyXaBrGYJEdyGE0emXwaTG9JSL50Tx";
        r2[3] = "2nDKISaqZLGgZgCCbZWXnJ7EV4EzVcvR";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 63);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-65, -66, -98, -75, -61, -60, -75, -76, -106, -68, -71, -66, -73, -59, -60, -92, -69, -55, -54, -69, -70, -90, -56, -69, -100, -62, -65, -60, -67, 26, 25, -7, 16, 30, 31, 16, 15, -5, 29, 16, -2, 14, 29, 26, 23, 23, -26, -27, -59, -36, -22, -21, -36, -37, -54, -38, -23, -26, -29, -29, 28, 27, -5, 18, 32, 33, 18, 17, 0, 16, 31, 28, 25, 25, -18, 16, 16, 18, 29, 33, 18, 17, -50, -51, -78, -45, -64, -47, -45, -83, -60, -46, -45, -60, -61, -78, -62, -47, -50, -53, -53, 45, 44, 17, 50, 45, 46, 12, 35, 49, 50, 35, 34, 17, 33, 48, 45, 42, 42};
    }

    static {
        A01 = new String[]{"Xrw23x", "7zPMnydgs3TxzLPidxoXPZBjc3W6JcCM", "VSpvz3ms1TmmGNHPZhiUX8aR3VKIqH3F", "EaUoYVziD6tZiyhi6MmXXr0L0WyyrmGO", "9W1llKphA1b", "WQVWtmgxG", "pfsLxZCw3", "djLiMbltlOZxr4Y20a1py0MoB6XUOCsc"};
        A01();
    }

    public C30153i() {
    }

    public void A03(ViewParent r4, View r5) {
        if (0 != 0) goto L5;
        return;
    L5:
        throw new NullPointerException(A00(101, 18, 127));
    }

    public void A04(ViewParent r4, View r5, int r6, int r7, int r8, int r9) {
        if (0 != 0) goto L5;
        return;
    L5:
        throw new NullPointerException(A00(46, 14, 56));
    }

    public void A05(ViewParent r4, View r5, int r6, int r7, int[] r8) {
        if (0 != 0) goto L5;
        return;
    L5:
        throw new NullPointerException(A00(29, 17, 108));
    }

    public void A06(ViewParent r4, View r5, View r6, int r7) {
        if (0 != 0) goto L5;
        return;
    L5:
        throw new NullPointerException(A00(60, 22, 110));
    }

    public boolean A07(ViewParent r5, View r6, float r7, float r8) {
        if (0 != 0) goto L5;
        String[] r2 = A01;
        String r1 = r2[1];
        String r3 = r2[3];
        if (r1.charAt(19) != r3.charAt(19)) goto L9;
        A01[2] = "2JlvdJxfzc676EJF51BR6DiplsSASM3N";
        return false;
    L9:
        throw new RuntimeException();
    L5:
        throw new NullPointerException(A00(13, 16, 23));
    }

    public boolean A08(ViewParent r4, View r5, float r6, float r7, boolean r8) {
        if (0 != 0) goto L5;
        return false;
    L5:
        throw new NullPointerException(A00(0, 13, 17));
    }

    public boolean A09(ViewParent r4, View r5, View r6, int r7) {
        if (0 != 0) goto L5;
        return false;
    L5:
        throw new NullPointerException(A00(82, 19, 32));
    }
}
