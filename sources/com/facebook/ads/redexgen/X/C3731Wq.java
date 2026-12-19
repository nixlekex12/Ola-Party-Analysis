package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3731Wq implements D6 {
    public static String[] A02;
    public final C3360Hy A00;
    public final /* synthetic */ C3729Wo A01;

    static {
        A02 = new String[]{"KDcVXuz53RpoF9UEOZ96l2VZuhVX9ip0", "CKRJ1Pqx0SMvAzHTc14bPVY1Im6KLWKe", "CZRg2SIX1VWZgfyXTOdEl1", "FcRR7mDk42dnDG0ym1pZJ2", "QPo", "3iSkzhZlTwG2jcdx249ci8whKDsXKTKF", "nuc6nRuUqT3GqwIih", "HhkYvD09GQfRAuSaGWngxJEfFHmtitdD"};
    }

    public C3731Wq(C3729Wo r3) {
        this.A01 = r3;
        this.A00 = new C3360Hy(new byte[4]);
    }

    @Override // com.facebook.ads.redexgen.X.D6
    public final void A4R(C3361Hz r8) {
        int tableId = r8.A0E();
        if (tableId == 0) goto L5;
        return;
    L5:
        r8.A0Z(7);
        int r6 = r8.A04() / 4;
        int programNumber = 0;
    L6:
        if (programNumber >= r6) goto L12;
        r8.A0a(this.A00, 4);
        int r2 = this.A00.A04(16);
        this.A00.A08(3);
        if (r2 != 0) goto L11;
        this.A00.A08(13);
    L10:
        programNumber = programNumber + 1;
        goto L6
    L11:
        int i = this.A00.A04(13);
        C3729Wo.A07(this.A01).put(i, new C3734Wt(new C3730Wp(this.A01, i)));
        C3729Wo.A01(this.A01);
        goto L10
    L12:
        int r3 = C3729Wo.A02(this.A01);
        int programCount = A02[4].length();
        if (programCount == 11) goto L19;
        String[] r4 = A02;
        r4[3] = "4awIAPS5zJKVkKN48BLjJX";
        r4[2] = "yyhTqQNSKamLuuIUjTGErW";
        if (r3 == 2) goto L23;
        C3729Wo.A07(this.A01).remove(0);
        return;
    L23:
        return;
    L19:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.D6
    public final void A8q(IB r1, InterfaceC3220Bu r2, DC r3) {
    }
}
