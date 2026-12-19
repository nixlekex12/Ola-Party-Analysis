package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BZ extends SA {
    public BZ(C3780Yn r1) {
        super(r1);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int r3, int r4) {
        int newWidthSpec = View.MeasureSpec.getMode(r3);
        if (newWidthSpec != 1073741824) goto L7;
        r4 = r3;
    L5:
        super.onMeasure(r3, r4);
        return;
    L7:
        int newWidthSpec2 = View.MeasureSpec.getMode(r4);
        if (newWidthSpec2 != 1073741824) goto L5;
        r3 = r4;
        goto L5
    }
}
