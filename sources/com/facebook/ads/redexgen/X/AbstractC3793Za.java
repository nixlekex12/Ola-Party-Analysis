package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3793Za extends AbstractC30424k {
    public static String[] A01;
    public boolean A00;

    public abstract boolean A0R(AnonymousClass56 r1);

    public abstract boolean A0S(AnonymousClass56 r1);

    public abstract boolean A0T(AnonymousClass56 r1, int r2, int r3, int r4, int r5);

    public abstract boolean A0U(AnonymousClass56 r1, AnonymousClass56 r2, int r3, int r4, int r5, int r6);

    static {
        A01 = new String[]{"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    }

    public AbstractC3793Za() {
        this.A00 = true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0D(AnonymousClass56 r2) {
        if (this.A00 == true) goto L5;
    L6:
        return true;
    L5:
        if (r2.A0Z() == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0E(AnonymousClass56 r8, C30414j r9, C30414j r10) {
        if (r9 == null) goto L11;
        if (r9.A01 != r10.A01) goto L9;
        if (r9.A03 == r10.A03) goto L11;
    L9:
        return A0T(r8, r9.A01, r9.A03, r10.A01, r10.A03);
    L11:
        return A0R(r8);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0F(AnonymousClass56 r9, C30414j r10, C30414j r11) {
        int r4 = r10.A01;
        int r5 = r10.A03;
        View r2 = r9.A0H;
        if (r11 != null) goto L14;
        int oldLeft = r2.getLeft();
    L5:
        if (r11 != null) goto L13;
        int oldTop = r2.getTop();
    L8:
        if (r9.A0a() == true) goto L16;
        if (r4 != oldLeft) goto L11;
        if (r5 == oldTop) goto L16;
    L11:
        r2.layout(oldLeft, oldTop, r2.getWidth() + oldLeft, r2.getHeight() + oldTop);
        return A0T(r9, r4, r5, oldLeft, oldTop);
    L16:
        return A0S(r9);
    L13:
        oldTop = r11.A03;
        goto L8
    L14:
        oldLeft = r11.A01;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0G(AnonymousClass56 r8, C30414j r9, C30414j r10) {
        if (r9.A01 != r10.A01) goto L7;
        if (r9.A03 != r10.A03) goto L7;
        A0O(r8);
        return false;
    L7:
        return A0T(r8, r9.A01, r9.A03, r10.A01, r10.A03);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30424k
    public final boolean A0H(AnonymousClass56 r11, AnonymousClass56 r12, C30414j r13, C30414j r14) {
        int r6 = r13.A01;
        int fromLeft = r13.A03;
        if (r12.A0f() == false) goto L9;
        int fromTop = r13.A01;
        int toLeft = r13.A03;
    L5:
        int toTop = A01[1].length();
        if (toTop != 14) goto L8;
        A01[1] = "7F8ns227Orjao7";
        return A0U(r11, r12, r6, fromLeft, fromTop, toLeft);
    L8:
        throw new RuntimeException();
    L9:
        fromTop = r14.A01;
        toLeft = r14.A03;
        goto L5
    }

    public final void A0N(AnonymousClass56 r1) {
        A0C(r1);
    }

    public final void A0O(AnonymousClass56 r1) {
        A0C(r1);
    }

    public final void A0P(AnonymousClass56 r1) {
        A0C(r1);
    }

    public final void A0Q(AnonymousClass56 r1, boolean r2) {
        A0C(r1);
    }
}
