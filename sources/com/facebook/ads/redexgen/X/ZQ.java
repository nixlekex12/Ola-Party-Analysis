package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZQ extends AbstractC29450q {
    public static byte[] A03;
    public View A00;
    public final C5P A01;
    public final EQ A02;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 53);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, -58, 22, 24, 11, 25, 11, 20, 26, -58, 20, 27, 18, 18, -58, 7, 10, -4, 15, 11, 29};
    }

    public ZQ(C5P r2) {
        this.A02 = r2.A09();
        this.A01 = r2;
    }

    public static /* synthetic */ View A00(ZQ r0) {
        return r0.A00;
    }

    public static /* synthetic */ C5P A01(ZQ r0) {
        return r0.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0C() {
        this.A02.A0P().A3o();
        KK.A00(new ZS(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0D() {
        this.A02.A0P().A3r();
        KK.A00(new ZR(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0E(View r4) {
        if (r4 == null) goto L24;
        this.A02.A0P().A3q();
        this.A00 = r4;
        this.A01.A07().removeAllViews();
        this.A01.A07().addView(this.A00);
        if ((this.A00 instanceof C3659Ts) == false) goto L6;
        AbstractC3392Ji.A01(this.A01.A05(), this.A00, this.A01.A0A());
    L6:
        FR controller = this.A01.A08();
        if (controller == null) goto L9;
        controller.A0I();
    L9:
        KK.A00(new ZT(this));
        C5P r2 = this.A01;
        r2.A0B(r2.A07(), this.A00);
        if (Build.VERSION.SDK_INT >= 18) goto L12;
        return;
    L12:
        if (C3369Ih.A11(this.A01.A07().getContext()) == false) goto L26;
        final C3491Ng r3 = new C3491Ng();
        this.A01.A0D(r3);
        r3.A0C(this.A01.getPlacementId());
        r3.A0B(this.A01.A07().getContext().getPackageName());
        if (this.A01.A08() != null) goto L16;
    L18:
        View r1 = this.A00;
        if ((r1 instanceof C3659Ts) == false) goto L21;
        r3.A0A(((C3659Ts) r1).getViewabilityChecker());
    L21:
        this.A00.setOnLongClickListener(new C5Z(this, r3));
        this.A00.getOverlay().add(r3);
        return;
    L16:
        if (this.A01.A08().A0H() == null) goto L18;
        r3.A09(this.A01.A08().A0H().A0C());
        goto L18
    L26:
        return;
    L24:
        throw new IllegalStateException(A02(0, 26, 113));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0F(InterfaceC29440p r3) {
        InterfaceC3920bg r1 = this.A02.A0P();
        if (this.A01.A08() == null) goto L9;
        boolean r0 = true;
    L5:
        r1.A3p(r0);
        if (this.A01.A08() == null) goto L10;
        this.A01.A08().A0J();
        return;
    L10:
        return;
    L9:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29450q
    public final void A0G(C3386Jb r6) {
        this.A02.A0P().A2m(C3438Lf.A01(this.A01.A04()), r6.A03().getErrorCode(), r6.A04());
        KK.A00(new ZU(this, r6));
    }
}
