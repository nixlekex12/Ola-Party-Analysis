package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3673Ug implements LU {
    public static byte[] A03;
    public static String[] A04;
    public int A00;
    public String A01;
    public final LU A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        byte r8 = r3[r7];
        String[] r2 = A04;
        if (r2[5].charAt(25) == r2[3].charAt(25)) goto L9;
        String[] r9 = A04;
        r9[5] = "Ai5XpAh7M4hRkPfPQf54GYnUnAkHicBv";
        r9[3] = "aIcIWiLMc3Hy2WApHOm5eO35KvTaoUWD";
        r3[r7] = (byte) ((r8 - r6) - 83);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A03 = new byte[]{-117, -117, 125, -128};
    }

    static {
        A04 = new String[]{"3JpGgMVfhEKs4h1tr8RMzDA7DOHokops", "dXqQ9QAcXKU8whF3kmnzOWjNbVMrrIOv", "otwaAvusvekoag06qMT5pISHPHVrRcMV", "WpvUEDFnYdSXMC7RGaJnlQQN5lPpeUoV", "uIVwlH6eBNHvEYk4kE6nlnhEt8muXj04", "pYVE6LchgLxW1usH7NIdAbU6pOe1Iyyx", "cgHZB3wyyqxQlT2ShG9pTXiCyg", "w9qB75SnMFWvoXL9CpdnGLUKrWLPOybN"};
        A02();
    }

    public C3673Ug(LU r1) {
        this.A02 = r1;
    }

    private void A01() {
        if (this.A01 == null) goto L6;
        this.A02.AE8(this.A01 + A00(0, 4, 10) + this.A00);
        this.A01 = null;
        this.A00 = 0;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void AE8(String r4) {
        if (LW.A0B(r4) == false) goto L6;
        A01();
        this.A02.AE8(r4);
        return;
    L6:
        String r2 = LW.A05(r4);
        String filtered = this.A01;
        if (r2.equals(filtered) == false) goto L9;
        this.A00++;
        return;
    L9:
        A01();
        this.A01 = r2;
        this.A00 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.LU
    public final void flush() {
        A01();
        this.A02.flush();
    }
}
