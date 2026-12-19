package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D5 {
    public int A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final InterfaceC3244Cy A05;
    public final C3360Hy A06;
    public final IB A07;

    public D5(InterfaceC3244Cy r3, IB r4) {
        this.A05 = r3;
        this.A07 = r4;
        this.A06 = new C3360Hy(new byte[64]);
    }

    private void A00() {
        this.A06.A08(8);
        this.A03 = this.A06.A0F();
        this.A02 = this.A06.A0F();
        this.A06.A08(6);
        this.A00 = this.A06.A04(8);
    }

    private void A01() {
        this.A01 = 0;
        if (this.A03 == false) goto L11;
        this.A06.A08(4);
        long r1 = ((long) this.A06.A04(3)) << 30;
        this.A06.A08(1);
        long pts = this.A06.A04(15) << 15;
        long r2 = r1 | pts;
        this.A06.A08(1);
        long pts2 = this.A06.A04(15);
        long r3 = r2 | pts2;
        this.A06.A08(1);
        if (this.A04 == false) goto L7;
    L9:
        this.A01 = this.A07.A07(r3);
        return;
    L7:
        if (this.A02 == false) goto L9;
        this.A06.A08(4);
        long pts3 = this.A06.A04(3);
        this.A06.A08(1);
        long pts4 = (pts3 << 30) | ((long) (this.A06.A04(15) << 15));
        this.A06.A08(1);
        long pts5 = pts4 | ((long) this.A06.A04(15));
        this.A06.A08(1);
        this.A07.A07(pts5);
        this.A04 = true;
        goto L9
    }

    public final void A02() {
        this.A04 = false;
        this.A05.AFg();
    }

    public final void A03(C3361Hz r5) throws C31699v {
        r5.A0c(this.A06.A00, 0, 3);
        this.A06.A07(0);
        A00();
        r5.A0c(this.A06.A00, 0, this.A00);
        this.A06.A07(0);
        A01();
        this.A05.ADt(this.A01, true);
        this.A05.A4R(r5);
        this.A05.ADs();
    }
}
