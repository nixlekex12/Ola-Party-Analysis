package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class L9 {
    public static String[] A07;
    public float A00;
    public float A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public final Handler A05;
    public final L8 A06;

    static {
        A07 = new String[]{"AKWVUs1l0Ice5I6VX", "CXPBWDMo1Zqj2yCW5W30Ut48PEWYgYey", "QYYsUNIn7qky9LY", "uhDWqwwqE26XK4rQkizWNR4dlHqM4UZ3", "ZNpftHLPxc7R9PnANzOwdg7R2ap4pSI6", "3ke", "xa09Mpjas6OdUQMP5Qo7kdS83JfCqy78", "u6CBuCaaqyjpN4LkQhRqLLvzhKEDnG9S"};
    }

    public L9(int r1, float r2, long r3, Handler r5, L8 r6) {
        this(r1, r6, r5);
        this.A02 = r3;
        this.A01 = r2;
    }

    public L9(int r2, L8 r3) {
        this(r2, r3, new Handler());
    }

    public L9(int r3, L8 r4, Handler r5) {
        this.A04 = false;
        this.A00 = r3;
        this.A06 = r4;
        this.A05 = r5;
        this.A02 = 250;
        this.A01 = 0.25f;
    }

    public static /* synthetic */ long A00(L9 r1) {
        return r1.A02;
    }

    public static /* synthetic */ Handler A01(L9 r0) {
        return r0.A05;
    }

    private void A02() {
        float r1 = this.A00 - this.A01;
        this.A00 = r1;
        this.A06.ACm(r1);
        if (this.A00 > 0.0f) goto L12;
        boolean r3 = this.A03;
        if (A07[4].charAt(25) == 'L') goto L11;
        A07[6] = "KuCOx1ArmKJG2Js90Y8iwcXaowa3uSzZ";
        if (r3 == true) goto L13;
        this.A03 = true;
        this.A06.ABA();
        this.A04 = false;
        return;
    L13:
        return;
    L11:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A03(L9 r0) {
        r0.A02();
    }

    public final boolean A04() {
        if (this.A00 > 0.0f) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A05() {
        return this.A04;
    }

    public final boolean A06() {
        if (A05() == true) goto L5;
        return false;
    L5:
        this.A04 = false;
        return true;
    }

    public final boolean A07() {
        if (A04() == false) goto L8;
        if (this.A03 == true) goto L8;
        this.A03 = true;
        this.A06.ABA();
    L8:
        if (A04() == true) goto L12;
        if (A05() == true) goto L12;
        this.A04 = true;
        this.A06.ACm(this.A00);
        this.A05.postDelayed(new C3676Uj(this), this.A02);
        return true;
    L12:
        if (A07[4].charAt(25) == 'L') goto L16;
        String[] r2 = A07;
        r2[3] = "u6tCNg8GXSpiTqjQspDcQdpU9nt4kRaX";
        r2[7] = "uRN5Zlx2bfjM01c7Y9BPyYrHFfBp2TpI";
        return false;
    L16:
        throw new RuntimeException();
    }
}
