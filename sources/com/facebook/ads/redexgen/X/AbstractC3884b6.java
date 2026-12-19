package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3884b6 extends AbstractC30344c<UR> {
    public static final int A05 = 0;
    public C1B A00;
    public final List<V2> A01;
    public final int A02;
    public final C3780Yn A03;
    public final RD A04;

    static {
        A05 = (int) (LD.A02 * 4.0f);
    }

    public AbstractC3884b6(C3C r2, List<V2> r3, C3780Yn r4) {
        this.A04 = new C3886b8(this);
        this.A03 = r4;
        this.A02 = r2.getChildSpacing();
        this.A01 = r3;
    }

    private ViewGroup.MarginLayoutParams A02(int r5) {
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-2, -1);
        int r2 = this.A02;
        if (r5 != 0) goto L6;
        r2 = r2 * 2;
    L6:
        if (r5 < (this.A01.size() - 1)) goto L10;
        int r1 = this.A02 * 2;
    L8:
        r3.setMargins(r2, 0, r1, 0);
        return r3;
    L10:
        r1 = this.A02;
        goto L8
    }

    public static /* synthetic */ C1B A03(AbstractC3884b6 r0) {
        return r0.A00;
    }

    public static /* synthetic */ RD A04(AbstractC3884b6 r0) {
        return r0.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final int A0E() {
        return this.A01.size();
    }

    public final void A0F(ImageView r5, int r6) {
        V2 r3 = this.A01.get(r6);
        JP r2 = r3.A13();
        if (r2 == null) goto L6;
        AsyncTaskC3657Tq r1 = new AsyncTaskC3657Tq(r5, this.A03).A04();
        r1.A06(new C3885b7(this, r6, r3));
        r1.A07(r2.getUrl());
        return;
    }

    public final void A0G(C1B r1) {
        this.A00 = r1;
    }

    public void A0H(UR r3, int r4) {
        r3.A0j().setLayoutParams(A02(r4));
    }
}
