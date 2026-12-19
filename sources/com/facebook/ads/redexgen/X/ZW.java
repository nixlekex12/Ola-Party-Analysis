package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZW implements MC {
    public static String[] A01;
    public final WeakReference<C5V> A00;

    static {
        A01 = new String[]{"JdxG2e87fiw1QxhKtyp6wy4hCZ34K54h", "5l6PiVFmWkFi4LSRmzN6ZIbVVY4PyA16", "qh41B7qjlQhNnOsbjTqj3JtjZfsrgLHf", "L6JKyztUTZrhaC2oSi2AGhNMneOalgfU", "mLvzPn8zSeH", "6Oneq6t5dYPlbDhRy7qxaYTJsizasisX", "J8", "lXMgpjBtmdYXVX4s4nwhe"};
    }

    public ZW(C5V r2) {
        this.A00 = new WeakReference(r2);
    }

    public /* synthetic */ ZW(C5V r1, C5R r2) {
        this(r1);
    }

    private void A00(C5V r3) {
        C3560Px r1 = C5V.A04(r3);
        if (r1 == null) goto L6;
        C5V.A01(r3).bringChildToFront(r1);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final void A3T(View r3, int r4, RelativeLayout.LayoutParams r5) {
        C5V r1 = this.A00.get();
        if (r1 == null) goto L6;
        C5V.A01(r1).addView(r3, r4, r5);
        A00(r1);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final void A3U(View r3, RelativeLayout.LayoutParams r4) {
        C5V r1 = this.A00.get();
        if (r1 == null) goto L6;
        C5V.A01(r1).addView(r3, r4);
        A00(r1);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public void A43(String r2) {
        if (this.A00.get() == null) goto L6;
        C5V.A0E(this.A00.get(), r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public void A44(String r2, C31408q r3) {
        if (this.A00.get() == null) goto L6;
        this.A00.get().A0P(r2, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final void A9M(String r5, C29551a r6) {
        if (this.A00.get() == null) goto L10;
        C5V r3 = this.A00.get();
        String[] r2 = A01;
        String r1 = r2[0];
        String r4 = r2[1];
        if (r1.charAt(19) != r4.charAt(19)) goto L7;
        String[] r7 = A01;
        r7[0] = "LaehfLm13EgRqqa58La6JsJDVjNkKsjm";
        r7[1] = "U7opStToMRhy5hKGwjx6Oh4Ofub1lgfJ";
        C5V.A0F(r3, r5, r6);
        return;
    L7:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final void AB0(int r2) {
        C5V activityApi = this.A00.get();
        if (activityApi == null) goto L6;
        activityApi.finish(r2);
        return;
    }
}
