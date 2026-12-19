package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class EM implements Y5, AA {
    public static byte[] A09;
    public static String[] A0A;
    public int A00;
    public int A01;
    public long A02;
    public AB A03;
    public FB A04;
    public boolean A05;
    public boolean A06;
    public Format[] A07;
    public final int A08;

    public static String A0w(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A09, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] ^ r6;
        String[] r2 = A0A;
        String r1 = r2[4];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L9;
        String[] r9 = A0A;
        r9[2] = "sONUtG9kcKy8d61ZBFdh1qYmD6uC6oh7";
        r9[6] = "okSWHoPOYn7Fcc6ZCgaoehlpub0ImFoA";
        r3[r7] = (byte) (r8 ^ 47);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A0x() {
        A09 = new byte[]{52, 54, 57, 22, 52, 38, 34, 62, 37, 50, 4, 50, 36, 36, 62, 56, 57};
    }

    public abstract void A15();

    public abstract void A16(long r1, boolean r3) throws C31519c;

    static {
        A0A = new String[]{"9qnQyWyVOy7Yt1e5kI69WFnVp2gMy1V", "BpqCVyh3b", "BBu5XuJM3kgxNsyZ7X9f0tLDZOMhAb0I", "70xG0YQvSL9bnkI9uxU7IiqBWrnzW1xT", "FprTHacbfyfVlL7HNnWkMu7r", "uMfJClZk5qH56MPpWubSpXt", "rGQzHUHjzvUiqILZEsrKwpyReixzpim3", "VNUv5nSJy2Heuf3XsCr3Vyrq4xzGHGIU"};
        A0x();
    }

    public EM(int r2) {
        this.A08 = r2;
        this.A05 = true;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bc != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<?> */
    public static boolean A0y(InterfaceC3202Bc<?> r1, DrmInitData r2) {
        if (r2 != null) goto L5;
        return true;
    L5:
        if (r1 != null) goto L9;
        return false;
    L9:
        throw new NullPointerException(A0w(0, 17, 120));
    }

    public final int A0z() {
        return this.A00;
    }

    public final int A10(long r4) {
        return this.A04.AGO(r4 - this.A02);
    }

    public final int A11(C31639p r8, C3758Xr r9, boolean r10) {
        int r6 = this.A04.AEK(r8, r9, r10);
        if (r6 != (-4)) goto L12;
        if (r9.A04() == false) goto L10;
        this.A05 = true;
        if (this.A06 == false) goto L9;
        return -4;
    L9:
        return -3;
    L10:
        r9.A00 += this.A02;
    L16:
        return r6;
    L12:
        if (r6 != (-5)) goto L16;
        Format r5 = r8.A00;
        if (r5.A0G == Long.MAX_VALUE) goto L16;
        r8.A00 = r5.A0H(r5.A0G + this.A02);
        goto L16
    }

    public final AB A12() {
        return this.A03;
    }

    public void A13() throws C31519c {
    }

    public void A14() throws C31519c {
    }

    public void A17(boolean r1) throws C31519c {
    }

    public void A18(Format[] r1, long r2) throws C31519c {
    }

    public final boolean A19() {
        if (this.A05 == false) goto L7;
        return this.A06;
    L7:
        return this.A04.A9C();
    }

    public final Format[] A1A() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void A58() {
        boolean r0 = true;
        if (this.A01 != 1) goto L6;
    L4:
        AbstractC3336Ha.A04(r0);
        this.A01 = 0;
        this.A04 = null;
        this.A07 = null;
        this.A06 = false;
        A15();
        return;
    L6:
        r0 = false;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void A5V(AB r3, Format[] r4, FB r5, long r6, boolean r8, long r9) throws C31519c {
        if (this.A01 != 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A03 = r3;
        this.A01 = 1;
        A17(r8);
        AFD(r4, r5, r9);
        A16(r6, r8);
        return;
    L7:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final AA A6I() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public InterfaceC3352Hq A7N() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final int A81() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final FB A84() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Y5, com.facebook.ads.redexgen.X.AA
    public final int A8C() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.A7
    public void A8V(int r1, Object r2) throws C31519c {
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A8a() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final boolean A8y() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AAP() throws IOException {
        this.A04.AAM();
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFD(Format[] r2, FB r3, long r4) throws C31519c {
        AbstractC3336Ha.A04(!this.A06);
        this.A04 = r3;
        this.A05 = false;
        this.A07 = r2;
        this.A02 = r4;
        A18(r2, r4);
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFN(long r2) throws C31519c {
        this.A06 = false;
        this.A05 = false;
        A16(r2, false);
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AFy() {
        this.A06 = true;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void AG2(int r1) {
        this.A00 = r1;
    }

    public int AGg() throws C31519c {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void start() throws C31519c {
        boolean r0 = true;
        if (this.A01 != 1) goto L6;
    L4:
        AbstractC3336Ha.A04(r0);
        this.A01 = 2;
        A13();
        return;
    L6:
        r0 = false;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.Y5
    public final void stop() throws C31519c {
        if (this.A01 != 2) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A01 = 1;
        A14();
        return;
    L7:
        r0 = false;
        goto L5
    }
}
