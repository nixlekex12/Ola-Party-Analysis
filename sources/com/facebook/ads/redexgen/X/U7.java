package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U7 implements InterfaceC3475Mq {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ AbstractC3473Mo A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 111);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-29, -17, -19, -82, -26, -31, -29, -27, -30, -17, -17, -21, -82, -31, -28, -13, -82, -31, -28, -14, -27, -16, -17, -14, -12, -23, -18, -25, -82, -58, -55, -50, -55, -45, -56, -33, -63, -60, -33, -46, -59, -48, -49, -46, -44, -55, -50, -57, -33, -58, -52, -49, -41};
        String[] r2 = A02;
        String r1 = r2[4];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L7;
        A02[7] = "41BFLxMtpa8zSeOoPh8lyezFWRN0z1Os";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"nV", "0i4Wqrqqd8V", "SjjlSsHq4luZ", "UY2G1G5tdkkQRCLDawUW8PMELrtkam", "x8YzSsjyce", "sMLSYBAewXVAxhh2DbXf8YHA5QSbjC", "Z41BjwW", "WlPnbv1jMaDivlCQdRIz8mOz1GWjjHLQ"};
        A01();
    }

    public U7(AbstractC3473Mo r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void A4L() {
        if (AbstractC3473Mo.A08(this.A00) == null) goto L6;
        AbstractC3473Mo.A08(this.A00).A43(A00(0, 53, 17));
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void A4M() {
        this.A00.A0M();
        if (AbstractC3473Mo.A09(this.A00) == null) goto L5;
        AbstractC3473Mo.A09(this.A00).ACu(true);
    L5:
        AbstractC3473Mo.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void A8P() {
        if (AbstractC3473Mo.A06(this.A00) != null) goto L6;
        A4M();
        return;
    L6:
        AbstractC3473Mo.A01(this.A00);
        if (AbstractC3473Mo.A06(this.A00).A02() != null) goto L12;
        AbstractC3473Mo r3 = this.A00;
        if (A02[6].length() != 7) goto L11;
        A02[7] = "M7aB9yPR9altU9X1FYnvgfaKEANBwcUB";
        AbstractC3473Mo.A0G(r3);
    L15:
        if (Build.VERSION.SDK_INT >= 16) goto L17;
        return;
    L17:
        if (C3369Ih.A23(AbstractC3473Mo.A07(this.A00)) == false) goto L21;
        this.A00.performAccessibilityAction(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, null);
        return;
    L21:
        return;
    L11:
        throw new RuntimeException();
    L12:
        AbstractC3473Mo r1 = this.A00;
        AbstractC3473Mo.A0H(r1, AbstractC3473Mo.A06(r1).A02());
        goto L15
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void A9N() {
        if (TextUtils.isEmpty(AbstractC3473Mo.A02(this.A00).A0I()) == true) goto L5;
        C3428Kv.A0M(new C3428Kv(), AbstractC3473Mo.A07(this.A00), AbstractC3431Ky.A00(AbstractC3473Mo.A02(this.A00).A0I()), AbstractC3473Mo.A0A(this.A00));
    L5:
        AbstractC3473Mo.A05(this.A00).A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void A9O() {
        this.A00.A0M();
        if (AbstractC3473Mo.A09(this.A00) == null) goto L6;
        AbstractC3473Mo.A09(this.A00).ACu(true);
    L6:
        if (TextUtils.isEmpty(AbstractC3473Mo.A02(this.A00).A0C()) == true) goto L8;
        C3428Kv.A0M(new C3428Kv(), AbstractC3473Mo.A07(this.A00), AbstractC3431Ky.A00(AbstractC3473Mo.A02(this.A00).A0C()), AbstractC3473Mo.A0A(this.A00));
    L8:
        AbstractC3473Mo.A05(this.A00).A06();
        AbstractC3473Mo.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void ACI(C2U r3) {
        AbstractC3473Mo.A00(this.A00);
        AbstractC3473Mo.A04(this.A00, r3);
        if (AbstractC3473Mo.A03(this.A00) != C2U.A03) goto L7;
        C2W r1 = AbstractC3473Mo.A02(this.A00).A0A();
    L5:
        AbstractC3473Mo.A0H(this.A00, r1);
        return;
    L7:
        r1 = AbstractC3473Mo.A02(this.A00).A0B();
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3475Mq
    public final void ACS(C2W r3) {
        AbstractC3473Mo.A00(this.A00);
        AbstractC3473Mo.A05(this.A00).A07(r3.A01());
        if (r3.A05().isEmpty() == false) goto L6;
        AbstractC3473Mo.A0I(this.A00, r3);
        return;
    L6:
        AbstractC3473Mo.A0H(this.A00, r3);
    }
}
