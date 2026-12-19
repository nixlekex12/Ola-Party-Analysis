package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3264Ec extends ZY {
    public static String[] A02;
    public C4Y A00;
    public C4Y A01;

    static {
        A02 = new String[]{"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", "3", "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};
    }

    public C3264Ec() {
    }

    private int A00(AbstractC30464o r4, View r5, C4Y r6) {
        int r2 = r6.A0F(r5) + (r6.A0D(r5) / 2);
        if (r4.A1T() == false) goto L7;
        int r1 = r6.A0A();
        int childCenter = r6.A0B();
        int containerCenter = r1 + (childCenter / 2);
    L6:
        return r2 - containerCenter;
    L7:
        int childCenter2 = r6.A06();
        containerCenter = childCenter2 / 2;
        goto L6
    }

    private View A01(AbstractC30464o r9, C4Y r10) {
        int r5 = r9.A0W();
        if (r5 != 0) goto L6;
        return null;
    L6:
        View r7 = null;
        if (r9.A1T() == false) goto L12;
        int r6 = r10.A0A();
        int r3 = r10.A0B();
        if (A02[3].length() != 1) goto L11;
        A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
        int childCount = r3 / 2;
        int childCenter = r6 + childCount;
    L14:
        int i = Integer.MAX_VALUE;
        int absClosest = 0;
    L15:
        if (absClosest >= r5) goto L20;
        View r2 = r9.A0t(absClosest);
        int r1 = r10.A0F(r2);
        int childCount2 = r10.A0D(r2);
        int childCount3 = Math.abs((r1 + (childCount2 / 2)) - childCenter);
        if (childCount3 >= i) goto L19;
        i = childCount3;
        r7 = r2;
    L19:
        absClosest = absClosest + 1;
        goto L15
    L20:
        return r7;
    L11:
        throw new RuntimeException();
    L12:
        int childCount4 = r10.A06();
        childCenter = childCount4 / 2;
        goto L14
    }

    private View A02(AbstractC30464o r8, C4Y r9) {
        int r6 = r8.A0W();
        if (r6 != 0) goto L6;
        return null;
    L6:
        View closestChild = null;
        int childStart = Integer.MAX_VALUE;
        int r4 = 0;
    L7:
        if (r4 >= r6) goto L16;
        View r3 = r8.A0t(r4);
        int childCount = r9.A0F(r3);
        if (childCount >= childStart) goto L15;
        childStart = childCount;
        if (A02[3].length() != 1) goto L13;
        A02[3] = "0";
        closestChild = r3;
        goto L15
    L13:
        throw new RuntimeException();
    L15:
        r4 = r4 + 1;
        goto L7
    L16:
        return closestChild;
    }

    private C4Y A03(AbstractC30464o r2) {
        C4Y r0 = this.A00;
        if (r0 != null) goto L5;
    L6:
        this.A00 = C4Y.A00(r2);
    L8:
        return this.A00;
    L5:
        if (r0.A02 == r2) goto L8;
        goto L6
    }

    private C4Y A04(AbstractC30464o r2) {
        C4Y r0 = this.A01;
        if (r0 != null) goto L5;
    L6:
        this.A01 = C4Y.A01(r2);
    L8:
        return this.A01;
    L5:
        if (r0.A02 == r2) goto L8;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.ZY
    public final int A0C(AbstractC30464o r10, int r11, int r12) {
        int r8 = r10.A0Z();
        if (r8 != 0) goto L5;
        return -1;
    L5:
        View r1 = null;
        if (r10.A21() == false) goto L11;
        r1 = A02(r10, A04(r10));
    L8:
        if (r1 != null) goto L17;
        return -1;
    L17:
        int centerPosition = r10.A0p(r1);
        if (centerPosition != (-1)) goto L20;
        return -1;
    L20:
        boolean r7 = false;
        if (r10.A20() == false) goto L46;
        if (r11 <= 0) goto L45;
        boolean reverseLayout = true;
    L24:
        boolean r5 = false;
        if ((r10 instanceof AnonymousClass50) == false) goto L36;
        int itemCount = r8 - 1;
        PointF r4 = ((AnonymousClass50) r10).A4O(itemCount);
        if (A02[3].length() == 1) goto L42;
        String[] r2 = A02;
        r2[6] = "yuw4mNpzW34AqVSRehlxNeo";
        r2[2] = "wkUUhZpWZ02e";
        if (r4 == null) goto L36;
    L31:
        if (r4.x >= 0.0f) goto L33;
    L34:
        r7 = true;
    L35:
        r5 = r7;
        goto L36
    L33:
        if (r4.y >= 0.0f) goto L35;
    L42:
        A02[0] = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU";
        if (r4 != null) goto L31;
    L36:
        if (r5 == false) goto L40;
        if (reverseLayout == true) goto L39;
        return centerPosition;
    L39:
        return centerPosition - 1;
    L40:
        if (reverseLayout == true) goto L51;
        return centerPosition;
    L51:
        return centerPosition + 1;
    L45:
        reverseLayout = false;
        goto L24
    L46:
        if (r12 <= 0) goto L48;
        reverseLayout = true;
        goto L24
    L48:
        reverseLayout = false;
        goto L24
    L11:
        if (r10.A20() == false) goto L8;
        C4Y r3 = A03(r10);
        if (A02[3].length() != 1) goto L15;
        A02[4] = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo";
        r1 = A02(r10, r3);
        goto L8
    L15:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.ZY
    public final View A0D(AbstractC30464o r2) {
        if (r2.A21() == false) goto L7;
        return A01(r2, A04(r2));
    L7:
        if (r2.A20() == true) goto L9;
        return null;
    L9:
        return A01(r2, A03(r2));
    }

    @Override // com.facebook.ads.redexgen.X.ZY
    public final C3805Zn A0E(AbstractC30464o r3) {
        if ((r3 instanceof AnonymousClass50) == true) goto L7;
        return null;
    L7:
        return new C3265Ed(this, this.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.X.ZY
    public final int[] A0H(AbstractC30464o r8, View r9) {
        int[] r3 = new int[2];
        if (r8.A20() == false) goto L9;
        r3[0] = A00(r8, r9, A03(r8));
    L5:
        boolean r5 = r8.A21();
        String[] r2 = A02;
        String r1 = r2[1];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L8;
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (r5 == false) goto L14;
        r3[1] = A00(r8, r9, A04(r8));
    L13:
        return r3;
    L14:
        r3[1] = 0;
        goto L13
    L8:
        throw new RuntimeException();
    L9:
        r3[0] = 0;
        goto L5
    }
}
