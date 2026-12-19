package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3237Co {
    public static String[] A0D;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC3220Bu A06;
    public C4 A07;
    public InterfaceC3234Cl A08;
    public C3236Cn A09;
    public boolean A0A;
    public boolean A0B;
    public final C3232Cj A0C;

    public abstract long A07(C3361Hz r1);

    public abstract boolean A0A(C3361Hz r1, long r2, C3236Cn r4) throws IOException, InterruptedException;

    static {
        A0D = new String[]{"0vhu5jxS", "Yr1jkp10QbCUuCnawnVg6DyED3T", "sHPBJpa0rClOKB4ts4mek83zSMf", "023O0ZSY", "oXq1fAkWHKLdk2C1T6ZzlQ7WbkpG5dco", "r27coonoikndR5VwsgZJDPH1Xbh3nrzE", "wA4WoZs0OtPlvEvglX5psUeQApq37N8U", "1wN1LzZhcL4LE4gXrEEsM7fopE3lhqwu"};
    }

    public AbstractC3237Co() {
        this.A0C = new C3232Cj();
    }

    private int A00(InterfaceC3219Bt r13) throws IOException, InterruptedException {
        boolean r2 = true;
    L3:
        if (r2 == false) goto L11;
        boolean readingHeaders = this.A0C.A05(r13);
        if (readingHeaders == false) goto L6;
        this.A03 = r13.A7i() - this.A04;
        r2 = A0A(this.A0C.A02(), this.A04, this.A09);
        if (r2 == false) goto L3;
        this.A04 = r13.A7i();
        goto L3
    L6:
        this.A01 = 3;
        return -1;
    L11:
        this.A00 = this.A09.A00.A0C;
        boolean readingHeaders2 = this.A0A;
        if (readingHeaders2 == true) goto L15;
        this.A07.A5n(this.A09.A00);
        this.A0A = true;
    L15:
        if (this.A09.A01 == null) goto L20;
        this.A08 = this.A09.A01;
    L17:
        this.A09 = null;
        this.A01 = 2;
        this.A0C.A04();
        return 0;
    L20:
        if (r13.A7I() != (-1)) goto L22;
        this.A08 = new XD(null);
        goto L17
    L22:
        C3233Ck firstPayloadPageHeader = this.A0C.A01();
        this.A08 = new XJ(this.A04, r13.A7I(), this, firstPayloadPageHeader.A01 + firstPayloadPageHeader.A00, firstPayloadPageHeader.A05);
        goto L17
    }

    private int A01(InterfaceC3219Bt r15, C3223Bz r16) throws IOException, InterruptedException {
        long position = this.A08.AEI(r15);
        if (position < 0) goto L7;
        r16.A00 = position;
        return 1;
    L7:
        if (position >= (-1)) goto L10;
        A08(-(2 + position));
    L10:
        if (this.A0B == true) goto L13;
        this.A06.AFi(this.A08.A4m());
        this.A0B = true;
    L13:
        if (this.A03 <= 0) goto L15;
    L16:
        this.A03 = 0;
        C3361Hz r9 = this.A0C.A02();
        long r12 = A07(r9);
        if (r12 < 0) goto L21;
        long r7 = this.A02;
        long granulesInPacket = r7 + r12;
        if (granulesInPacket < this.A05) goto L21;
        long r6 = A03(r7);
        this.A07.AFR(r9, r9.A07());
        this.A07.AFS(r6, 1, r9.A07(), 0, null);
        this.A05 = -1;
    L21:
        this.A02 += r12;
        return 0;
    L15:
        if (this.A0C.A05(r15) == true) goto L16;
        this.A01 = 3;
        return -1;
    }

    public final int A02(InterfaceC3219Bt r4, C3223Bz r5) throws IOException, InterruptedException {
        switch(this.A01) {
            case 0: goto L11;
            case 1: goto L8;
            case 2: goto L7;
            default: goto L5;
        };
    L8:
        r4.AGP((int) this.A04);
        this.A01 = 2;
        return 0;
    L5:
        throw new IllegalStateException();
    L7:
        return A01(r4, r5);
    L11:
        return A00(r4);
    }

    public final long A03(long r5) {
        return (1000000 * r5) / ((long) this.A00);
    }

    public final long A04(long r5) {
        return (((long) this.A00) * r5) / 1000000;
    }

    public final void A05(long r5, long r7) {
        this.A0C.A03();
        if (r5 != 0) goto L9;
        boolean r3 = !this.A0B;
        String[] r2 = A0D;
        if (r2[6].charAt(24) == r2[7].charAt(24)) goto L12;
        String[] r4 = A0D;
        r4[4] = "k4zvnx9t3uHSh6LLctIVLoh0Ftprjk2l";
        r4[5] = "HhnKvAaHZTpmoBA85UMRj52n1m1tHG3b";
        A09(r3);
        return;
    L12:
        throw new RuntimeException();
    L9:
        if (this.A01 == 0) goto L13;
        this.A05 = this.A08.AGX(r7);
        this.A01 = 2;
        return;
    }

    public final void A06(InterfaceC3220Bu r2, C4 r3) {
        this.A06 = r2;
        this.A07 = r3;
        A09(true);
    }

    public void A08(long r1) {
        this.A02 = r1;
    }

    public void A09(boolean r5) {
        if (r5 == false) goto L7;
        this.A09 = new C3236Cn();
        this.A04 = 0;
        this.A01 = 0;
    L5:
        this.A05 = -1;
        this.A02 = 0;
        return;
    L7:
        this.A01 = 1;
        goto L5
    }
}
