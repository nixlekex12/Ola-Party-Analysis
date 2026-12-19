package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4T {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public List<AnonymousClass56> A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public C4T() {
        this.A0B = true;
        this.A02 = 0;
        this.A0A = false;
        this.A08 = null;
    }

    private View A00() {
        int r5 = this.A08.size();
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L11;
        View r3 = this.A08.get(r4).A0H;
        C30474p r2 = (C30474p) r3.getLayoutParams();
        if (r2.A02() == true) goto L6;
        int i = this.A01;
        int size = r2.A00();
        if (i != size) goto L6;
        A02(r3);
        return r3;
    L6:
        r4 = r4 + 1;
        goto L3
    L11:
        return null;
    }

    private final View A01(View r8) {
        int r6 = this.A08.size();
        View r5 = null;
        int r4 = Integer.MAX_VALUE;
        int i = 0;
    L3:
        if (i >= r6) goto L15;
        View r2 = this.A08.get(i).A0H;
        C30474p r1 = (C30474p) r2.getLayoutParams();
        if (r2 == r8) goto L8;
        if (r1.A02() == true) goto L8;
        int r3 = r1.A00();
        int size = this.A01;
        int r7 = r3 - size;
        int size2 = this.A03;
        int r9 = r7 * size2;
        if (r9 < 0) goto L8;
        if (r9 >= r4) goto L8;
        r5 = r2;
        r4 = r9;
        if (r9 == 0) goto L15;
    L8:
        i = i + 1;
    L15:
        return r5;
    }

    private final void A02(View r2) {
        View closest = A01(r2);
        if (closest != null) goto L6;
        this.A01 = -1;
        return;
    L6:
        this.A01 = ((C30474p) closest.getLayoutParams()).A00();
    }

    public final View A03(C30534w r4) {
        if (this.A08 != null) goto L5;
        View r2 = r4.A0G(this.A01);
        this.A01 += this.A03;
        return r2;
    L5:
        return A00();
    }

    public final void A04() {
        A02(null);
    }

    public final boolean A05(AnonymousClass53 r3) {
        int r1 = this.A01;
        if (r1 >= 0) goto L5;
    L8:
        return false;
    L5:
        if (r1 >= r3.A03()) goto L8;
        return true;
    }
}
