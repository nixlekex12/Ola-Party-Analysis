package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class OA {
    public static final int A00 = 0;

    static {
        A00 = AbstractC3447Lo.A00();
    }

    public static void A00(C3780Yn r3, ViewGroup r4, String r5) {
        new AsyncTaskC3657Tq(r4, r3).A07(r5);
        View r2 = new View(r3);
        r2.setId(A00);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AbstractC3447Lo.A0R(r2, r3);
        r4.addView(r2, 0);
    }
}
