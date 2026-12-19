package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X9 implements InterfaceC3244Cy {
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Format A05;
    public C4 A06;
    public String A07;
    public boolean A08;
    public final C3360Hy A09;
    public final C3361Hz A0A;
    public final String A0B;

    static {
        A0C = new String[]{"jvuSXyRxFwWN5M53JxqXTqjBlHPmO5yS", "Nx6fwt5mIYqSRgPxQoB61NXpIqViXreb", "NbRu72XFqCPxMxVeHFzrnyrjREaihhdr", "Z3KBXmMomO9rJfjLZz1JQz2Kw0Fx28Ab", "zLbRIBf4nYWkQfyOEtwQDAQMGMEl8", "zvpubyWaUoinARhzufpjCqD1DbWF7ekR", "kxIGpaDKqbCPDUN5La7nQCmFVSx", "CqFgkkKKOYx1Bj1EdbgCjsaN4ksOOdQn"};
    }

    public X9() {
        this(null);
    }

    public X9(String r3) {
        C3360Hy r0 = new C3360Hy(new byte[org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3]);
        this.A09 = r0;
        this.A0A = new C3361Hz(r0.A00);
        this.A02 = 0;
        this.A0B = r3;
    }

    private void A00() {
        this.A09.A07(0);
        AP r2 = AQ.A09(this.A09);
        if (this.A05 != null) goto L5;
    L14:
        Format r1 = Format.A07(this.A07, r2.A05, null, -1, -1, r2.A00, r2.A03, null, null, 0, this.A0B);
        this.A05 = r1;
        this.A06.A5n(r1);
    L15:
        this.A01 = r2.A01;
        this.A03 = (((long) r2.A02) * 1000000) / ((long) this.A05.A0C);
        return;
    L5:
        if (r2.A00 != this.A05.A05) goto L14;
        int r5 = r2.A03;
        int r4 = this.A05.A0C;
        if (A0C[6].length() != 27) goto L9;
        String[] r3 = A0C;
        r3[2] = "rmTuGOWOeoxLIH1QLptnusvxizN1V0jV";
        r3[5] = "2RMufqWRuZFq3WutxyrHt00cbPeHqbYj";
        if (r5 != r4) goto L14;
        if (r2.A05 == this.A05.A0O) goto L15;
    L9:
        throw new RuntimeException();
    }

    private boolean A01(C3361Hz r6) {
    L2:
        boolean r4 = false;
        if (r6.A04() <= 0) goto L17;
        if (this.A08 == false) goto L7;
        int r1 = r6.A0E();
        if (r1 == 119) goto L12;
        if (r1 != 11) goto L16;
        r4 = true;
    L16:
        this.A08 = r4;
        goto L2
    L12:
        this.A08 = false;
        return true;
    L7:
        if (r6.A0E() != 11) goto L9;
        r4 = true;
    L9:
        this.A08 = r4;
        goto L2
    L17:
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
    public final void A4R(C3361Hz r11) {
    L2:
        int r3 = r11.A04();
        if (A0C[3].charAt(28) != '2') goto L5;
        A0C[6] = "j4ZJ9Sb1FxDogpbJuhr4W7MrwTg";
        if (r3 <= 0) goto L23;
        switch(this.A02) {
            case 0: goto L18;
            case 1: goto L15;
            case 2: goto L11;
            default: goto L2;
        };
    L11:
        int r1 = Math.min(r11.A04(), this.A01 - this.A00);
        this.A06.AFR(r11, r1);
        int bytesToRead = this.A00 + r1;
        this.A00 = bytesToRead;
        int r7 = this.A01;
        if (bytesToRead != r7) goto L2;
        this.A06.AFS(this.A04, 1, r7, 0, null);
        this.A04 += this.A03;
        this.A02 = 0;
        goto L2
    L15:
        if (A02(r11, this.A0A.A00, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == false) goto L2;
        A00();
        this.A0A.A0Y(0);
        this.A06.AFR(this.A0A, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        this.A02 = 2;
        goto L2
    L18:
        if (A01(r11) == false) goto L2;
        this.A02 = 1;
        this.A0A.A00[0] = 11;
        byte[] r4 = this.A0A.A00;
        String[] r2 = A0C;
        if (r2[0].charAt(28) != r2[7].charAt(28)) goto L21;
        A0C[4] = "thGmrgzi8Rkjtt3yqKW2WPJBde0Fj";
        r4[1] = 119;
        this.A00 = 2;
        goto L2
    L21:
        r4[1] = 119;
        this.A00 = 2;
        goto L2
    L23:
        return;
    L5:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A07 = r4.A04();
        this.A06 = r3.AGi(r4.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A04 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
