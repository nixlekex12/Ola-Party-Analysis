package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3621Sg extends KT {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C9Q A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A02;
        if (r2[3].length() == r2[4].length()) goto L11;
        A02[7] = "csAIefbP6dEHufce3C5MSz";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 117);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{67, 86, 81, 82, 92, 13, 91, 82, 99, 82, 95, 13, 96, 97, 78, 95, 97, 82, 81, 13, 93, 89, 78, 102, 86, 91, 84};
    }

    static {
        A02 = new String[]{"aQtlI1Us5cYHMsIV", "ql6TdDFLVKaOF", "ILd0cBh", "B0sTrIURZDTgtQOqZ9wP44Me", "PUGSIMdaF2lm0BEktB", "ig45kctSq2tkP", "eb7l2wEenDPHh06UHeaR81tCSX", "F61vU5UciYvMkd8uRJU0Fm"};
        A02();
    }

    public C3621Sg(C9Q r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (C9Q.A0K(this.A00) == true) goto L6;
        C9Q.A0C(this.A00, A00(0, 27, 120));
        return;
    }
}
