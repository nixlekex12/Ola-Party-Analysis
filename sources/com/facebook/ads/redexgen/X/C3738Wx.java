package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3738Wx implements InterfaceC3244Cy {
    public static String[] A0C;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public C4 A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final By A09;
    public final C3361Hz A0A;
    public final String A0B;

    static {
        A0C = new String[]{"M8nxhoQeDkjHEk3tjnypaUsJeky9pUPe", "22wDV1USJ2tZABUEWkFG7fElxPqoDepQ", "WSXmuBny7XXEQ4s813c9BSbsqOjqSskJ", "KVrLQEQFGtTXAXMopyF5dj", "jUO9kFQXOuNF5MkzWpfFf35Wzr3tp3jj", "UgJN", "fATsZHYNQKGGAXuN", "X77CUtb4yEwh8nH4MH"};
    }

    public C3738Wx() {
        this(null);
    }

    public C3738Wx(String r4) {
        this.A02 = 0;
        C3361Hz r0 = new C3361Hz(4);
        this.A0A = r0;
        r0.A00[0] = -1;
        this.A09 = new By();
        this.A0B = r4;
    }

    private void A00(C3361Hz r9) {
        byte[] r6 = r9.A00;
        int r5 = r9.A06();
        int r7 = r9.A07();
    L3:
        if (r5 >= r7) goto L19;
        int startOffset = r6[r5];
        if ((startOffset & 255) != 255) goto L18;
        boolean r2 = true;
    L8:
        if (this.A08 == false) goto L17;
        int startOffset2 = r6[r5];
        if ((startOffset2 & 224) != 224) goto L17;
        boolean r0 = true;
    L12:
        this.A08 = r2;
        if (r0 == true) goto L14;
        r5 = r5 + 1;
        goto L3
    L14:
        r9.A0Y(r5 + 1);
        this.A08 = false;
        this.A0A.A00[1] = r6[r5];
        this.A00 = 2;
        this.A02 = 1;
        return;
    L17:
        r0 = false;
        goto L12
    L18:
        r2 = false;
        goto L8
    L19:
        r9.A0Y(r7);
    }

    private void A01(C3361Hz r11) {
        int r1 = Math.min(r11.A04(), this.A01 - this.A00);
        this.A05.AFR(r11, r1);
        int bytesToRead = this.A00 + r1;
        this.A00 = bytesToRead;
        int r7 = this.A01;
        if (bytesToRead >= r7) goto L5;
        return;
    L5:
        C4 r3 = this.A05;
        if (A0C[2].charAt(7) == 'H') goto L10;
        String[] r2 = A0C;
        r2[4] = "Ix3a1KSHqy7cK1t6WtGmlZzK6PY1tVDv";
        r2[1] = "TW6fubs4zpuEa3cAWqrpZRXJHWdUZhrV";
        r3.AFS(this.A04, 1, r7, 0, null);
        this.A04 += this.A03;
        this.A00 = 0;
        this.A02 = 0;
        return;
    L10:
        throw new RuntimeException();
    }

    private void A02(C3361Hz r17) {
        int r4 = Math.min(r17.A04(), 4 - this.A00);
        r17.A0c(this.A0A.A00, this.A00, r4);
        int r0 = this.A00 + r4;
        this.A00 = r0;
        if (r0 >= 4) goto L5;
        return;
    L5:
        this.A0A.A0Y(0);
        if (By.A04(this.A0A.A08(), this.A09) == true) goto L9;
        this.A00 = 0;
        this.A02 = 1;
        return;
    L9:
        this.A01 = this.A09.A02;
        if (this.A07 == true) goto L12;
        this.A03 = (((long) this.A09.A04) * 1000000) / ((long) this.A09.A03);
        Format r5 = Format.A07(this.A06, this.A09.A06, null, -1, 4096, this.A09.A01, this.A09.A03, null, null, 0, this.A0B);
        this.A05.A5n(r5);
        this.A07 = true;
    L12:
        this.A0A.A0Y(0);
        this.A05.AFR(this.A0A, 4);
        this.A02 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r2) {
    L3:
        if (r2.A04() <= 0) goto L10;
        switch(this.A02) {
            case 0: goto L9;
            case 1: goto L8;
            case 2: goto L7;
            default: goto L3;
        };
    L7:
        A01(r2);
        goto L3
    L8:
        A02(r2);
        goto L3
    L9:
        A00(r2);
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A06 = r4.A04();
        this.A05 = r3.AGi(r4.A03(), 1);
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
