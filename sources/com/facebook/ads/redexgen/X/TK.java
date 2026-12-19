package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TK implements PA {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ B0 A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 51);
        String[] r2 = A02;
        String r1 = r2[0];
        String r9 = r2[7];
        if (r1.charAt(0) == r9.charAt(0)) goto L9;
        String[] r10 = A02;
        r10[3] = "WujDwNVbN3bAuExlfya79vhQsxgnNgQM";
        r10[5] = "dVRJVduTnq2Mgx4vxcEM2Hhpe9jWwRq5";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{91, 90, 44, 111, 126, 109, 127, 100, 105, 104, 87, 69, 66, 127, 86, 73, 69, 87};
    }

    static {
        A02 = new String[]{"0PGepnyvQncL93SwwJBKfYdUcygiJGu5", "mA1Oa6p2jIMu30EggfbRnzpoMhUl4ssl", "uwNPSbrm", "iNgEEx1gRKfrkJTOWqECaM4K08S9ZrIg", "vqVg9oljZl3AjvyleCGqLOYkhmYrxu", "amhtUlMIP3hZuFCKepG62aSokShv2UYv", "BTFyXEOVMEP0nOw0jY0q9zOCSLZ2OeYc", "tcCWg0XVw1JTHEC59N6ZXoklrHSl9wSv"};
        A01();
    }

    public TK(B0 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final void ACl() {
        C3779Ym context = AbstractC31077e.A00();
        if (context == null) goto L6;
        AnonymousClass89 r5 = context.A07();
        int r4 = C8A.A2e;
        C8B r3 = new C8B(A00(0, 10, 63));
        r5.A9a(A00(10, 8, 19), r4, r3);
        return;
    }
}
