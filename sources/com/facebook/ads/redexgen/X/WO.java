package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WO implements C4 {
    public static String[] A0F;
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public F9 A04;
    public F9 A05;
    public F9 A06;
    public FA A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final F7 A0B;
    public final F8 A0C;
    public final InterfaceC3323Gm A0D;
    public final C3361Hz A0E;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A07(C3758Xr r19, F7 r20) {
        long r0 = r20.A01;
        boolean r5 = true;
        this.A0E.A0W(1);
        A06(r0, this.A0E.A00, 1);
        long r1 = r0 + 1;
        byte r3 = this.A0E.A00[0];
        if ((r3 & 128) == 0) goto L34;
    L4:
        int r9 = r3 & 127;
        if (r19.A02.A04 != null) goto L7;
        r19.A02.A04 = new byte[16];
    L7:
        A06(r1, r19.A02.A04, r9);
        long r2 = r1 + ((long) r9);
        if (r5 == false) goto L29;
        this.A0E.A0W(2);
        A06(r2, this.A0E.A00, 2);
        r2 = r2 + 2;
        int r10 = this.A0E.A0I();
    L10:
        int[] r11 = r19.A02.A06;
        if (r11 != null) goto L13;
    L14:
        r11 = new int[r10];
    L15:
        int[] r12 = r19.A02.A07;
        if (A0F[1].charAt(27) == 'T') goto L39;
        A0F[3] = "l74rmj1cvzMl";
        if (r12 != null) goto L20;
    L21:
        r12 = new int[r10];
        if (A0F[3].length() == 12) goto L28;
        A0F[5] = "mTjJh6O10GTQKtsNTzpZkGXCEgBidJyY";
    L24:
        if (r5 == false) goto L35;
        int r4 = r10 * 6;
        this.A0E.A0W(r4);
        A06(r2, this.A0E.A00, r4);
        r2 = r2 + ((long) r4);
        this.A0E.A0Y(0);
        int r6 = 0;
    L26:
        if (r6 >= r10) goto L36;
        r11[r6] = this.A0E.A0I();
        r12[r6] = this.A0E.A0H();
        r6 = r6 + 1;
    L36:
        C3 r7 = r20.A02;
        r19.A02.A03(r10, r11, r12, r7.A03, r19.A02.A04, r7.A01, r7.A02, r7.A00);
        int r8 = (int) (r2 - r20.A01);
        r20.A01 += (long) r8;
        r20.A00 -= r8;
        return;
    L35:
        r11[0] = 0;
        r12[0] = r20.A00 - ((int) (r2 - r20.A01));
        goto L36
    L28:
        String[] r13 = A0F;
        r13[2] = "gGnYbSzqov18WRGS84osGLTli7oQ4";
        r13[0] = "bcZjTvBd8pDqGicoFFRFmeT3NfcxuZ";
        goto L24
    L20:
        if (r12.length >= r10) goto L24;
    L39:
        throw new RuntimeException();
    L13:
        if (r11.length >= r10) goto L15;
    L29:
        r10 = 1;
        if (A0F[4].charAt(3) != 'F') goto L32;
        String[] r14 = A0F;
        r14[7] = "qfwCamou4xH4TsJy70kUYaPJ1paRPrQS";
        r14[6] = "GMGbKrn5SK4TcHFeKaSIsaM2NwTeIDah";
        goto L10
    L32:
        throw new RuntimeException();
    L34:
        r5 = false;
        goto L4
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C4
    public final void AFS(long r11, int r13, int r14, int r15, C3 r16) {
        if (this.A08 == false) goto L6;
        A5n(this.A03);
    L6:
        if (this.A09 == true) goto L8;
    L13:
        long r3 = r11 + this.A00;
        long r6 = (this.A01 - ((long) r14)) - ((long) r15);
        this.A0C.A0G(r3, r13, r6, r14, r16);
        return;
    L8:
        if ((r13 & 1) != 0) goto L10;
        return;
    L10:
        if (this.A0C.A0J(r11) == false) goto L15;
        this.A09 = false;
        goto L13
    }

    static {
        A0F = new String[]{"J778k2tN1A71aNteuaiayf8W9Cwuw9", "SddvXAFvjaaaNZPS5hBFE72C4u8NAkzU", "DlS6L0Rs4yOHZbnixJzGuxf7gpgZ1", "jQlCDwUBXdtP", "ybgFHcAQFxf90xR6S9k4k72uXmSANsHZ", "TXMpPdQfareL1guTNfB0PsKfFvbJoTHv", "R2X9ywuliv1XsGmKXBlkokivcnsZ5nAf", "17XTwjN4yTPZEt52JUGlNgZMXTvW6CfX"};
    }

    public WO(InterfaceC3323Gm r5) {
        this.A0D = r5;
        int r3 = r5.A7D();
        this.A0A = r3;
        this.A0C = new F8();
        this.A0B = new F7();
        this.A0E = new C3361Hz(32);
        F9 r0 = new F9(0, r3);
        this.A04 = r0;
        this.A05 = r0;
        this.A06 = r0;
    }

    private int A00(int r7) {
        if (this.A06.A02 == true) goto L6;
        this.A06.A02(this.A0D.A3X(), new F9(this.A06.A03, this.A0A));
    L6:
        return Math.min(r7, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format r5, long r6) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (A0F[5].charAt(18) == 'x') goto L14;
        A0F[5] = "lOB1PW6jUN1Flr4ublIocLHYYSFUXZqB";
        if (r6 != 0) goto L10;
        return r5;
    L10:
        if (r5.A0G != Long.MAX_VALUE) goto L12;
        return r5;
    L12:
        return r5.A0H(r5.A0G + r6);
    L14:
        throw new RuntimeException();
    }

    private void A02(int r6) {
        long r3 = this.A01 + ((long) r6);
        this.A01 = r3;
        if (r3 != this.A06.A03) goto L6;
        this.A06 = this.A06.A00;
        return;
    }

    private void A03(long r4) {
    L3:
        if (r4 < this.A05.A03) goto L5;
        this.A05 = this.A05.A00;
        goto L3
    }

    private void A04(long r6) {
        if (r6 != (-1)) goto L6;
        return;
    L6:
        if (r6 < this.A04.A03) goto L9;
        this.A0D.AEW(this.A04.A01);
        this.A04 = this.A04.A01();
        goto L6
    L9:
        if (this.A05.A04 >= this.A04.A04) goto L13;
        this.A05 = this.A04;
        return;
    }

    private void A05(long r4, ByteBuffer r6, int r7) {
        A03(r4);
    L3:
        if (r7 <= 0) goto L7;
        int remaining = (int) (this.A05.A03 - r4);
        int r2 = Math.min(r7, remaining);
        byte[] r1 = this.A05.A01.A01;
        int remaining2 = this.A05.A00(r4);
        r6.put(r1, remaining2, r2);
        r7 = r7 - r2;
        r4 = r4 + ((long) r2);
        if (r4 != this.A05.A03) goto L3;
        this.A05 = this.A05.A00;
        goto L3
    }

    private void A06(long r6, byte[] r8, int r9) {
        A03(r6);
        int r3 = r9;
    L3:
        if (r3 <= 0) goto L7;
        int r4 = Math.min(r3, (int) (this.A05.A03 - r6));
        byte[] r2 = this.A05.A01.A01;
        int toCopy = this.A05.A00(r6);
        int remaining = r9 - r3;
        System.arraycopy(r2, toCopy, r8, remaining, r4);
        r3 = r3 - r4;
        r6 = r6 + ((long) r4);
        if (r6 != this.A05.A03) goto L3;
        this.A05 = this.A05.A00;
        goto L3
    }

    private void A08(F9 r7) {
        if (r7.A02 == true) goto L5;
        return;
    L5:
        boolean r3 = this.A06.A02;
        int r1 = ((int) (this.A06.A04 - r7.A04)) / this.A0A;
        int r4 = (r3 ? 1 : 0) + r1;
        if (A0F[5].charAt(18) == 'x') goto L14;
        A0F[1] = "iejtrz5gn5ypfg4If5spWIciPKrb2ZMM";
        C3322Gl[] r0 = new C3322Gl[r4];
        int r2 = 0;
    L9:
        if (r2 >= r0.length) goto L11;
        r0[r2] = r7.A01;
        r7 = r7.A01();
        r2 = r2 + 1;
        goto L9
    L11:
        this.A0D.AEX(r0);
        return;
    L14:
        throw new RuntimeException();
    }

    private final void A09(boolean r5) {
        this.A0C.A0H(r5);
        A08(this.A04);
        F9 r0 = new F9(0, this.A0A);
        this.A04 = r0;
        this.A05 = r0;
        this.A06 = r0;
        this.A01 = 0;
        this.A0D.AGj();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long r2, boolean r4, boolean r5) {
        return this.A0C.A08(r2, r4, r5);
    }

    public final int A0E(C31639p r10, C3758Xr r11, boolean r12, boolean r13, long r14) {
        int result = this.A0C.A09(r10, r11, r12, r13, this.A02, this.A0B);
        switch(result) {
            case -5: goto L23;
            case -4: goto L9;
            case -3: goto L6;
            default: goto L5;
        };
    L6:
        return -3;
    L23:
        this.A02 = r10.A00;
        return -5;
    L5:
        throw new IllegalStateException();
    L9:
        if (r11.A04() == false) goto L11;
        return -4;
    L11:
        if (r11.A00 >= r14) goto L16;
        String[] r2 = A0F;
        String r1 = r2[2];
        String r0 = r2[0];
        int r3 = r1.length();
        int result2 = r0.length();
        if (r3 == result2) goto L22;
        A0F[3] = "3oC8GcXqxYNt";
        r11.A00(Integer.MIN_VALUE);
        goto L16
    L22:
        throw new RuntimeException();
    L16:
        if (r11.A0A() == false) goto L18;
        A07(r11, this.A0B);
    L18:
        int result3 = this.A0B.A00;
        r11.A09(result3);
        long r4 = this.A0B.A01;
        ByteBuffer r5 = r11.A01;
        int result4 = this.A0B.A00;
        A05(r4, r5, result4);
        return -4;
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long r3, boolean r5, boolean r6) {
        A04(this.A0C.A0D(r3, r5, r6));
    }

    public final void A0L(FA r1) {
        this.A07 = r1;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final void A5n(Format r4) {
        Format r2 = A01(r4, this.A00);
        boolean formatChanged = this.A0C.A0K(r2);
        this.A03 = r4;
        this.A08 = false;
        FA r0 = this.A07;
        if (r0 == null) goto L7;
        if (formatChanged == false) goto L8;
        r0.ADS(r2);
        return;
    L8:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final int AFQ(InterfaceC3219Bt r6, int r7, boolean r8) throws IOException, InterruptedException {
        int r4 = A00(r7);
        int r1 = r6.read(this.A06.A01.A01, this.A06.A00(this.A01), r4);
        if (r1 != (-1)) goto L8;
        if (r8 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        A02(r1);
        return r1;
    }

    @Override // com.facebook.ads.redexgen.X.C4
    public final void AFR(C3361Hz r6, int r7) {
    L2:
        if (r7 <= 0) goto L4;
        int r4 = A00(r7);
        byte[] r3 = this.A06.A01.A01;
        int bytesAppended = this.A06.A00(this.A01);
        r6.A0c(r3, bytesAppended, r4);
        r7 = r7 - r4;
        A02(r4);
        goto L2
    }
}
