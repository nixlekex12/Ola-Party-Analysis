package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CV {
    public static String[] A0A;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public CP A04;
    public C3227Ce A05;
    public final C4 A06;
    public final C3229Cg A07;
    public final C3361Hz A08;
    public final C3361Hz A09;

    static {
        A0A = new String[]{"VV6EzFzDFGyxh7278LhkWh1nAnO", "a", "RIeoUtwh2k0Lp", "KiUc8yTTjWF6Y9v", "6tIA8m5WM2YSgVpCAFtgKZOFEkm", "A00z45", "ej2X1eDppCFfwh6aI5B812e88v7VHLnd", "obdd9bh"};
    }

    public CV(C4 r3) {
        this.A06 = r3;
        this.A07 = new C3229Cg();
        this.A09 = new C3361Hz(1);
        this.A08 = new C3361Hz();
    }

    private C3228Cf A00() {
        int r1 = this.A07.A07.A02;
        if (this.A07.A08 == null) goto L11;
        C3229Cg r3 = this.A07;
        if (A0A[2].length() == 16) goto L10;
        A0A[2] = "yH";
        return r3.A08;
    L10:
        throw new RuntimeException();
    L11:
        return this.A05.A00(r1);
    }

    private void A01() {
        if (this.A07.A0A == true) goto L5;
        return;
    L5:
        C3361Hz r2 = this.A07.A09;
        C3228Cf encryptionBox = A00();
        if (encryptionBox.A00 == 0) goto L9;
        r2.A0Z(encryptionBox.A00);
    L9:
        if (this.A07.A0H[this.A01] == false) goto L12;
        r2.A0Z(r2.A0I() * 6);
        return;
    }

    public static /* synthetic */ void A02(CV r0) {
        r0.A01();
    }

    public final int A03() {
        if (this.A07.A0A == true) goto L5;
        return 0;
    L5:
        C3228Cf r3 = A00();
        if (A0A[5].length() != 6) goto L8;
        A0A[1] = "c";
        if (r3.A00 == 0) goto L20;
        C3361Hz r0 = this.A07.A09;
        int vectorSize = r3.A00;
    L12:
        boolean r5 = this.A07.A0H[this.A01];
        byte[] r2 = this.A09.A00;
        if (r5 == false) goto L19;
        int r1 = org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3;
    L15:
        r2[0] = (byte) (r1 | vectorSize);
        this.A09.A0Y(0);
        C4 r4 = this.A06;
        C3361Hz initializationVectorData = this.A09;
        r4.AFR(initializationVectorData, 1);
        this.A06.AFR(r0, vectorSize);
        if (r5 == false) goto L18;
        C3361Hz r6 = this.A07.A09;
        int r7 = r6.A0I();
        r6.A0Z(-2);
        int r8 = (r7 * 6) + 2;
        this.A06.AFR(r6, r8);
        return (vectorSize + 1) + r8;
    L18:
        return vectorSize + 1;
    L19:
        r1 = 0;
        goto L15
    L20:
        byte[] initVectorData = r3.A04;
        this.A08.A0b(initVectorData, initVectorData.length);
        r0 = this.A08;
        vectorSize = initVectorData.length;
        goto L12
    L8:
        throw new RuntimeException();
    }

    public final void A04() {
        this.A07.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A05(long r7) {
        long r4 = C9W.A01(r7);
        int r3 = this.A01;
    L4:
        if (r3 >= this.A07.A00) goto L11;
        if (this.A07.A00(r3) >= r4) goto L16;
        if (this.A07.A0I[r3] == false) goto L10;
        this.A03 = r3;
    L10:
        r3 = r3 + 1;
        goto L4
    L16:
        return;
    }

    public final void A06(DrmInitData r5) {
        C3228Cf encryptionBox = this.A05.A00(this.A07.A07.A02);
        if (encryptionBox == null) goto L7;
        String r3 = encryptionBox.A02;
    L5:
        this.A06.A5n(this.A05.A07.A0I(r5.A02(r3)));
        return;
    L7:
        r3 = null;
        goto L5
    }

    public final void A07(C3227Ce r3, CP r4) {
        this.A05 = (C3227Ce) AbstractC3336Ha.A01(r3);
        this.A04 = (CP) AbstractC3336Ha.A01(r4);
        this.A06.A5n(r3.A07);
        A04();
    }

    public final boolean A08() {
        this.A01++;
        int r2 = this.A00 + 1;
        this.A00 = r2;
        int[] r0 = this.A07.A0E;
        int r1 = this.A02;
        if (r2 != r0[r1]) goto L6;
        this.A02 = r1 + 1;
        this.A00 = 0;
        return false;
    L6:
        return true;
    }
}
