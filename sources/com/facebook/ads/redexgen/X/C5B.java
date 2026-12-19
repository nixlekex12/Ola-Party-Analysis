package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5B {
    public AnonymousClass58 A00;
    public final AnonymousClass59 A01;

    public C5B(AnonymousClass59 r2) {
        this.A01 = r2;
        this.A00 = new AnonymousClass58();
    }

    public final View A00(int r9, int r10, int r11, int r12) {
        int r3 = this.A01.A7b();
        int next = this.A01.A7a();
        if (r10 <= r9) goto L17;
        int childEnd = 1;
    L5:
        View r6 = null;
    L6:
        if (r9 == r10) goto L18;
        View r1 = this.A01.A6M(r9);
        int r5 = this.A01.A6P(r1);
        int i = this.A01.A6O(r1);
        this.A00.A03(r3, next, r5, i);
        if (r11 == 0) goto L12;
        this.A00.A01();
        this.A00.A02(r11);
        if (this.A00.A04() == false) goto L12;
        return r1;
    L12:
        if (r12 == 0) goto L16;
        this.A00.A01();
        this.A00.A02(r12);
        if (this.A00.A04() == false) goto L16;
        r6 = r1;
    L16:
        r9 = r9 + childEnd;
        goto L6
    L18:
        return r6;
    L17:
        childEnd = -1;
        goto L5
    }
}
