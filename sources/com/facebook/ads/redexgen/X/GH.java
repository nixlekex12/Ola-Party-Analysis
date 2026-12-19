package com.facebook.ads.redexgen.X;

import android.text.Layout;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GH {
    public static byte[] A0E;
    public static String[] A0F;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Layout.Alignment A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final GH A0D;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0E, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {-32, -1, 1, 9, 5, 16, 13, 19, 12, 2, -66, 1, 13, 10, 13, 16, -66, 6, -1, 17, -66, 12, 13, 18, -66, 0, 3, 3, 12, -66, 2, 3, 4, 7, 12, 3, 2, -52, -120, -79, -80, -74, 98, -91, -79, -82, -79, -76, 98, -86, -93, -75, 98, -80, -79, -74, 98, -92, -89, -89, -80, 98, -90, -89, -88, -85, -80, -89, -90, 112};
        if (A0F[3].charAt(14) == 'v') goto L7;
        A0F[7] = "ykTASi";
        A0E = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0F = new String[]{"EnH25CHWMSY6kl25xfmHDjH3RJCVhcCa", "c9QwS3HStmnCaTv4XqOiovcAW3vqBlCk", "yJ9YFZ76HfVljhtFvtfSYsYYLHoVkMB3", "y69MVLIQwTRqYQkH6ft3AFsQHNhuhuqd", "HDxitRoDWw9zLH1l", "uTT6gRFq1HF7aES4vampCOqVAKYvWyzU", "m9Eh3F3c5Q4haO7Pkkaf6ux3SCszBLsk", "9FJhR48G617i"};
        A02();
    }

    public GH() {
        this.A06 = -1;
        this.A07 = -1;
        this.A02 = -1;
        this.A05 = -1;
        this.A04 = -1;
    }

    private GH A00(GH r5, boolean r6) {
        if (r5 != null) goto L4;
    L39:
        return this;
    L4:
        if (this.A0C == true) goto L9;
        if (r5.A0C == false) goto L9;
        A0B(r5.A03);
    L9:
        if (this.A02 != (-1)) goto L12;
        this.A02 = r5.A02;
    L12:
        if (this.A05 != (-1)) goto L15;
        this.A05 = r5.A05;
    L15:
        if (this.A09 != null) goto L18;
        this.A09 = r5.A09;
    L18:
        if (this.A06 != (-1)) goto L21;
        this.A06 = r5.A06;
    L21:
        if (this.A07 != (-1)) goto L24;
        this.A07 = r5.A07;
    L24:
        if (this.A08 != null) goto L27;
        this.A08 = r5.A08;
    L27:
        if (this.A04 != (-1)) goto L33;
        int r3 = r5.A04;
        String[] r2 = A0F;
        String r1 = r2[2];
        String r4 = r2[0];
        if (r1.charAt(27) != r4.charAt(27)) goto L31;
        A0F[1] = "7dqV6HxUrZiNBplekuLou9nhbRk7RVhU";
        this.A04 = r3;
        this.A00 = r5.A00;
        goto L33
    L31:
        throw new RuntimeException();
    L33:
        if (r6 == false) goto L39;
        if (this.A0B == true) goto L39;
        if (r5.A0B == false) goto L39;
        A0A(r5.A01);
        goto L39
    }

    public final float A03() {
        return this.A00;
    }

    public final int A04() {
        if (this.A0B == false) goto L11;
        int r3 = this.A01;
        if (A0F[4].length() == 32) goto L9;
        A0F[7] = "KTxuuxMEH1VJoR6Md1";
        return r3;
    L9:
        throw new RuntimeException();
    L11:
        throw new IllegalStateException(A01(0, 38, 117));
    }

    public final int A05() {
        if (this.A0C == false) goto L7;
        return this.A03;
    L7:
        throw new IllegalStateException(A01(38, 32, 25));
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        int r4 = this.A02;
        if (r4 == (-1)) goto L5;
    L7:
        int r3 = 0;
        if (r4 != 1) goto L15;
        int r1 = 1;
    L11:
        if (this.A05 != 1) goto L14;
        r3 = 2;
    L14:
        return r1 | r3;
    L15:
        r1 = 0;
        goto L11
    L5:
        if (this.A05 != (-1)) goto L7;
        return -1;
    }

    public final Layout.Alignment A08() {
        return this.A08;
    }

    public final GH A09(float r1) {
        this.A00 = r1;
        return this;
    }

    public final GH A0A(int r2) {
        this.A01 = r2;
        this.A0B = true;
        return this;
    }

    public final GH A0B(int r5) {
        if (this.A0D != null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        String[] r2 = A0F;
        String r1 = r2[2];
        String r3 = r2[0];
        if (r1.charAt(27) != r3.charAt(27)) goto L8;
        A0F[1] = "pCA0IZ9lubeHZB9SkjDL2kYLsCYdHLPR";
        this.A03 = r5;
        this.A0C = true;
        return this;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final GH A0C(int r1) {
        this.A04 = r1;
        return this;
    }

    public final GH A0D(Layout.Alignment r1) {
        this.A08 = r1;
        return this;
    }

    public final GH A0E(GH r2) {
        return A00(r2, true);
    }

    public final GH A0F(String r2) {
        if (this.A0D != null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A09 = r2;
        return this;
    L7:
        r0 = false;
        goto L5
    }

    public final GH A0G(String r1) {
        this.A0A = r1;
        return this;
    }

    public final GH A0H(boolean r2) {
        if (this.A0D != null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A02 = r2 ? 1 : 0;
        return this;
    L7:
        r0 = false;
        goto L5
    }

    public final GH A0I(boolean r2) {
        if (this.A0D != null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A05 = r2 ? 1 : 0;
        return this;
    L7:
        r0 = false;
        goto L5
    }

    public final GH A0J(boolean r2) {
        if (this.A0D != null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A06 = r2 ? 1 : 0;
        return this;
    L7:
        r0 = false;
        goto L5
    }

    public final GH A0K(boolean r2) {
        if (this.A0D != null) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A07 = r2 ? 1 : 0;
        return this;
    L7:
        r0 = false;
        goto L5
    }

    public final String A0L() {
        return this.A09;
    }

    public final String A0M() {
        return this.A0A;
    }

    public final boolean A0N() {
        return this.A0B;
    }

    public final boolean A0O() {
        return this.A0C;
    }

    public final boolean A0P() {
        if (this.A06 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0Q() {
        if (this.A07 != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
