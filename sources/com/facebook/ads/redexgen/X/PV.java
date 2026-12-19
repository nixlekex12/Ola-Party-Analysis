package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PV implements View.OnTouchListener {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3638Sx A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{74, 76, 90, 77, 96, 92, 83, 86, 92, 84, 96, 86, 94, 93, 91, 93, 75, 92, 113, 69, 75, 87, 94, 79, 74, 113, 77, 66, 71, 77, 69, 113, 71, 79, 76};
    }

    static {
        A02 = new String[]{"nTJw2HQmlXly2UF06", "09pvuqNAuk0d0kWf9oP4EF7vD9WhRuQ2", "C723y22SlktCgvbyr", "ZmMyMPPk6FEy4XD3gqTK2d5Nku0Q81Z0", "skuvOwmau9g9aPLOFCXPmD", "axafZnGOpn7qXt4tgge2fS17aPq3Kcv5", "MD612YACy1aZjZYrd9Q8DckZRQGlrVYC", "HeA9vxZD3qLAMjz4pEIeKnSfi2CXY38t"};
        A01();
    }

    public PV(C3638Sx r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        switch(r6.getActionMasked()) {
            case 0: goto L16;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        C3638Sx.A0A(this.A00);
        if (A02[7].length() != 32) goto L9;
        A02[3] = "V8Iyg5ceA0qUXrZrfcXrbF7yHzuc3ZLC";
        if (C3638Sx.A0s(this.A00) == false) goto L13;
        return false;
    L13:
        if (C3638Sx.A09(this.A00) < 5) goto L23;
        C3638Sx.A0x(this.A00, true);
        C3638Sx.A0e(this.A00, A00(0, 14, 62));
        return false;
    L23:
        return false;
    L9:
        throw new RuntimeException();
    L16:
        if (C3638Sx.A0r(this.A00) == false) goto L18;
        return false;
    L18:
        if (C3638Sx.A0C(this.A00) != null) goto L20;
        return false;
    L20:
        if (C3638Sx.A0C(this.A00).isAcceptingText() == false) goto L27;
        C3638Sx.A0w(this.A00, true);
        C3638Sx.A0e(this.A00, A00(14, 21, 47));
        return false;
    L27:
        return false;
    }
}
