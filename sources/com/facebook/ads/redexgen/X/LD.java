package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class LD {
    public static byte[] A00;
    public static String[] A01;
    public static final float A02 = 0.0f;
    public static final DisplayMetrics A03 = null;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A01[2].charAt(25) == 'h') goto L11;
        A01[4] = "";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] - r6) - 125);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        if (A01[0].length() == 18) goto L7;
        A01[0] = "y1BiGtkR2PGy";
        A00 = new byte[]{75, 61, 66, 56, 67, 75};
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"r58", "tPr1p", "f5lIxAtAKiBQqbeb00DIw30sTyOB6Nip", "UA77sayfFIN4rDJ1yzqar5h", "qcYJgrhXwK3F7gc49b8OJRulLZ0tc", "aw", "BC", "ZwT7VrzK7C4B3AE5wUb8SA17JwCvGXhw"};
        A02();
        DisplayMetrics r0 = Resources.getSystem().getDisplayMetrics();
        A03 = r0;
        A02 = r0.density;
    }

    public static int A00(Context r4) {
        WindowManager windowManager = (WindowManager) r4.getSystemService(A01(0, 6, 87));
        if (windowManager != null) goto L5;
        return 13;
    L5:
        Display r3 = windowManager.getDefaultDisplay();
        if (A01[3].length() == 18) goto L23;
        A01[2] = "2bhCmdFfmb6UvowfNGVxOCNiLCVaOJfv";
        switch(r3.getOrientation()) {
            case 0: goto L20;
            case 1: goto L15;
            case 2: goto L12;
            case 3: goto L10;
            default: goto L9;
        };
    L9:
        return 13;
    L10:
        return 8;
    L12:
        return 9;
    L20:
        return 1;
    L15:
        if (A01[3].length() == 18) goto L18;
        A01[0] = "BNF7ZQJYQPI9GTH2pfcSvMp6af8oi";
        return 0;
    L18:
        A01[7] = "9xnRWvfnvAuFWSokCiPir6t5eweLHrnN";
        return 0;
    L23:
        throw new RuntimeException();
    }
}
