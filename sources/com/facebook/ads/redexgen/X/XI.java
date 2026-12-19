package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XI implements InterfaceC3234Cl, C1 {
    public static String[] A05;
    public long A00;
    public long A01;
    public long[] A02;
    public long[] A03;
    public final /* synthetic */ XH A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C1
    public final C0 A7t(long r11) {
        long r1 = this.A04.A04(r11);
        int r7 = IF.A0B(this.A02, r1, true, true);
        long r2 = this.A04.A03(this.A02[r7]);
        C2 r6 = new C2(r2, this.A00 + this.A03[r7]);
        if (r2 >= r11) goto L7;
        long[] r3 = this.A02;
        if (r7 == (r3.length - 1)) goto L7;
        return new C0(r6, new C2(this.A04.A03(r3[r7 + 1]), this.A00 + this.A03[r7 + 1]));
    L7:
        return new C0(r6);
    }

    static {
        A05 = new String[]{"RxrevBHwZunvWtoC5v6V", "BM7NoIYIDKALVkWYBFUm4mgKfD4surZT", "wT545zonAETVeqcNIpSLQKDSBA4psZtT", "O6YerNOVuBIV8g4cn8DH", "f7xxxnJira03VIlY2bxNtwSQeXyrwxct", "8kRv9b0m26r6Uh6XKMOB9WasCMU5o07v", "0W8GSaK37PxtOyOV4bIEUVoiYe2UqjRN", "TYUMHNguvpgJeUJ5Wme9D9z4"};
    }

    public XI(XH r3) {
        this.A04 = r3;
        this.A00 = -1;
        this.A01 = -1;
    }

    public final void A00(long r1) {
        this.A00 = r1;
    }

    public final void A01(C3361Hz r6) {
        r6.A0Z(1);
        int length = r6.A0G();
        int r4 = length / 18;
        this.A02 = new long[r4];
        this.A03 = new long[r4];
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L5;
        this.A02[r3] = r6.A0L();
        this.A03[r3] = r6.A0L();
        r6.A0Z(2);
        r3 = r3 + 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final C1 A4m() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final long A6r() {
        return XH.A01(this.A04).A01();
    }

    @Override // com.facebook.ads.redexgen.X.C1
    public final boolean A9I() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final long AEI(InterfaceC3219Bt r9) throws IOException, InterruptedException {
        long r6 = this.A01;
        if (r6 < 0) goto L10;
        long r2 = -(r6 + 2);
        this.A01 = -1;
        if (A05[5].charAt(9) != '6') goto L7;
        String[] r4 = A05;
        r4[0] = "MeEp95NFLxRX8bxkfA2m";
        r4[3] = "RwTpOb1Sie1PnKrI5U9E";
        return r2;
    L7:
        throw new RuntimeException();
    L10:
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3234Cl
    public final long AGX(long r5) {
        long r2 = this.A04.A04(r5);
        int r1 = IF.A0B(this.A02, r2, true, true);
        long granule = this.A02[r1];
        this.A01 = granule;
        return r2;
    }
}
