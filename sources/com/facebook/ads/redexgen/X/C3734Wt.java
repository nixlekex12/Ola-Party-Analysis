package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3734Wt implements DD {
    public static String[] A06;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final D6 A04;
    public final C3361Hz A05;

    static {
        A06 = new String[]{"f3ASEvE0MACuH7PXtcW6SQzpVLuDWBs6", "UAkl7YLcJ73MhJIfOQ7gtBxP58V39hXf", "sKTt9gGYn0qCOxzPnchEZBW", "TIj2tKxLfGdHgu1Q1GnzrxOOh9OPKkUY", "NlS114awdnJt6ePSWIiXVyR", "Ttbg6FQm3oQML", "hnRFaN1D1NI4WPLkXSYbmAvKq8H9o2zk", "6DjXFLFEMVHWeegs6rtlgiLmiwpKRWRw"};
    }

    public C3734Wt(D6 r3) {
        this.A04 = r3;
        this.A05 = new C3361Hz(32);
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void A4S(C3361Hz r7, boolean r8) {
        int r4 = -1;
        if (r8 == false) goto L10;
        int r3 = r7.A0E();
        int r5 = r7.A06();
        String[] r2 = A06;
        String r1 = r2[4];
        String r0 = r2[2];
        int payloadStartOffset = r1.length();
        if (payloadStartOffset != r0.length()) goto L7;
        A06[5] = "fX8Qw0M3arh1i";
        r4 = r5 + r3;
        goto L10
    L7:
        throw new RuntimeException();
    L10:
        if (this.A03 == false) goto L15;
        if (r8 == true) goto L13;
        return;
    L13:
        this.A03 = false;
        r7.A0Y(r4);
        this.A00 = 0;
    L15:
        if (r7.A04() <= 0) goto L42;
        int payloadStartPosition = this.A00;
        boolean r6 = true;
        if (payloadStartPosition < 3) goto L18;
        int r9 = r7.A04();
        int headerBytesToRead = this.A01;
        int r10 = Math.min(r9, headerBytesToRead - this.A00);
        r7.A0c(this.A05.A00, this.A00, r10);
        int payloadStartPosition2 = this.A00 + r10;
        this.A00 = payloadStartPosition2;
        int bodyBytesToRead = this.A01;
        if (payloadStartPosition2 != bodyBytesToRead) goto L15;
        if (this.A02 == true) goto L36;
        this.A05.A0W(bodyBytesToRead);
    L41:
        this.A04.A4R(this.A05);
        this.A00 = 0;
        goto L15
    L36:
        if (IF.A09(this.A05.A00, 0, this.A01, -1) != 0) goto L37;
        this.A05.A0W(this.A01 - 4);
        goto L41
    L37:
        this.A03 = true;
        return;
    L18:
        if (payloadStartPosition != 0) goto L23;
        int tableId = r7.A0E();
        r7.A0Y(r7.A06() - 1);
        if (tableId != 255) goto L23;
        this.A03 = true;
        return;
    L23:
        int tableId2 = r7.A04();
        int r11 = Math.min(tableId2, 3 - this.A00);
        r7.A0c(this.A05.A00, this.A00, r11);
        int payloadStartPosition3 = this.A00 + r11;
        this.A00 = payloadStartPosition3;
        if (payloadStartPosition3 != 3) goto L15;
        this.A05.A0W(3);
        this.A05.A0Z(1);
        int r12 = this.A05.A0E();
        int headerBytesToRead2 = this.A05.A0E();
        if ((r12 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L30;
    L27:
        this.A02 = r6;
        this.A01 = (((r12 & 15) << 8) | headerBytesToRead2) + 3;
        int headerBytesToRead3 = this.A05.A05();
        if (headerBytesToRead3 >= this.A01) goto L15;
        byte[] r13 = this.A05.A00;
        C3361Hz r14 = this.A05;
        int headerBytesToRead4 = this.A01;
        r14.A0W(Math.min(4098, Math.max(headerBytesToRead4, r13.length * 2)));
        System.arraycopy(r13, 0, this.A05.A00, 0, 3);
        goto L15
    L30:
        r6 = false;
        goto L27
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void A8q(IB r2, InterfaceC3220Bu r3, DC r4) {
        this.A04.A8q(r2, r3, r4);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.X.DD
    public final void AFg() {
        this.A03 = true;
    }
}
