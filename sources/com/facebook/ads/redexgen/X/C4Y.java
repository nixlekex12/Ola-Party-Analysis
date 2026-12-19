package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4Y, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4Y {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final AbstractC30464o A02;

    static {
        A04();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A03 = new byte[]{84, 83, 75, 92, 81, 84, 89, 29, 82, 79, 84, 88, 83, 73, 92, 73, 84, 82, 83};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C(View r1);

    public abstract int A0D(View r1);

    public abstract int A0E(View r1);

    public abstract int A0F(View r1);

    public abstract int A0G(View r1);

    public abstract int A0H(View r1);

    public abstract void A0J(int r1);

    public C4Y(AbstractC30464o r2) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = r2;
    }

    public /* synthetic */ C4Y(AbstractC30464o r1, C3804Zm r2) {
        this(r1);
    }

    public static C3804Zm A00(AbstractC30464o r1) {
        return new C3804Zm(r1);
    }

    public static C3803Zl A01(AbstractC30464o r1) {
        return new C3803Zl(r1);
    }

    public static C4Y A02(AbstractC30464o r1, int r2) {
        switch(r2) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException(A03(0, 19, 11));
    L6:
        return A01(r1);
    L8:
        return A00(r1);
    }

    public final int A05() {
        if (Integer.MIN_VALUE != this.A00) goto L7;
        return 0;
    L7:
        return A0B() - this.A00;
    }

    public final void A0I() {
        this.A00 = A0B();
    }
}
