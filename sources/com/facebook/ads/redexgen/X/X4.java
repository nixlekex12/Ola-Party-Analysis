package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X4 implements InterfaceC3244Cy {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Format A06;
    public C4 A07;
    public String A08;
    public final C3361Hz A09;
    public final String A0A;

    public X4(String r3) {
        this.A09 = new C3361Hz(new byte[18]);
        this.A02 = 0;
        this.A0A = r3;
    }

    private void A00() {
        byte[] r3 = this.A09.A00;
        if (this.A06 != null) goto L5;
        Format r1 = B1.A03(r3, this.A08, this.A0A, null);
        this.A06 = r1;
        this.A07.A5n(r1);
    L5:
        this.A01 = B1.A01(r3);
        this.A04 = (int) ((((long) B1.A02(r3)) * 1000000) / ((long) this.A06.A0C));
    }

    private boolean A01(C3361Hz r6) {
    L3:
        if (r6.A04() <= 0) goto L8;
        int r1 = this.A03 << 8;
        this.A03 = r1;
        int r2 = r1 | r6.A0E();
        this.A03 = r2;
        if (B1.A07(r2) == false) goto L3;
        this.A09.A00[0] = (byte) ((this.A03 >> 24) & 255);
        this.A09.A00[1] = (byte) ((this.A03 >> 16) & 255);
        this.A09.A00[2] = (byte) ((this.A03 >> 8) & 255);
        this.A09.A00[3] = (byte) (this.A03 & 255);
        this.A00 = 4;
        this.A03 = 0;
        return true;
    L8:
        return false;
    }

    private boolean A02(C3361Hz r3, byte[] r4, int r5) {
        int r1 = Math.min(r3.A04(), r5 - this.A00);
        int bytesToRead = this.A00;
        r3.A0c(r4, bytesToRead, r1);
        int bytesToRead2 = this.A00;
        int bytesToRead3 = bytesToRead2 + r1;
        this.A00 = bytesToRead3;
        if (bytesToRead3 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r10) {
    L3:
        if (r10.A04() <= 0) goto L16;
        switch(this.A02) {
            case 0: goto L14;
            case 1: goto L11;
            case 2: goto L7;
            default: goto L3;
        };
    L7:
        int r2 = Math.min(r10.A04(), this.A01 - this.A00);
        this.A07.AFR(r10, r2);
        int bytesToRead = this.A00 + r2;
        this.A00 = bytesToRead;
        int r6 = this.A01;
        if (bytesToRead != r6) goto L3;
        this.A07.AFS(this.A05, 1, r6, 0, null);
        this.A05 += this.A04;
        this.A02 = 0;
        goto L3
    L11:
        if (A02(r10, this.A09.A00, 18) == false) goto L3;
        A00();
        this.A09.A0Y(0);
        this.A07.AFR(this.A09, 18);
        this.A02 = 2;
        goto L3
    L14:
        if (A01(r10) == false) goto L3;
        this.A02 = 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A08 = r4.A04();
        this.A07 = r3.AGi(r4.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A05 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }
}
