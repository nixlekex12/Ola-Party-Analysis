package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.InterstitialAd;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3847aV extends AbstractC29450q {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3845aT A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{99, 114, 107, 29, 17, 16, 10, 12, 17, 18, 18, 27, 12, 94, 23, 13, 94, 16, 11, 18, 18};
    }

    static {
        A02 = new String[]{"", "lR4UvBki6PSdVcLREjEHAbqRd1OmLUQf", "DjKPGQUWmMf7x", "ODfaPUPPzX7KhktdCz15RADFZIjUcUTH", "SOtQhTlfKwNvvZXzwoqU2I3z2iEV30z7", "BHtVd6ktyCMEATMZK8J5wjGrCvXYI9tG", "P8UTzFKpwpJ94", "IxNcf87J3g"};
        A01();
    }

    public C3847aV(C3845aT r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A02() {
        if (C3845aT.A01(this.A00) != null) goto L6;
        C3845aT.A0C(this.A00, false);
        C3845aT.A03(this.A00).onInterstitialActivityDestroyed();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A04() {
        if (C3845aT.A01(this.A00) != null) goto L11;
        C3845aT.A0C(this.A00, false);
        if (C3845aT.A06(this.A00) != null) goto L7;
    L9:
        C3845aT.A03(this.A00).onInterstitialDismissed(C3845aT.A08(this.A00).A01());
        return;
    L7:
        if (C3369Ih.A1j(this.A00.A06) == false) goto L9;
        C3845aT.A06(this.A00).A0P(new C3848aW(this));
        C3845aT.A06(this.A00).A0K();
        C3845aT.A07(this.A00, null);
        goto L9
    L11:
        C3845aT.A01(this.A00).show();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A05() {
        C3845aT.A03(this.A00).onInterstitialDisplayed(C3845aT.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A06() {
        C3845aT.A03(this.A00).onRewardedAdServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A07() {
        C3845aT.A03(this.A00).onRewardedAdServerSucceeded();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A08() {
        C3845aT.A03(this.A00).onRewardedAdCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0C() {
        this.A00.A06.A0E().A2j();
        C3845aT.A03(this.A00).onAdClicked(C3845aT.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0D() {
        C3845aT.A03(this.A00).onLoggingImpression(C3845aT.A08(this.A00).A01());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0E(View r1) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0F(InterfaceC29440p r8) {
        if (C3845aT.A06(this.A00) != null) goto L6;
        AnonymousClass89 r5 = this.A00.A06.A07();
        int r4 = C8A.A0N;
        C8B r3 = new C8B(A00(3, 18, 0));
        r5.A9a(A00(0, 3, 124), r4, r3);
        return;
    L6:
        C3845aT.A0B(this.A00, true);
        C3845aT r1 = this.A00;
        C3845aT.A05(r1, C3845aT.A06(r1).A0G());
        boolean r6 = C3845aT.A04(this.A00) instanceof AbstractC3883b5;
        String[] r2 = A02;
        String r7 = r2[6];
        String r0 = r2[2];
        if (r7.length() != r0.length()) goto L9;
        String[] r9 = A02;
        r9[1] = "VeASnUkJuhfeOmGjJqk9CbDFf3FFhRFx";
        r9[5] = "TZLIDWk0RuIbUDThQePy8NEYvQ7OtG1H";
        if (r6 == false) goto L27;
        final AbstractC3883b5 r10 = (AbstractC3883b5) C3845aT.A04(this.A00);
        int r11 = r10.A0v();
        String[] r12 = A02;
        String r13 = r12[0];
        String r14 = r12[3];
        if (r13.length() == r14.length()) goto L25;
        String[] r15 = A02;
        r15[6] = "g2LThTD3HDKTh";
        r15[2] = "DwNNkt8z8VoEk";
        if (r11 <= 0) goto L20;
    L16:
        C3432Kz r16 = new C3432Kz();
        if (r16.A09(this.A00.A06, C3845aT.A08(this.A00).A08(), r10.A0v()) == false) goto L24;
        r16.A08(this.A00.A06, true);
        C3845aT r17 = this.A00;
        C3845aT.A02(r17, r16.A06(r17.A06, C3845aT.A08(this.A00).A0A(), C3845aT.A08(this.A00).A08()));
        goto L20
    L24:
        r16.A08(this.A00.A06, false);
    L20:
        if (C3845aT.A01(this.A00) == null) goto L23;
        r10.A17(true);
        InterstitialAd.InterstitialLoadAdConfig loadAdConfig = C3845aT.A01(this.A00).buildLoadAdConfig().withAdListener(new AnonymousClass24(this, r10)).withCacheFlags(C3845aT.A08(this.A00).A0B()).withRewardData(C3845aT.A08(this.A00).A03()).build();
        C3845aT.A01(this.A00).loadAd(loadAdConfig);
        return;
    L23:
        C3845aT.A03(this.A00).onAdLoaded(C3845aT.A08(this.A00).A01());
        return;
    L25:
        if (r11 <= 0) goto L20;
    L27:
        C3845aT.A03(this.A00).onAdLoaded(C3845aT.A08(this.A00).A01());
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0G(C3386Jb r6) {
        this.A00.A06.A0E().A2m(C3438Lf.A01(C3845aT.A00(this.A00)), r6.A03().getErrorCode(), r6.A04());
        C3845aT.A03(this.A00).onError(C3845aT.A08(this.A00).A01(), L1.A00(r6));
    }
}
