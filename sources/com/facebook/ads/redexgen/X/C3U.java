package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Deprecated
public abstract class C3U {
    public static Method A00;
    public static byte[] A01;
    public static String[] A02;

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A02[7].length() != 25) goto L8;
        A02[5] = "REfXy77BkkgR1";
        r7[r8] = (byte) ((r3 ^ r6) ^ 54);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A04() {
        A01 = new byte[]{125, 81, 75, 82, 90, 30, 80, 81, 74, 30, 88, 87, 80, 90, 30, 83, 91, 74, 86, 81, 90, 30, 89, 91, 74, 109, 93, 95, 82, 91, 90, 109, 93, 76, 81, 82, 82, 120, 95, 93, 74, 81, 76, 22, 23, 30, 81, 80, 30, 104, 87, 91, 73, 125, 81, 80, 88, 87, 89, 75, 76, 95, 74, 87, 81, 80, 97, 94, 82, 64, 116, 88, 89, 81, 94, 80, 116, 88, 90, 71, 86, 67, 124, 126, 111, 72, 120, 122, 119, 126, 127, 72, 120, 105, 116, 119, 119, 93, 122, 120, 111, 116, 105};
    }

    static {
        A02 = new String[]{"AQLjxK2FjJRwwoaJIN65VrZWNOsgzmXU", "Ge4igKMki", "nbNH2vhK9", "Sw9TLHolawUN9KVNZQEO3EMAiDKtc0hD", "dGfRjiYjSJpbyPiyGtO7b0cAlrZw4Mrv", "qM6uisHAC1V1e", "EjRY7zjKRQHhcQeKklTfg54KjcLoHLDU", "3qjUfSEuwtGBq6iLvq5s4uOmi"};
        A04();
        if (Build.VERSION.SDK_INT != 25) goto L9;
        A00 = ViewConfiguration.class.getDeclaredMethod(A03(82, 21, 45), new Class[0]);     // Catch: Exception -> L5
        return;
    L5:
        Log.i(A03(66, 16, 1), A03(0, 66, 8));
        return;
    }

    public static float A00(ViewConfiguration r2, Context r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return r2.getScaledHorizontalScrollFactor();
    L7:
        return A02(r2, r3);
    }

    public static float A01(ViewConfiguration r2, Context r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return r2.getScaledVerticalScrollFactor();
    L7:
        return A02(r2, r3);
    }

    public static float A02(ViewConfiguration r3, Context r4) {
        if (Build.VERSION.SDK_INT < 25) goto L10;
        Method r1 = A00;
        if (r1 == null) goto L10;
        return ((Integer) r1.invoke(r3, new Object[0])).intValue();
    L9:
        Log.i(A03(66, 16, 1), A03(0, 66, 8));
    L10:
        TypedValue r5 = new TypedValue();
        if (r4.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r5, true) == true) goto L13;
        return 0.0f;
    L13:
        return r5.getDimension(r4.getResources().getDisplayMetrics());
    }
}
